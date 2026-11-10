import dev.dankov.pipeline.utils.GitUtils

def call(Map config) {
    def gitUtils = null

    pipeline {
        agent any

        options {
            buildDiscarder(logRotator(numToKeepStr: '10'))
            disableResume()
            disableConcurrentBuilds()
            timeout(time: 10, unit: 'MINUTES')
        }

        stages {
            stage ('Initialization') {
                steps {
                    script {
                        if (!config) {
                            throw new IllegalArgumentException('Pipeline config is empty.')
                        }

                        if (config.branch == null || config.branch.isEmpty()) {
                            throw new IllegalArgumentException('Checkout branch is invalid: \'${config.branch}\'.')
                        }

                        gitUtils = new GitUtils(this)
                    }
                }
            }
            stage ('Checkout') {
                steps {
                    script {
                        gitUtils.runCheckout('EduardDankov', 'trigger-plugin', config.branch)
                    }
                }
            }
            stage ('Build') {
                steps {
                    script {
                        def stdOut = sh(
                            script: '''
                                TRIGGER_VERSION=$(date +"%Y%m%d-%H%M%S")

                                mvn clean
                                mvn versions:set -DnewVersion=$TRIGGER_VERSION
                                mvn package -DskipTests
                            ''',
                            returnStdout: true
                        )
                        echo stdOut
                        archiveArtifacts(
                            artifacts: 'target/trigger.hpi',
                            allowEmptyArchive: true,
                            fingerprint: true,
                            onlyIfSuccessful: true
                        )
                    }
                }
            }
            stage ('Deploy') {
                steps {
                    script {
                        sh "cp ./target/trigger.hpi ${JENKINS_HOME}/plugins"
                        echo "Plugin successfully deployed, restart Jenkins to apply. ${JENKINS_URL}/safeRestart"
                    }
                }
            }
        }
    }
}

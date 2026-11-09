import dev.dankov.pipeline.utils.DockerUtils

def call(Map config) {
    def dockerUtils = null

    pipeline {
        agent any

        options {
            buildDiscarder(logRotator(numToKeepStr: '10'))
            disableResume()
            disableConcurrentBuilds()
            timeout(time: 1, unit: 'MINUTES')
        }

        stages {
            stage ('Initialization') {
                steps {
                    script {
                        if (!config) {
                            throw new IllegalArgumentException('Pipeline config is empty.')
                        }

                        if (config.limitHours == null || config.limitHours < 0) {
                            throw new IllegalArgumentException('Pipeline hour limit is invalid (req: >=0).')
                        }

                        dockerUtils = new DockerUtils(this)
                    }
                }
            }
            stage ('Cleanup') {
                steps {
                    script {
                        dockerUtils.forceRemoveLongRunningContainers(config.limitHours)
                        dockerUtils.forcePruneStoppedContainers(config.limitHours)
                        dockerUtils.forcePruneUnusedImages(config.limitHours)
                        dockerUtils.forceRemoveUnusedNetworks(config.limitHours)
                        dockerUtils.forcePruneAnonymousVolumes()
                    }
                }
            }
        }
    }
}

package dev.dankov.pipeline.stage

class PoetryIntegrationStage implements Serializable {
    def script = null

    public PoetryIntegrationStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Integration Test') {
            this.script.echo "Running integration tests"
            def stdOut = this.script.sh script: 'poetry run poe test-int', returnStdout: true
            this.script.echo stdOut
        }
    }
}

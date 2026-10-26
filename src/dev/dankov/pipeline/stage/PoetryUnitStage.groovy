package dev.dankov.pipeline.stage

class PoetryUnitStage implements Serializable {
    def script = null

    public PoetryUnitStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Unit Test') {
            this.script.echo "Running unit tests"
            def stdOut = this.script.sh script: 'poetry run poe test-unit', returnStdout: true
            this.script.echo stdOut
        }
    }
}

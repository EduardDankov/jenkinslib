package dev.dankov.pipeline.stage

class PoetrySetupStage implements Serializable {
    def script = null

    public PoetrySetupStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Poetry Setup') {
            this.script.echo "Running Poetry setup"
            def stdOut = this.script.sh script: 'poetry install', returnStdout: true
            this.script.echo stdOut
        }
    }
}

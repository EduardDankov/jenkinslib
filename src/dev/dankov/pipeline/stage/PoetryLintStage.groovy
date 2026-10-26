package dev.dankov.pipeline.stage

class PoetryLintStage implements Serializable {
    def script = null

    public PoetryLintStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Lint') {
            this.script.echo "Running Lint"
            def stdOut = this.script.sh script: 'poetry run poe lint', returnStdout: true
            this.script.echo stdOut
        }
    }
}

package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.DockerUtils

class LintStage implements Serializable {
    def script = null

    public LintStage(def script) {
        this.script = script
    }

    void run(Integer minScore) {
        this.script.stage('Lint') {
            this.script.echo "Running Lint, minimal score: ${minScore}"
            def stdOut = this.script.sh script: 'poetry run poe lint', returnStdout: true
            this.script.echo stdOut
        }
    }
}

package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryLintStage implements Serializable {
    def script = null

    public PoetryLintStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Lint') {
            this.script.echo "Running Lint"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runLint()
        }
    }
}

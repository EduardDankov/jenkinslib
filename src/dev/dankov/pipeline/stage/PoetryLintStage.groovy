package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryLintStage extends AbstractStage implements Serializable {
    public PoetryLintStage(def script) {
        super(script)
    }

    void run() {
        this.script.stage('Lint') {
            this.script.echo "Running Lint"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runLint()
        }
    }
}

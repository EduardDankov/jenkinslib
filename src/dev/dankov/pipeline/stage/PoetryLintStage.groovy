package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.PoetryUtils

class PoetryLintStage extends AbstractStage implements Serializable {
    public PoetryLintStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    PoetryLintStage run() {
        super.run()
        this.script.stage('Lint') {
            this.script.echo "Running Lint"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runLint()
        }
        return this
    }
}

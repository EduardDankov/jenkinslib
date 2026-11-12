package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.PoetryUtils

class PoetryUnitStage extends AbstractStage implements Serializable {
    public PoetryUnitStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    PoetryUnitStage run() {
        super.run()
        this.script.stage('Unit Test') {
            this.script.echo "Running unit tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runUnitTests()
        }
        return this
    }
}

package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.PoetryUtils

class PoetryIntegrationStage extends AbstractStage implements Serializable {
    public PoetryIntegrationStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    PoetryIntegrationStage run() {
        super.run()
        this.script.stage('Integration Test') {
            this.script.echo "Running integration tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runIntegrationTests()
        }
        return this
    }
}

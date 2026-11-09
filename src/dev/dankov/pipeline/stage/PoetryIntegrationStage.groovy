package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryIntegrationStage extends AbstractStage implements Serializable {
    public PoetryIntegrationStage(def script) {
        super(script)
    }

    void run() {
        this.script.stage('Integration Test') {
            this.script.echo "Running integration tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runIntegrationTests()
        }
    }
}

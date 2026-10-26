package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryIntegrationStage implements Serializable {
    def script = null

    public PoetryIntegrationStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Integration Test') {
            this.script.echo "Running integration tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runIntegrationTests()
        }
    }
}

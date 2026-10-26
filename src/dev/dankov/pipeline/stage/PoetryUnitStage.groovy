package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryUnitStage implements Serializable {
    def script = null

    public PoetryUnitStage(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('Unit Test') {
            this.script.echo "Running unit tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runUnitTests()
        }
    }
}

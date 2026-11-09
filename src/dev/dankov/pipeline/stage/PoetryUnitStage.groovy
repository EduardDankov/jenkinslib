package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.PoetryUtils

class PoetryUnitStage extends AbstractStage implements Serializable {
    public PoetryUnitStage(def script) {
        super(script)
    }

    void run() {
        this.script.stage('Unit Test') {
            this.script.echo "Running unit tests"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runUnitTests()
        }
    }
}

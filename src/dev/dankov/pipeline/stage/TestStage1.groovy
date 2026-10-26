package dev.dankov.pipeline.stage

class TestStage1 implements Serializable {
    def script = null

    public TestStage1(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('TestStage1') {
            this.script.echo "Running stage 1"
        }
    }
}

package dev.dankov.pipeline.stage

class TestStage2 implements Serializable {
    def script = null

    public TestStage2(def script) {
        this.script = script
    }

    void run() {
        this.script.stage('TestStage2') {
            this.script.echo "Running stage 2"
        }
    }
}

import dev.dankov.pipeline.pipe.RunMode
import dev.dankov.pipeline.stage.*

def call(Map config) {
    def OWNER = config?.owner
    def REPOSITORY = config?.repository
    def RUN_MODE = RunMode.fromString(config?.runMode)

    switch (RUN_MODE) {
        case RunMode.MODE_1:
            node {
                new TestStage1(this).run()
            }
            break
        case RunMode.MODE_2:
            node {
                new TestStage2(this).run()
            }
            break
        case RunMode.MODE_12:
            node {
                new TestStage1(this).run()
                new TestStage2(this).run()
            }
            break
        default:
            error "Invalid run mode: ${RUN_MODE}"
    }
}

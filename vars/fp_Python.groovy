import dev.dankov.pipeline.pipe.RunMode
import dev.dankov.pipeline.utils.DockerUtils
import dev.dankov.pipeline.stage.*

def call(Map config) {
    def OWNER = config?.owner
    def REPOSITORY = config?.repository
    def RUN_MODE = RunMode.fromString(config?.runMode)

    def BUILD_TAG = UUID.randomUUID().toString()

    node {
        try {
            switch (RUN_MODE) {
                case RunMode.FULL:
                    echo "Running full scenario"
                    break
                case RunMode.LINT:
                    echo "Running lint scenario"
                    break
                case RunMode.BUILD:
                    echo "Running build scenario"
                    break
                case RunMode.HEALTH:
                    echo "Running health scenario"
                    break
                case RunMode.UNIT:
                    echo "Running unit scenario"
                    break
                case RunMode.INTEGRATION:
                    echo "Running integration scenario"
                    break
                default:
                    throw new IllegalArgumentException("Invalid run mode: ${RUN_MODE}")
            }
        } catch (Exception e) {
            echo "Pipeline failed with error: ${e}"
        } finally {
            new DockerCleanupStage(this).run(BUILD_TAG)
        }
    }
}

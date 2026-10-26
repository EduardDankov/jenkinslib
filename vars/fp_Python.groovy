import dev.dankov.pipeline.pipe.RunMode
import dev.dankov.pipeline.stage.*

def call(Map config) {
    def OWNER = config?.owner
    def REPOSITORY = config?.repository
    def BRANCH = config?.branch

    def RUN_MODE = RunMode.fromString(config?.runMode)

    def MIN_LINT_SCORE = config?.minLintScore ?: 9.0

    def BUILD_TAG = UUID.randomUUID().toString()

    node {
        try {
            if (!OWNER || !REPOSITORY || !BRANCH) {
                throw new IllegalArgumentException("Checkout configuration incomplete.")
            }

            echo "Running checkout for ${OWNER}/${REPOSITORY}:${BRANCH}"
            new BranchCheckoutStage(this).run(OWNER, REPOSITORY, BRANCH)

            switch (RUN_MODE) {
                case RunMode.FULL:
                    echo "Running full scenario"
                    new LintStage(this).run(MIN_LINT_SCORE)
                    break
                case RunMode.LINT:
                    echo "Running lint scenario"
                    new LintStage(this).run(MIN_LINT_SCORE)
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

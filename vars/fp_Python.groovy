import dev.dankov.pipeline.pipe.RunMode
import dev.dankov.pipeline.stage.*

def call(Map config) {
    String OWNER = config?.owner
    String REPOSITORY = config?.repository
    String BRANCH = config?.branch

    RunMode RUN_MODE = RunMode.fromString(config?.runMode)

    Double MIN_LINT_SCORE = config?.minLintScore ?: 9.0

    String BUILD_TAG = UUID.randomUUID().toString()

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
                    new PoetrySetupStage(this).run()
                    new LintStage(this).run(MIN_LINT_SCORE)
                    break
                case RunMode.LINT:
                    echo "Running lint scenario"
                    new PoetrySetupStage(this).run()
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
                    new PoetrySetupStage(this).run()
                    break
                case RunMode.INTEGRATION:
                    echo "Running integration scenario"
                    new PoetrySetupStage(this).run()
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

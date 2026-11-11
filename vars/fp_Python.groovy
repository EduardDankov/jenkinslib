import dev.dankov.pipeline.pipe.RunMode
import dev.dankov.pipeline.stage.*

def call() {
    STACK = 'Python'
    ACTIVE_STAGE = null
    COMMIT_SHA = null

    properties([
        parameters([
            string(name: 'OWNER', defaultValue: 'EduardDankov', description: 'Repository owner'),
            string(name: 'REPOSITORY', defaultValue: 'sample-poetry', description: 'Repository name'),
            string(name: 'BRANCH', defaultValue: 'develop', description: 'Branch name'),

            choice(name: 'PIPELINE_RUN_MODE', choices: RunMode.values() as List, description: 'Pipeline run mode')
        ])
    ])

    RunMode RUN_MODE = RunMode.fromString(params.PIPELINE_RUN_MODE)
    String BUILD_TAG = UUID.randomUUID().toString()
    Boolean REQUIRES_DOCKER_CLEANUP = true

    node {
        try {
            if (!params.OWNER || !params.REPOSITORY || !params.BRANCH) {
                throw new IllegalArgumentException("Checkout configuration incomplete.")
            }

            echo "Running checkout for ${params.OWNER}/${params.REPOSITORY}:${params.BRANCH}"
            new WorkspaceInitializationStage(this).run().pass()
            new BranchCheckoutStage(this).run(params.OWNER, params.REPOSITORY, params.BRANCH, true, true).pass()

            switch (RUN_MODE) {
                case RunMode.FULL:
                    echo "Running full scenario"
                    new PoetrySetupStage(this).run().pass()
                    new PoetryLintStage(this, 'Lint').run().pass()
                    new PoetryUnitStage(this, 'Unit Tests').run().pass()
                    new PoetryIntegrationStage(this, 'Integration Tests').run().pass()
                    new DockerBuildStage(this, 'Build').run(BUILD_TAG).pass()
                    new DockerRunStage(this, 'Health').run(BUILD_TAG).pass()
                    new DockerHealthCheckStage(this, 'Health').run().pass()
                    break
                case RunMode.LINT:
                    REQUIRES_DOCKER_CLEANUP = false
                    echo "Running lint scenario"
                    new PoetrySetupStage(this).run().pass()
                    new PoetryLintStage(this, 'Lint').run().pass()
                    break
                case RunMode.HEALTH:
                    echo "Running health scenario"
                    new DockerBuildStage(this, 'Build').run(BUILD_TAG).pass()
                    new DockerRunStage(this, 'Health').run(BUILD_TAG).pass()
                    new DockerHealthCheckStage(this, 'Health').run().pass()
                    break
                case RunMode.UNIT:
                    REQUIRES_DOCKER_CLEANUP = false
                    echo "Running unit scenario"
                    new PoetrySetupStage(this).run().pass()
                    new PoetryUnitStage(this, 'Unit Tests').run().pass()
                    break
                case RunMode.INTEGRATION:
                    REQUIRES_DOCKER_CLEANUP = false
                    echo "Running integration scenario"
                    new PoetrySetupStage(this).run().pass()
                    new PoetryIntegrationStage(this, 'Integration Tests').run().pass()
                    break
                default:
                    currentBuild.result = 'NOT_BUILT'
                    throw new IllegalArgumentException("Invalid run mode: ${RUN_MODE}")
            }
        } catch (Exception e) {
            echo "Pipeline failed with error: ${e}"
            currentBuild.result = 'FAILURE'
            throw e
        } finally {
            if (REQUIRES_DOCKER_CLEANUP) {
                new DockerCleanupStage(this).run(BUILD_TAG).pass()
            }
        }
    }
}

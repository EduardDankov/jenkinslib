package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.DockerUtils

class DockerCleanupStage extends AbstractStage implements Serializable {
    public DockerCleanupStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    DockerCleanupStage run(String buildTag) {
        super.run()
        this.script.stage('Docker Cleanup') {
            this.script.echo "Running Docker cleanup"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.stopAndDeleteContainerByLabel(buildTag)
        }
        return this
    }
}

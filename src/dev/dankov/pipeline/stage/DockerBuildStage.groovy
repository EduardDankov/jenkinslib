package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.DockerUtils

class DockerBuildStage extends AbstractStage implements Serializable {
    public DockerBuildStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    DockerBuildStage run(String buildTag) {
        super.run()
        this.script.stage('Docker Build') {
            this.script.echo "Running Docker build"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.buildImage(buildTag)
        }
        return this
    }
}

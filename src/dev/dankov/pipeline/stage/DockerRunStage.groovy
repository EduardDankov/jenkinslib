package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.DockerUtils

class DockerRunStage extends AbstractStage implements Serializable {
    public DockerRunStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    DockerRunStage run(String buildTag) {
        super.run()
        this.script.stage('Docker Run') {
            this.script.echo "Running Docker container"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.runImage(buildTag)
        }
        return this
    }
}

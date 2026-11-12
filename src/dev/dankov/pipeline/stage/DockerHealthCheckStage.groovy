package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.DockerUtils

class DockerHealthCheckStage extends AbstractStage implements Serializable {
    public DockerHealthCheckStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    DockerHealthCheckStage run() {
        super.run()
        this.script.stage('Docker Health Check') {
            this.script.echo "Running Docker health check"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.healthCheck()
        }
        return this
    }
}

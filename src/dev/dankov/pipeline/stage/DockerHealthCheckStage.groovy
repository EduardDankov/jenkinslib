package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.DockerUtils

class DockerHealthCheckStage implements Serializable {
    def script = null

    public DockerHealthCheckStage(def script) {
        this.script = script
    }

    void run(String buildTag) {
        this.script.stage('Docker Health Check') {
            this.script.echo "Running Docker health check"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.healthCheck()
        }
    }
}

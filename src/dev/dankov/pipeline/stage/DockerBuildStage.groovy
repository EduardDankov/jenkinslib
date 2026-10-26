package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.DockerUtils

class DockerCleanupStage implements Serializable {
    def script = null

    public DockerCleanupStage(def script) {
        this.script = script
    }

    void run(String buildTag) {
        this.script.stage('Docker Build') {
            this.script.echo "Running Docker build"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.buildImage(buildTag)
        }
    }
}

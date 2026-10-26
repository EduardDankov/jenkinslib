package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.DockerUtils

class DockerRunStage implements Serializable {
    def script = null

    public DockerRunStage(def script) {
        this.script = script
    }

    void run(String buildTag) {
        this.script.stage('Docker Run') {
            this.script.echo "Running Docker container"
            def dockerUtils = new DockerUtils(this.script)
            dockerUtils.runImage(buildTag)
        }
    }
}

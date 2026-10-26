package dev.dankov.pipeline.stage

class DockerCleanupStage implements Serializable {
    def script = null

    public DockerCleanupStage(def script) {
        this.script = script
    }

    void run(String buildTag) {
        this.script.stage('Docker Cleanup') {
            this.script.echo "Running Docker cleanup"
            def dockerUtil = new DockerUtil(this)
            dockerUtil.stopAndDeleteContainerByLabel(buildTag)
        }
    }
}

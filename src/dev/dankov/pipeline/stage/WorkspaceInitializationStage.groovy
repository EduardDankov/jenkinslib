package dev.dankov.pipeline.stage

class WorkspaceInitializationStage extends AbstractStage implements Serializable {
    public WorkspaceInitializationStage(def script, String check = null) {
        super(script, check)
    }

    WorkspaceInitializationStage run() {
        super.run()
        this.script.stage('Initialization') {
            this.script.echo "Running Initialization stage"
            this.script.cleanWs()
        }
        return this
    }
}

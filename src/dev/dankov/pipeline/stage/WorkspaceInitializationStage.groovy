package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.AbstractCheck

class WorkspaceInitializationStage extends AbstractStage implements Serializable {
    public WorkspaceInitializationStage(def script, AbstractCheck check = null) {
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

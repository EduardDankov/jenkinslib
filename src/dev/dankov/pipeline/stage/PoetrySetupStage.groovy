package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.PoetryUtils

class PoetrySetupStage extends AbstractStage implements Serializable {
    public PoetrySetupStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    PoetrySetupStage run() {
        super.run()
        this.script.stage('Poetry Setup') {
            this.script.echo "Running Poetry setup"
            def poetryUtils = new PoetryUtils(this.script)
            poetryUtils.runInstall()
        }
        return this
    }
}

package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.GitUtils

class BranchCheckoutStage extends AbstractStage implements Serializable {
    public BranchCheckoutStage(def script) {
        super(script)
    }

    void run(String owner, String repo, String branch) {
        this.script.stage('Checkout') {
            this.script.echo "Running Checkout stage"
            def gitUtils = new GitUtils(this.script)
            gitUtils.runCheckout(owner, repo, branch)
        }
    }
}

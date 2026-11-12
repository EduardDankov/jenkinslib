package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.GitUtils

class BranchCheckoutStage extends AbstractStage implements Serializable {
    public BranchCheckoutStage(def script, PullRequestStatusCheck check = null) {
        super(script, check)
    }

    BranchCheckoutStage run(String owner, String repo, String branch, Boolean publishCommitSha = false) {
        super.run()
        this.script.stage('Checkout') {
            this.script.echo "Running Checkout stage"
            def gitUtils = new GitUtils(this.script)
            gitUtils.runCheckout(owner, repo, branch, publishCommitSha)
        }
        return this
    }
}

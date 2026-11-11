package dev.dankov.pipeline.stage

import dev.dankov.pipeline.utils.GitUtils

class BranchCheckoutStage extends AbstractStage implements Serializable {
    public BranchCheckoutStage(def script, String check = null) {
        super(script, check)
    }

    BranchCheckoutStage run(String owner, String repo, String branch, Boolean updateGitScm = false, Boolean publishCommitSha = false) {
        super.run()
        this.script.stage('Checkout') {
            this.script.echo "Running Checkout stage"
            def gitUtils = new GitUtils(this.script)
            gitUtils.runCheckout(owner, repo, branch, updateGitScm, publishCommitSha)
        }
        return this
    }
}

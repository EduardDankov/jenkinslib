package dev.dankov.pipeline.stage

class BranchCheckoutStage extends AbstractStage implements Serializable {
    public BranchCheckoutStage(def script) {
        super(script)
    }

    void run(String owner, String repo, String branch) {
        this.script.stage('Checkout') {
            this.script.echo "Running Checkout stage"
            this.script.checkout([
                $class: 'GitSCM',
                branches: [[name: "*/${branch}"]],
                userRemoteConfigs: [[
                    url: "https://github.com/${owner}/${repo}.git",
                    credentialsId: 'GH_APP'
                ]]
            ])
        }
    }
}

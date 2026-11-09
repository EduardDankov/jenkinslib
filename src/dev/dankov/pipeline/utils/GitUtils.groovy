package dev.dankov.pipeline.utils

class GitUtils extends AbstractUtils implements Serializable {
    public GitUtils(def script) {
        super(script)
    }

    def runCheckout(String owner, String repo, String branch) {
        this.script.echo "Running checkout for ${owner}/${repo}:${branch}"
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

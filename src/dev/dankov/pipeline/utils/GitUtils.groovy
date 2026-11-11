package dev.dankov.pipeline.utils

import com.cloudbees.groovy.cps.NonCPS
import hudson.plugins.git.util.BuildData

class GitUtils extends AbstractUtils implements Serializable {
    public GitUtils(def script) {
        super(script)
    }

    def runCheckout(String owner, String repo, String branch, Boolean updateGitScm = false) {
        this.script.echo "Running checkout for ${owner}/${repo}:${branch}"
        this.script.checkout([
            $class: 'GitSCM',
            branches: [[name: "*/${branch}"]],
            userRemoteConfigs: [[
                url: "https://github.com/${owner}/${repo}.git",
                credentialsId: 'GH_APP'
            ]]
        ])

        if (updateGitScm) {
            def targetUrl = "https://github.com/${owner}/${repo}.git"
            this.prioritizeTargetBuildData(targetUrl)
        }
    }

    @NonCPS
    def prioritizeTargetBuildData(String targetUrl) {
        def build = this.script.currentBuild.rawBuild
        def actions = build.getActions()

        actions.removeIf { action ->
            action instanceof BuildData && !action.remoteUrls.contains(targetUrl)
        }
    }
}

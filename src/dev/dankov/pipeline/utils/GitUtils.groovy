package dev.dankov.pipeline.utils

import com.cloudbees.groovy.cps.NonCPS
import com.cloudbees.plugins.credentials.CredentialsProvider
import org.jenkinsci.plugins.github_branch_source.GitHubAppCredentials
import org.jenkinsci.plugins.github_branch_source.Connector
import org.kohsuke.github.GHCheckRunBuilder.Output
import org.kohsuke.github.GHCheckRun.Conclusion
import org.kohsuke.github.GHCheckRun.Status
import org.kohsuke.github.GitHub

class GitUtils extends AbstractUtils implements Serializable {
    public GitUtils(def script) {
        super(script)
    }

    def runCheckout(String owner, String repo, String branch, Boolean updateGitScm = false, Boolean publishCommitSha = false) {
        this.script.echo "Running checkout for ${owner}/${repo}:${branch}"
        def result = this.script.checkout([
            $class: 'GitSCM',
            branches: [[name: "*/${branch}"]],
            userRemoteConfigs: [[
                url: "https://github.com/${owner}/${repo}.git",
                credentialsId: 'GH_APP'
            ]]
        ])
        this.script.echo result
        if (publishCommitSha) {
            this.script.COMMIT_SHA = result['GIT_COMMIT']
        }

        if (updateGitScm) {
            def targetUrl = "https://github.com/${owner}/${repo}.git"
            this.prioritizeTargetBuildData(targetUrl)
        }
    }

    @NonCPS
    def publishGitHubCheck(String owner, String repo, String commitSha, String checkName, String conclusion, String summary) {
        def run = this.script.currentBuild.rawBuild
        def creds = CredentialsProvider.findCredentialById('GH_APP', GitHubAppCredentials.class, run)
        
        GitHub github = Connector.connect("https://api.github.com", creds)
        try {
            github.getRepository("${owner}/${repo}")
                .createCheckRun("${checkName}", commitSha)
                .withStatus(Status.COMPLETED)
                .withConclusion(Conclusion.valueOf(conclusionStr))
                .withDetailsUrl(this.script.env.BUILD_URL)
                .add(new Output(summary, summary))
                .create()
        } finally {
            Connector.release(github)
        }
    }
}

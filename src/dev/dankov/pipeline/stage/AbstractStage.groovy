package dev.dankov.pipeline.stage

import dev.dankov.pipeline.pipe.PullRequestStatusCheck
import dev.dankov.pipeline.utils.GitUtils
import org.kohsuke.github.GHCheckRun.Conclusion
import org.kohsuke.github.GHCheckRun.Status
import java.util.Objects

abstract class AbstractStage implements Serializable {
    protected final def script = null
    protected final String CHECK_NAME = null

    public AbstractStage(def script, PullRequestStatusCheck check) {
        Objects.requireNonNull(script)
        this.script = script

        if (check != null && !check.isEmpty()) {
            this.CHECK_NAME = "${this.script.STACK}: ${check}"
        }
    }

    AbstractStage run() {
        this.script.ACTIVE_STAGE = this
        if (this.CHECK_NAME != null) {
            this.script.echo "Updating status check '${this.CHECK_NAME}' as in progress."
            def gitUtils = new GitUtils(this.script)
            gitUtils.publishGitHubCheck(
                this.script.params.OWNER,
                this.script.params.REPOSITORY,
                this.script.COMMIT_SHA,
                this.CHECK_NAME,
                'Validation in progress',
                Status.IN_PROGRESS,
                Conclusion.ACTION_REQUIRED
            )
        }
    }

    void pass() {
        if (this.CHECK_NAME != null) {
            this.script.echo "Updating status check '${this.CHECK_NAME}' as passed."
            def gitUtils = new GitUtils(this.script)
            gitUtils.publishGitHubCheck(
                this.script.params.OWNER,
                this.script.params.REPOSITORY,
                this.script.COMMIT_SHA,
                this.CHECK_NAME,
                'Validation passed',
                Status.COMPLETED,
                Conclusion.SUCCESS
            )
        }
    }

    void fail(String reason) {
        if (this.CHECK_NAME != null) {
            this.script.echo "Updating status check '${this.CHECK_NAME}' as failed (${reason})."
            def gitUtils = new GitUtils(this.script)
            gitUtils.publishGitHubCheck(
                this.script.params.OWNER,
                this.script.params.REPOSITORY,
                this.script.COMMIT_SHA,
                this.CHECK_NAME,
                "Validation failed: ${reason}",
                Status.COMPLETED,
                Conclusion.FAILURE
            )
        }
    }
}

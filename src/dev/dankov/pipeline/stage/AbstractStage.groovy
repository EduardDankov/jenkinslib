package dev.dankov.pipeline.stage

import java.util.Objects

abstract class AbstractStage implements Serializable {
    protected final def script = null
    protected final String CHECK_NAME = null

    public AbstractStage(def script, String check) {
        Objects.requireNonNull(script)
        this.script = script

        if (check != null && !check.isEmpty()) {
            this.CHECK_NAME = "${this.script.STACK}: ${check}"
        }
    }

    AbstractStage run() {
        this.script.ACTIVE_STAGE = this
    }

    void pass() {
        if (this.CHECK_NAME != null) {
            this.script.echo "Updating status check '${this.CHECK_NAME}' as passed."
            this.script.publishChecks(
                name: "${this.CHECK_NAME}", 
                status: 'COMPLETED',
                conclusion: 'SUCCESS',
                title: 'Validation passed'
            )
        }
    }

    void fail(String reason) {
        if (this.CHECK_NAME != null) {
            this.script.echo "Updating status check '${this.CHECK_NAME}' as failed (${reason})."
            this.script.publishChecks(
                name: "${this.CHECK_NAME}", 
                status: 'COMPLETED', 
                conclusion: 'FAILURE',
                title: "Validation failed: ${reason}"
            )
        }
    }
}

package dev.dankov.pipeline.stage

import java.util.Objects

abstract class AbstractStage implements Serializable {
    def script = null

    public AbstractStage(def script) {
        Objects.requireNonNull(script)
        this.script = script
    }
}

package dev.dankov.pipeline.utils

import java.util.Objects

abstract class AbstractUtils implements Serializable {
    def script = null

    public AbstractUtils(def script) {
        Objects.requireNonNull(script)
        this.script = script
    }
}

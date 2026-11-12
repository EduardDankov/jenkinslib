package dev.dankov.pipeline.pipe

import com.cloudbees.groovy.cps.NonCPS

abstract enum AbstractCheck {
    protected final String checkName

    AbstractCheck(String checkName) {
        this.checkName = checkName
    }
}

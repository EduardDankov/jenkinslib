package dev.dankov.pipeline.pipe

import com.cloudbees.groovy.cps.NonCPS

enum PythonCheck implements PullRequestStatusCheck {
    LINT('Lint'),
    UNIT('Unit Tests'),
    INTEGRATION('Integration Tests'),
    BUILD('Build'),
    HEALTH('Health')

    private final String checkName;
    private static final PythonCheck[] VALUES = values()

    PythonCheck(String checkName) {
        this.checkName = checkName
    }
    
    @NonCPS
    @Override
    String toString() {
        return this.checkName
    }

    @NonCPS
    public static PythonCheck fromString(String checkName) {
        for (PythonCheck pythonCheck : VALUES) {
            if (pythonCheck.checkName == checkName) {
                return pythonCheck
            }
        }
        return null
    }
}

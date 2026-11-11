package dev.dankov.pipeline.pipe

import com.cloudbees.groovy.cps.NonCPS

enum PythonCheck {
    LINT('Lint'),
    UNIT('Unit Tests'),
    INTEGRATION('Integration Tests'),,
    BUILD('Build'),
    HEALTH('Health')

    private final String check
    private static final PythonCheck[] VALUES = values()

    PythonCheck(String check) {
        this.check = check
    }

    @NonCPS
    public static PythonCheck fromString(String mode) {
        for (PythonCheck pythonCheck : VALUES) {
            if (pythonCheck.check == check) {
                return pythonCheck
            }
        }
        return null
    }
}

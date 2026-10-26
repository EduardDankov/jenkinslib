package dev.dankov.pipeline.utils

class PoetryUtils implements Serializable {
    def script

    public PoetryUtils(def script) {
        this.script = script
    }

    def runInstall() {
        def stdOut = this.script.sh script: 'poetry install', returnStdout: true
        this.script?.echo stdOut
    }

    def runLint() {
        def stdOut = this.script.sh script: 'poetry run poe lint', returnStdout: true
        this.script?.echo stdOut
    }

    def runUnitTests() {
        def stdOut = this.script.sh script: 'poetry run poe test-unit', returnStdout: true
        this.script?.echo stdOut
    }

    def runIntegrationTests() {
        def stdOut = this.script.sh script: 'poetry run poe test-int', returnStdout: true
        this.script?.echo stdOut
    }
}

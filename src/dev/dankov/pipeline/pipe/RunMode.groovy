package dev.dankov.pipeline.pipe

enum RunMode {
    FULL('FULL'),
    LINT('LINT'),
    HEALTH('HEALTH'),
    UNIT('UNIT'),
    INTEGRATION('INTEGRATION')

    private final String mode
    private static final RunMode[] VALUES = values()

    RunMode(String mode) {
        this.mode = mode
    }

    public static RunMode fromString(String mode) {
        for (RunMode runMode : VALUES) {
            if (runMode.mode == mode) {
                return runMode
            }
        }
    }
}

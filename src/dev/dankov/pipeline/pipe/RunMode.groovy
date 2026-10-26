package dev.dankov.pipeline.pipe

enum RunMode {
    FULL('full'),
    LINT('lint'),
    BUILD('build'),
    HEALTH('health'),
    UNIT('unit'),
    INTEGRATION('integration'),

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

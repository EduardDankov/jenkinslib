package dev.dankov.pipeline.pipe

enum RunMode {
    MODE_1('1'),
    MODE_2('2'),
    MODE_12('12')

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

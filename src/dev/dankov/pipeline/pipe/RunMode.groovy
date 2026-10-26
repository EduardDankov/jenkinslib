package dev.dankov.pipeline.pipe

enum RunMode {
    MODE_1 = '1',
    MODE_2 = '2',
    MODE_12 = '12'

    static RunMode valueOf(String mode) {
        values().find { it.name == mode }
    }
}

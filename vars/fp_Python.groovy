def call(Map config) {
    if (!config || config.isEmpty()) {
        throw new IllegalArgumentException('Pipeline config is empty.')
    }

    echo "Received config of ${config.keySet().size()} parameters."
    config.each { k, v ->
        echo "${k} : ${v}"
    }
}

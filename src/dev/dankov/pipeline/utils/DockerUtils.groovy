package dev.dankov.pipeline.utils

class DockerUtils implements Serializable {
    def script

    public DockerUtils(def script) {
        this.script = script
    }

    def buildImage(String tag) {
        def stdOut = this.script?.sh script: "docker build -t ${tag} .", returnStdout: true
        this.script?.echo "buildImage finished: ${stdOut}"
    }

    def runImage(String tag) {
        def stdOut = this.script?.sh(
            script: '''#!/bin/bash
                FREE_PORT=""
                for port in {8001..8100}; do
                if ! ss -tuln | grep -q ":$port "; then
                    FREE_PORT=$port
                    break
                fi
                done

                if [ -z "$FREE_PORT" ]; then
                echo "Error: No available ports in range 8001-8100"
                exit 1
                fi

                docker run -d \
                --name "''' + tag + '''" \
                --label "''' + tag + '''" \
                -p ${FREE_PORT}:8320 \
                ''' + tag + '''

                echo $FREE_PORT > .container_port
            ''',
            returnStdout: true
        )
        this.script?.echo "runImage finished: ${stdOut}"
    }

    def healthCheck() {
        def stdOut = this.script?.sh(
            script: '''#!/bin/bash
                cat .container_port > $APP_PORT
                curl http://127.0.0.1:$APP_PORT/health > $HEALTH_RESPONSE
                if [ $HEALTH_RESPONSE -eq "{\"status\":\"ok\"} ]; then
                    echo "Status OK"
                    echo $HEALTH_RESPONSE
                    exit 0
                else
                    echo "Not OK"
                    echo $HEALTH_RESPONSE
                    exit 1
                fi
            ''',
            returnStdout: true
        )
        this.script?.echo "healthCheck finished: ${stdOut}"
    }

    def forcePruneStoppedContainers(Integer hoursUnused) {
        def stdOut = this.script?.sh script: "docker container prune --force --filter until=${hoursUnused}h", returnStdout: true
        this.script?.echo "forcePruneStoppedContainers finished: ${stdOut}"
    }

    def forcePruneUnusedImages(Integer hoursUnused) {
        def stdOut = this.script?.sh script: "docker image prune -a --force --filter until=${hoursUnused}h", returnStdout: true
        this.script?.echo "forcePruneUnusedImages finished: ${stdOut}"
    }

    def forceRemoveLongRunningContainers(Integer hoursUnused) {
        def stdOut = this.script?.sh(
            script: '''
                docker container ps -q |
                xargs -r docker container inspect |
                jq -r --argjson hours ''' + hoursUnused + ''' '
                    limit(1000; .[] |
                    select((.State.StartedAt |
                    sub("[.][0-9]+Z$"; "Z") |
                    fromdateiso8601) < (now - 3600 * $hours)) | .Id)
                ' |
                xargs -r docker container rm -f
            ''',
            returnStdout: true
        )
        this.script?.echo "forceRemoveLongRunningContainers finished: ${stdOut}"
    }

    def forcePruneAnonymousVolumes() {
        def stdOut = this.script?.sh script: "docker volume prune --force", returnStdout: true
        this.script?.echo "forcePruneAnonymousVolumes finished: ${stdOut}"
    }

    def forceRemoveUnusedNetworks(Integer hoursUnused) {
        def stdOut = this.script?.sh script: "docker network prune --force --filter until=${hoursUnused}h", returnStdout: true
        this.script?.echo "forceRemoveUnusedNetworks finished: ${stdOut}"
    }

    def stopAndDeleteContainerByLabel(String label) {
        this.script?.withEnv(["TARGET_LABEL=${label}"]) {
            def stdOut = this.script.sh(
                script: '''#!/bin/sh
                    set +x

                    CONTAINER_IDS=$(docker ps -aq --filter "label=${TARGET_LABEL}" 2>/dev/null)
                    if [ $? -ne 0 ]; then
                        echo "ERROR: Failed to query Docker daemon for label '${TARGET_LABEL}'."
                        exit 1
                    fi

                    if [ -z "${CONTAINER_IDS}" ]; then
                        echo "No containers found for label '${TARGET_LABEL}'."
                        exit 0
                    fi

                    if OUTPUT=$(docker rm -f ${CONTAINER_IDS} 2>/dev/null); then
                        echo "Removed container(s): $(echo ${OUTPUT} | tr '\\n' ' ')"
                    else
                        echo "ERROR: Failed to delete container(s) for label '${TARGET_LABEL}'."
                        exit 1
                    fi
                ''',
                returnStdout: true
            ).trim()

            this.script.echo "stopAndDeleteContainerByLabel: ${stdOut}"
        }
    }
}

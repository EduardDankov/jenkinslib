package dev.dankov.pipeline.utils

class DockerUtils implements Serializable {
    def script

    public DockerUtils(def script) {
        this.script = script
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
        def stdOut = this.script?.sh(
            script: '''
                CONTAINER_ID=$(docker ps -aq --filter label=''' + label + ''')

                if [ -n $CONTAINER_ID ]; then
                    docker rm -f $CONTAINER_ID
                fi
            ''',
            returnStdout: true
        )
        this.script?.echo "stopAndDeleteContainerByLabel finished: ${stdOut}"
    }
}

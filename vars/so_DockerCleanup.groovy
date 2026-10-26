import dev.dankov.pipeline.utils.DockerUtils
import dev.dankov.pipeline.dto.DockerCleanupConfig

def call(DockerCleanupConfig config) {
    if (!config) {
        throw new IllegalArgumentException('Pipeline config is empty.')
    }

    def dockerUtils = new DockerUtils(this)

    dockerUtils.forceRemoveLongRunningContainers(config.limitHours)
    dockerUtils.forcePruneStoppedContainers(config.limitHours)
    dockerUtils.forcePruneUnusedImages(config.limitHours)
    dockerUtils.forceRemoveUnusedNetworks(config.limitHours)
    dockerUtils.forcePruneAnonymousVolumes()
}

import dev.dankov.pipeline.utils.DockerUtils
import dev.dankov.pipeline.dto.DockerCleanupConfig

def call(Map config) {
    if (!config) {
        throw new IllegalArgumentException('Pipeline config is empty.')
    }

    if (!config.limitHours || config.limitHours < 0) {
        throw new IllegalArgumentException('Pipeline hour limit is invalid (req: >=0).')
    }

    def dockerUtils = new DockerUtils(this)

    dockerUtils.forceRemoveLongRunningContainers(config.limitHours)
    dockerUtils.forcePruneStoppedContainers(config.limitHours)
    dockerUtils.forcePruneUnusedImages(config.limitHours)
    dockerUtils.forceRemoveUnusedNetworks(config.limitHours)
    dockerUtils.forcePruneAnonymousVolumes()
}

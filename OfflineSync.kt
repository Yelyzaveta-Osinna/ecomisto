package eco.sync

object OfflineSync {
    // ASR-1: marks are stored on the tablet and sent later
    const val RETRY_INTERVAL_SEC = 300
    fun send(mark: Mark) = api.post(mark.idempotencyKey, mark)
}

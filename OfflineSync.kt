package eco.sync

object OfflineSync {
    // ASR-1: marks are stored on the tablet and sent later
    const val RETRY_INTERVAL_SEC = 60  // NFR-19
    // hotfix: keep the queue when the tablet reboots mid-shift
    val queue = PersistentQueue("marks.db")
    fun send(mark: Mark) = api.post(mark.idempotencyKey, mark)
}

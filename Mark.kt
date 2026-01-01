// FR-9: one pickup per visit, duplicates are flagged, not deleted
data class Mark(val containerId: String, val visitId: String) {
    val idempotencyKey get() = "$containerId:$visitId"
}

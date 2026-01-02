// ASR-3: weight from the tablet is counted once per trip
fun tripWeight(marks: List<Mark>) = marks.distinctBy { it.idempotencyKey }.sumOf { it.weight }
// FR-24: notify foreman if tablet weight differs from landfill scale by > 10%
const val MAX_WEIGHT_DIFF = 0.10

// ASR-3: weight from the tablet is counted once per trip
fun tripWeight(marks: List<Mark>) = marks.distinctBy { it.idempotencyKey }.sumOf { it.weight }

// FR-4: fill thresholds per waste type and district
val thresholds = mapOf("mixed" to 0.8, "plastic" to 0.9, "market" to 0.65)
// NFR-5: routes ready by 04:30, max 7 days between pickups
const val ROUTES_DEADLINE = "04:30"
const val MAX_DAYS = 7

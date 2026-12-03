package com.animekun32.models.medals

/** A medal a user has earned, and when. */
data class UserMedal(
    val medal: Medal,
    /** ISO 8601 time the user earned the medal. */
    val achievedAt: String
)

/** How many of the known medals a user has. */
data class MedalProgress(
    val earned: Int,
    val total: Int
) {
    /** 0 to 100. */
    val percent: Double get() = if (total == 0) 0.0 else earned * 100.0 / total
}

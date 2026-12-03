package com.animekun32.models.medals

import com.animekun32.OsuKDK
import com.animekun32.models.users.UserCompact
import kotlinx.serialization.json.JsonObject

/**
 * The list of all medals, matched against what a user has earned.
 *
 * osu! only returns the medals a user *earned* (ids and dates). The list of all medals with their
 * names, descriptions and icons is not in the API, so you give it to the catalog as JSON.
 * See the Medals guide in the docs for how to export it once.
 */
class MedalCatalog(medals: List<Medal>) {

    /** Every medal, in the order they were given. */
    val medals: List<Medal> = medals.toList()

    private val byId: Map<Int, Medal> = this.medals.associateBy { it.id }
    private val bySlug: Map<String, Medal> = this.medals.associateBy { it.slug }

    /** The groupings in the order they first appear, for example "Skill" and "Hush-Hush". */
    val groupings: List<String> = this.medals.map { it.grouping }.distinct()

    val size: Int get() = medals.size

    fun byId(id: Int): Medal? = byId[id]
    fun bySlug(slug: String): Medal? = bySlug[slug]
    fun inGrouping(grouping: String): List<Medal> = medals.filter { it.grouping == grouping }

    /** The medals a user earned, newest first. Medals missing from this catalog are left out, see [unknownFor]. */
    fun achievedBy(user: UserCompact): List<UserMedal> = achievedBy(user.userAchievements.orEmpty())

    fun achievedBy(achievements: List<UserCompact.UserAchievement>): List<UserMedal> =
        achievements
            .mapNotNull { a -> byId[a.achievementId]?.let { UserMedal(it, a.achievedAt) } }
            .sortedByDescending { it.achievedAt }

    /** The medals a user does not have yet, in catalog order. */
    fun missingFor(user: UserCompact): List<Medal> {
        val owned = user.userAchievements.orEmpty().map { it.achievementId }.toSet()
        return medals.filter { it.id !in owned }
    }

    /** Medals the user earned that this catalog doesn't know. If this isn't empty, export the list again. */
    fun unknownFor(user: UserCompact): List<UserCompact.UserAchievement> =
        user.userAchievements.orEmpty().filter { it.achievementId !in byId }

    fun progress(user: UserCompact): MedalProgress =
        MedalProgress(earned = achievedBy(user).size, total = size)

    companion object {
        /**
         * Reads the medal list from JSON: either an array of medals, or an object with an
         * `achievements` array (the data the osu! profile page holds).
         */
        fun fromJson(text: String): MedalCatalog {
            val json = OsuKDK.json
            val element = json.parseToJsonElement(text)
            val medalsJson = if (element is JsonObject) {
                element["achievements"]?.toString()
                    ?: throw IllegalArgumentException("Expected an array of medals, or an object with an \"achievements\" array")
            } else text
            return MedalCatalog(json.decodeFromString<List<Medal>>(medalsJson))
        }
    }
}

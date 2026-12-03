package com.animekun32.models

import com.animekun32.OsuKDK
import com.animekun32.models.medals.MedalCatalog
import com.animekun32.models.users.UserCompact
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Offline tests. The medals below are made-up samples shaped like the osu! website's medal list,
 * not real osu! medals.
 */
class MedalCatalogTest {

    private val medalsJson = """
        [
          {"id": 1, "name": "Sample One", "grouping": "Skill", "ordering": 1, "slug": "sample-one",
           "description": "A made-up medal.", "mode": null, "instructions": null,
           "icon_url": "https://example.com/sample-one.png", "achieved_count": 1200, "achieved_percent": 0.5},
          {"id": 2, "name": "Sample Two", "grouping": "Hush-Hush", "ordering": 1, "slug": "sample-two",
           "description": null, "mode": "osu", "instructions": "Find it out.",
           "icon_url": "https://example.com/sample-two.png", "achieved_count": 30, "achieved_percent": 0.01},
          {"id": 3, "name": "Sample Three", "grouping": "Skill", "ordering": 2, "slug": "sample-three",
           "description": "Another one.", "mode": null, "instructions": null,
           "icon_url": "https://example.com/sample-three.png", "achieved_count": 800, "achieved_percent": 0.3}
        ]
    """.trimIndent()

    private val userJson = """
        {
          "id": 2, "username": "tester",
          "user_achievements": [
            {"achieved_at": "2020-01-01T00:00:00Z", "achievement_id": 1},
            {"achieved_at": "2021-06-01T00:00:00Z", "achievement_id": 3},
            {"achieved_at": "2022-01-01T00:00:00Z", "achievement_id": 99}
          ]
        }
    """.trimIndent()

    private val catalog get() = MedalCatalog.fromJson(medalsJson)
    private val user get() = OsuKDK.json.decodeFromString<UserCompact>(userJson)

    @Test
    fun `the list loads from an array and from the profile page object`() {
        assertEquals(3, catalog.size)
        assertEquals(3, MedalCatalog.fromJson("""{"achievements": $medalsJson}""").size)
        assertFailsWith<IllegalArgumentException> { MedalCatalog.fromJson("""{"other": []}""") }
    }

    @Test
    fun `medals can be looked up and grouped`() {
        assertEquals("Sample Two", catalog.byId(2)?.name)
        assertEquals(3, catalog.bySlug("sample-three")?.id)
        assertNull(catalog.byId(404))
        assertEquals(listOf("Skill", "Hush-Hush"), catalog.groupings)
        assertEquals(listOf(1, 3), catalog.inGrouping("Skill").map { it.id })
        assertEquals("osu", catalog.byId(2)?.mode)
        assertNotNull(catalog.byId(1)?.iconUrl)
    }

    @Test
    fun `earned medals are matched newest first and unknown ones are reported`() {
        val earned = catalog.achievedBy(user)

        assertEquals(listOf(3, 1), earned.map { it.medal.id })
        assertEquals("2021-06-01T00:00:00Z", earned.first().achievedAt)
        assertEquals(listOf(99), catalog.unknownFor(user).map { it.achievementId })
    }

    @Test
    fun `missing medals and progress`() {
        assertEquals(listOf(2), catalog.missingFor(user).map { it.id })

        val progress = catalog.progress(user)
        assertEquals(2, progress.earned)
        assertEquals(3, progress.total)
        assertTrue(progress.percent > 66.6 && progress.percent < 66.7)
    }
}

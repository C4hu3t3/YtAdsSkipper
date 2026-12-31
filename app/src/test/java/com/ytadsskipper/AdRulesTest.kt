package com.ytadsskipper

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AdRulesTest {
    @Test
    fun `matches skip button by id in both apps, whatever the language`() {
        listOf("com.google.android.youtube", "com.google.android.apps.youtube.music").forEach {
            assertEquals(AdAction.SKIP, AdRules.match("$it:id/skip_ad_button", "スキップ", null))
        }
    }

    @Test
    fun `matches labels despite case and typographic characters`() {
        assertEquals(AdAction.SKIP, AdRules.match(null, "Ignorer l\u2019annonce", null))
        assertEquals(AdAction.SKIP, AdRules.match(null, null, " Skip\u00A0Ad "))
        assertEquals(AdAction.CLOSE_BANNER, AdRules.match(null, null, "Fermer l'annonce"))
    }

    @Test
    fun `ignores countdown and unrelated buttons`() {
        assertNull(AdRules.match(null, "Vous pourrez ignorer l'annonce dans 5 s", null))
        assertNull(AdRules.match(null, "Fermer", null))
        assertNull(AdRules.match(null, "Skip", null))
        assertNull(AdRules.match("com.google.android.youtube:id/player_view", null, null))
        assertNull(AdRules.match(null, null, null))
    }
}

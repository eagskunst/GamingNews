package com.eagskunst.emmanuel.gamingnews.core.domain.model

import com.eagskunst.emmanuel.gamingnews.testutil.Fixtures
import org.junit.Assert.assertEquals
import org.junit.Test

class ReviewGameMatcherTest {

    private fun assertMatch(expected: Boolean, headline: String, game: String) = assertEquals(
        "$headline / $game",
        expected,
        ReviewGameMatcher.filter(listOf(Fixtures.newsArticle(title = headline)), listOf(game)).isNotEmpty()
    )

    @Test
    fun `given headlines naming the game when filtered then they match`() {
        assertMatch(true, "Grand Theft Auto 6 review", "Grand Theft Auto VI")
        assertMatch(true, "Invincible Vs Review", "Invincible VS")
        assertMatch(true, "Slay the Spire 2 early access review", "Slay the Spire II")
        assertMatch(true, "The Legend of Zelda: Ocarina of Time (2026) review", "The Legend of Zelda: Ocarina of Time")
        assertMatch(
            true,
            "Gears of War E-Day campaign review - turns out you can teach old Cogs new tricks",
            "Gears of War: E-Day"
        )
        assertMatch(true, "Análisis de Marvel Tōkon: Fighting Souls - Ya seas casual", "MARVEL Tokon: Fighting Souls")
        assertMatch(true, "Mini reseña de Demons’ Night Fever - La mezcla", "Demons' Night Fever")
        assertMatch(true, "Análisis de la campaña Gears of War: E-Day - Un regreso", "Gears of War: E-Day")
        assertMatch(true, "Análisis 007 First Light - Una adaptación fiel", "007 First Light")
        assertMatch(true, "Análisis de Star Fox", "Star Fox")
    }

    @Test
    fun `given headlines about something else when filtered then they do not match`() {
        assertMatch(false, "Mortal Shell 2 review", "Mortal Shell")
        assertMatch(false, "Mortal Shell review", "Mortal Shell II")
        assertMatch(false, "Resident Evil movie review - the best adaptation", "Resident Evil")
        assertMatch(false, "Mega Man X review", "Mega Man 10")
        assertMatch(false, "Análisis de Saros - La secuela de Returnal", "Returnal")
        assertMatch(false, "1666: Amsterdam is buggy and sometimes bewildering", "???")
    }
}

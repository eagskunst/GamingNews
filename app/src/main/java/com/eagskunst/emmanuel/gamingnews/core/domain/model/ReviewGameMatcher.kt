package com.eagskunst.emmanuel.gamingnews.core.domain.model

import java.text.Normalizer
import java.util.Locale

/**
 * Matches review headlines to games by name. A headline matches only when the game it names equals
 * the game's name after normalization, so sequels, spin-offs and movies never match by accident.
 *
 * shortcut: understands the headline shapes of the feeds in review_feeds.json, extend the patterns
 * when adding a feed.
 */
object ReviewGameMatcher {

    // "Mini reseña de TOEM 2 - Un entrañable juego de puzzles"
    private val SPANISH_HEADLINE = Regex(
        "^(?:mini )?(?:reseña|análisis)(?: de la campaña)?(?: de)? (.+?)(?: [-–—] .*)?$",
        RegexOption.IGNORE_CASE
    )

    // "Zelda: Ocarina of Time (2026) review", "Gears of War E-Day campaign review - turns out..."
    private val ENGLISH_HEADLINE = Regex(
        "^(.+?)(?: \\(\\d{4}\\))?(?: early access| campaign)? review(?: [-–—] .*)?$",
        RegexOption.IGNORE_CASE
    )

    private val DIACRITICS = Regex("\\p{Mn}+")
    private val APOSTROPHES = Regex("['’‘]")
    private val SEPARATORS = Regex("[^\\p{L}\\p{N}]+")

    // "i" and "x" are left out: they are often plain letters ("Mega Man X" is not "Mega Man 10").
    private val ROMAN_NUMERALS = mapOf(
        "ii" to "2", "iii" to "3", "iv" to "4", "v" to "5", "vi" to "6", "vii" to "7",
        "viii" to "8", "ix" to "9", "xi" to "11", "xii" to "12", "xiii" to "13", "xiv" to "14",
        "xv" to "15", "xvi" to "16"
    )

    fun filter(articles: List<NewsArticle>, gameNames: List<String>): List<NewsArticle> {
        val names = gameNames.map(::normalize).filterTo(HashSet()) { it.isNotEmpty() }
        return articles.filter { article ->
            reviewedGame(article.title)?.let(::normalize) in names
        }
    }

    private fun reviewedGame(headline: String): String? {
        // NFC so accents in the patterns match feeds that send combining marks.
        val title = TitleMuteMatcher.normalizeWhitespace(headline)
        val match = SPANISH_HEADLINE.find(title) ?: ENGLISH_HEADLINE.find(title)
        return match?.groupValues?.get(1)
    }

    private fun normalize(name: String): String =
        Normalizer.normalize(name, Normalizer.Form.NFD)
            .replace(DIACRITICS, "")
            .replace(APOSTROPHES, "")
            .replace("&", " and ")
            .lowercase(Locale.ROOT)
            .split(SEPARATORS)
            .filter { it.isNotEmpty() }
            .joinToString(" ") { ROMAN_NUMERALS[it] ?: it }
}

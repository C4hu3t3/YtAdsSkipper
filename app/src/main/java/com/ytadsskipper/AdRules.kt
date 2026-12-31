package com.ytadsskipper

enum class AdAction { SKIP, CLOSE_BANNER }

/**
 * Everything that depends on YouTube's interface lives here.
 * When a YouTube update breaks detection, this is the file to change.
 *
 * Labels must match exactly and name the ad explicitly. A bare "Skip" or "Close"
 * is left out because it could belong to an unrelated button.
 */
object AdRules {
    private val skipIds = setOf(
        "skip_ad_button",
        "modern_skip_ad_button",
        "skip_ad_button_container",
    )

    private val skipLabels = setOf(
        "skip ad", "skip ads",
        "ignorer l'annonce", "ignorer les annonces", "ignorer la publicité",
        "passer l'annonce", "passer les annonces",
    )

    private val closeLabels = setOf(
        "close ad", "dismiss ad", "close ad panel",
        "fermer l'annonce", "fermer la publicité", "fermer le panneau des annonces",
    )

    fun match(viewId: String?, text: CharSequence?, description: CharSequence?): AdAction? {
        if (viewId?.substringAfter(":id/") in skipIds) return AdAction.SKIP
        val labels = listOfNotNull(text, description).map(::normalize)
        return when {
            labels.any { it in skipLabels } -> AdAction.SKIP
            labels.any { it in closeLabels } -> AdAction.CLOSE_BANNER
            else -> null
        }
    }

    private fun normalize(label: CharSequence) = label.toString()
        .replace('\u2019', '\'')
        .replace('\u00A0', ' ')
        .trim()
        .lowercase()
}

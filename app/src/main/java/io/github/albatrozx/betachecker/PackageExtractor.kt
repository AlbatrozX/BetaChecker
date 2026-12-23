package io.github.albatrozx.betachecker

/**
 * Extrait un nom de package Android depuis un texte partagé :
 * lien Play Store, lien de test, market://, ou package brut.
 */
object PackageExtractor {

    private val packagePattern = Regex(
        """(?<![\w.])([a-z][a-z0-9_]*(?:\.[a-z][a-z0-9_]*)+)(?![\w.])"""
    )
    private val idPattern = Regex("""[?&]id=([a-zA-Z][\w]*(?:\.[\w]+)+)""")
    private val testingPattern = Regex("""play\.google\.com/apps/testing/([a-zA-Z][\w]*(?:\.[\w]+)+)""")

    private val ignored = setOf(
        "play.google.com", "www.google.com", "google.com",
        "apps.testing", "store.apps", "details.id"
    )

    fun extract(text: String?): String? {
        if (text.isNullOrBlank()) return null
        val trimmed = text.trim()

        testingPattern.find(trimmed)?.let { return clean(it.groupValues[1]) }
        idPattern.find(trimmed)?.let { return clean(it.groupValues[1]) }

        // Package brut exact.
        if (isValidPackage(trimmed)) return trimmed

        // Dernier recours : premier motif ressemblant à un package,
        // en ignorant les domaines connus.
        return packagePattern.findAll(trimmed)
            .map { it.groupValues[1] }
            .firstOrNull { it !in ignored && isValidPackage(it) }
    }

    fun isValidPackage(candidate: String): Boolean {
        if (candidate.length !in 3..255) return false
        val parts = candidate.split('.')
        if (parts.size < 2) return false
        return parts.all { part ->
            part.isNotEmpty() &&
                part.first().isLetter() &&
                part.all { it.isLetterOrDigit() || it == '_' }
        }
    }

    private fun clean(candidate: String): String? =
        candidate.trim().trimEnd('.', ',', ')', ']').takeIf { isValidPackage(it) }

    fun betaUrl(packageName: String): String =
        "https://play.google.com/apps/testing/$packageName"

    fun storeUrl(packageName: String): String =
        "https://play.google.com/store/apps/details?id=$packageName"
}

package io.github.albatrozx.betachecker

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PackageExtractorTest {

    @Test
    fun `lien Play Store partage`() {
        val text = "Regarde https://play.google.com/store/apps/details?id=com.whatsapp&hl=fr"
        assertEquals("com.whatsapp", PackageExtractor.extract(text))
    }

    @Test
    fun `lien de test`() {
        assertEquals(
            "org.mozilla.firefox",
            PackageExtractor.extract("https://play.google.com/apps/testing/org.mozilla.firefox")
        )
    }

    @Test
    fun `market uri`() {
        assertEquals(
            "com.spotify.music",
            PackageExtractor.extract("market://details?id=com.spotify.music")
        )
    }

    @Test
    fun `package brut`() {
        assertEquals("com.discord", PackageExtractor.extract("  com.discord  "))
    }

    @Test
    fun `texte sans package`() {
        assertNull(PackageExtractor.extract("bonjour tout le monde"))
        assertNull(PackageExtractor.extract(""))
        assertNull(PackageExtractor.extract(null))
    }

    @Test
    fun `urls construites`() {
        assertEquals(
            "https://play.google.com/apps/testing/com.whatsapp",
            PackageExtractor.betaUrl("com.whatsapp")
        )
        assertEquals(
            "https://play.google.com/store/apps/details?id=com.whatsapp",
            PackageExtractor.storeUrl("com.whatsapp")
        )
    }
}

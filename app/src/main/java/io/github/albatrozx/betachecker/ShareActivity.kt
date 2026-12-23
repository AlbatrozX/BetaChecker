package io.github.albatrozx.betachecker

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

/**
 * Point d'entrée « Partager / Ouvrir avec » : invisible, comme l'originale.
 * Reçoit le texte partagé (lien Play Store le plus souvent), en extrait le
 * package et ouvre la page bêta dans la WebView intégrée.
 */
class ShareActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedText = when (intent?.action) {
            Intent.ACTION_SEND -> intent.getStringExtra(Intent.EXTRA_TEXT)
            Intent.ACTION_PROCESS_TEXT ->
                intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString()
            Intent.ACTION_VIEW -> intent.dataString
            else -> null
        }

        val packageName = PackageExtractor.extract(sharedText)
        if (packageName != null) {
            startActivity(
                Intent(this, WebViewActivity::class.java)
                    .putExtra(WebViewActivity.EXTRA_URL, PackageExtractor.betaUrl(packageName))
            )
        } else {
            Toast.makeText(this, R.string.no_package_found, Toast.LENGTH_LONG).show()
        }
        finish()
    }
}

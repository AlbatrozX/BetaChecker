package com.albatrozx.betachecker

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast

object BetaOpener {

    /**
     * Ouvre la page bêta en Custom Tab du navigateur par défaut.
     *
     * Aucune permission requise (contrairement à une WebView, qui exige
     * INTERNET) : la page profite de la session Google du navigateur et
     * le retour ramène proprement à l'application d'origine. Aucun
     * arrière-plan de notre côté : l'activité se ferme aussitôt.
     *
     * Le Play Store intercepte parfois les liens /apps/testing/ et affiche
     * une erreur ou « programme fermé » alors que la page web fonctionne.
     * On cible donc explicitement le navigateur par défaut quand il existe.
     */
    fun openBetaPage(context: Context, packageName: String) {
        openInBrowser(context, PackageExtractor.betaUrl(packageName))
    }


    fun openInBrowser(context: Context, url: String) {
        val uri = Uri.parse(url)
        val browserPackage = defaultBrowserPackage(context)
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            // Protocole Custom Tabs, sans dépendance AndroidX :
            // session nulle = onglet personnalisé simple du navigateur.
            putExtras(android.os.Bundle().apply { putBinder("android.support.customtabs.extra.SESSION", null) })
            putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1)
            if (browserPackage != null) setPackage(browserPackage)
            if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            // Repli : sélecteur système sans package imposé.
            try {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, uri).apply {
                        if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
            } catch (e2: ActivityNotFoundException) {
                Toast.makeText(context, R.string.no_browser, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun defaultBrowserPackage(context: Context): String? {
        val probe = Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com")).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
        }
        val resolved = context.packageManager.resolveActivity(
            probe, PackageManager.MATCH_DEFAULT_ONLY
        ) ?: return null
        val pkg = resolved.activityInfo.packageName
        // Ne jamais renvoyer vers le Play Store pour une page de test.
        return pkg.takeIf { it != "com.android.vending" && it != "android" }
    }
}


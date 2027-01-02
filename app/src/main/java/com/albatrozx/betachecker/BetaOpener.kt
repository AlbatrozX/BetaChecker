package com.albatrozx.betachecker

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast

object BetaOpener {

    private const val ACTION_CUSTOM_TABS_CONNECTION =
        "android.support.customtabs.action.CustomTabsService"
    private const val EXTRA_CUSTOM_TABS_SESSION =
        "android.support.customtabs.extra.SESSION"
    private const val EXTRA_CUSTOM_TABS_TITLE_VISIBILITY =
        "android.support.customtabs.extra.TITLE_VISIBILITY"

    // Ordre de repli si le navigateur par défaut ne sait pas faire de
    // Custom Tab (sélecteur de liens, WebView intégrée, etc.).
    private val KNOWN_BROWSERS = listOf(
        "com.android.chrome",
        "com.sec.android.app.sbrowser",
        "org.mozilla.firefox",
        "com.brave.browser",
        "com.microsoft.emmx",
        "com.opera.browser",
        "com.duckduckgo.mobile.android",
    )

    /**
     * Ouvre la page bêta en Custom Tab d'un vrai navigateur.
     *
     * Aucune permission requise : BetaChecker n'a pas de WebView et pas
     * INTERNET, c'est le navigateur qui affiche la page avec sa session
     * Google. Le point fragile corrigé en 2.2.1 : avant, on épinglait le
     * gestionnaire VIEW par défaut sans vérifier qu'il expose le service
     * Custom Tabs. Si le défaut devient un sélecteur de liens ou une
     * WebView tierce, l'ouverture échoue ou rebondit dans un autre
     * navigateur. On ne choisit donc qu'un package qui expose réellement
     * CustomTabsService, sinon repli en ACTION_VIEW simple sans extras.
     */
    fun openBetaPage(context: Context, packageName: String) {
        openInBrowser(context, PackageExtractor.betaUrl(packageName))
    }

    fun openInBrowser(context: Context, url: String) {
        val uri = Uri.parse(url)
        val customTabPackage = customTabPackage(context)
        if (customTabPackage != null) {
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                addCategory(Intent.CATEGORY_BROWSABLE)
                // Protocole Custom Tabs sans dépendance AndroidX :
                // session nulle documentée = onglet personnalisé simple.
                putExtras(
                    android.os.Bundle().apply {
                        putBinder(EXTRA_CUSTOM_TABS_SESSION, null)
                    }
                )
                putExtra(EXTRA_CUSTOM_TABS_TITLE_VISIBILITY, 1)
                setPackage(customTabPackage)
                if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            if (tryStart(context, intent)) return
        }
        // Repli propre : aucun extra Custom Tab, aucun package imposé.
        // Android laisse le navigateur par défaut ou le sélecteur décider.
        val fallback = Intent(Intent.ACTION_VIEW, uri).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        if (!tryStart(context, fallback)) {
            Toast.makeText(context, R.string.no_browser, Toast.LENGTH_LONG).show()
        }
    }

    private fun tryStart(context: Context, intent: Intent): Boolean =
        try {
            context.startActivity(intent)
            true
        } catch (e: ActivityNotFoundException) {
            false
        } catch (e: SecurityException) {
            false
        }

    /**
     * Package capable d'afficher un Custom Tab, ou null.
     * Priorité : navigateur par défaut s'il le supporte, puis navigateurs
     * connus installés, puis tout gestionnaire VIEW qui expose le service.
     */
    private fun customTabPackage(context: Context): String? {
        val pm = context.packageManager
        val probe = Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com")).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
        }
        val defaultPackage = pm.resolveActivity(probe, PackageManager.MATCH_DEFAULT_ONLY)
            ?.activityInfo?.packageName
            ?.takeIf { it != "com.android.vending" && it != "android" }
        if (defaultPackage != null && supportsCustomTabs(pm, defaultPackage)) {
            return defaultPackage
        }
        for (candidate in KNOWN_BROWSERS) {
            if (supportsCustomTabs(pm, candidate)) return candidate
        }
        @Suppress("DEPRECATION")
        val handlers = pm.queryIntentActivities(probe, PackageManager.MATCH_ALL)
        return handlers.asSequence()
            .map { it.activityInfo.packageName }
            .distinct()
            .firstOrNull {
                it != "com.android.vending" && it != "android" &&
                    supportsCustomTabs(pm, it)
            }
    }

    private fun supportsCustomTabs(pm: PackageManager, packageName: String): Boolean {
        val serviceIntent = Intent(ACTION_CUSTOM_TABS_CONNECTION).setPackage(packageName)
        @Suppress("DEPRECATION")
        return pm.resolveService(serviceIntent, 0) != null
    }
}

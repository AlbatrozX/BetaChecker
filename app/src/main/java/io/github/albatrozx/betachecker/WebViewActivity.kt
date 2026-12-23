package io.github.albatrozx.betachecker

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.webkit.CookieManager
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast

/**
 * Page bêta dans une WebView intégrée, plutôt que le navigateur.
 *
 * Invisible au lanceur (aucune icône) : on n'y arrive que par
 * Partager -> « Vérifier la bêta ». Cookies + JavaScript activés pour
 * que la page testing affiche le bon état une fois connecté.
 *
 * Limite Google connue : la connexion sur accounts.google.com est
 * bloquée dans les WebView (erreur 403 disallowed_useragent, politique
 * OAuth de Google depuis 2021). On intercepte donc toute navigation
 * vers accounts.google.com et on l'ouvre dans le navigateur, où la
 * connexion fonctionne. Bouton secours permanent en haut, au cas où.
 */
class WebViewActivity : Activity() {

    private lateinit var webView: WebView
    private var betaUrl: String = ""

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        betaUrl = intent?.getStringExtra(EXTRA_URL).orEmpty()
        if (betaUrl.isBlank()) {
            finish()
            return
        }

        webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val url = request?.url?.toString() ?: return false
                    if (isGoogleAccounts(url)) {
                        // Connexion Google bloquée en WebView : navigateur.
                        Toast.makeText(
                            this@WebViewActivity,
                            R.string.google_login_browser,
                            Toast.LENGTH_LONG
                        ).show()
                        BetaOpener.openInBrowser(this@WebViewActivity, betaUrl)
                        finish()
                        return true
                    }
                    return false
                }
            }
        }
        CookieManager.getInstance().apply {
            setAcceptCookie(true)
            setAcceptThirdPartyCookies(webView, true)
        }

        val openBrowser = Button(this).apply {
            text = getString(R.string.open_in_browser)
            setOnClickListener {
                BetaOpener.openInBrowser(this@WebViewActivity, webView.url ?: betaUrl)
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            addView(openBrowser)
            addView(
                webView,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    0,
                    1f
                )
            )
        }
        setContentView(layout)
        webView.loadUrl(betaUrl)
    }

    override fun onPause() {
        super.onPause()
        CookieManager.getInstance().flush()
    }

    override fun onDestroy() {
        if (::webView.isInitialized) webView.destroy()
        super.onDestroy()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            @Suppress("DEPRECATION")
            super.onBackPressed()
        }
    }

    companion object {
        const val EXTRA_URL = "io.github.albatrozx.betachecker.URL"

        fun isGoogleAccounts(url: String): Boolean =
            url.startsWith("https://accounts.google.com/")
    }
}

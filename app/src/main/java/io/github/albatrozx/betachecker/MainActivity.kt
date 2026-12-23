package io.github.albatrozx.betachecker

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Écran visible, exceptionnellement, pour le test : confirme que
 * l'application est installée, affiche sa version et permet un essai.
 * Le comportement principal reste invisible : Partager -> Vérifier la bêta.
 */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val version = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
        } catch (e: Exception) {
            "?"
        }

        val pad = (24 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(pad, pad, pad, pad)
        }

        layout.addView(TextView(this).apply {
            text = getString(R.string.app_name)
            textSize = 28f
            gravity = Gravity.CENTER
        })
        layout.addView(TextView(this).apply {
            text = getString(R.string.main_installed, version)
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, pad / 2, 0, pad / 2)
        })
        layout.addView(TextView(this).apply {
            text = getString(R.string.main_howto)
            textSize = 15f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, pad)
        })
        layout.addView(Button(this).apply {
            text = getString(R.string.main_test_button)
            setOnClickListener {
                BetaOpener.openBetaPage(this@MainActivity, EXAMPLE_PACKAGE)
            }
        })
        layout.addView(Button(this).apply {
            text = getString(R.string.main_settings_button)
            setOnClickListener {
                startActivity(
                    Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        })

        setContentView(layout)
    }

    companion object {
        private const val EXAMPLE_PACKAGE = "org.mozilla.firefox"
    }
}

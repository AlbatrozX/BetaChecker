import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Signature stable : keystore privé hors dépôt (local) ou secrets Actions.
// Même signature à chaque version = mise à jour par-dessus, sans désinstaller.
val keystorePropsFile = rootProject.file("../betachecker-private/keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.exists()) keystorePropsFile.inputStream().use { load(it) }
}
fun signingValue(env: String, prop: String): String? =
    System.getenv(env)?.takeIf { it.isNotBlank() } ?: keystoreProps.getProperty(prop)

android {
    namespace = "io.github.albatrozx.betachecker"
    compileSdk = 35

    defaultConfig {
        applicationId = "io.github.albatrozx.betachecker"
        minSdk = 26
        targetSdk = 35
        versionCode = 20100
        versionName = "2.1.0"
    }

    signingConfigs {
        create("stable") {
            val store = signingValue("BETACHECKER_KEYSTORE", "storeFile")
            if (store != null) {
                storeFile = file(store)
                storePassword = signingValue("BETACHECKER_KEYSTORE_PASSWORD", "storePassword")
                keyAlias = signingValue("BETACHECKER_KEY_ALIAS", "keyAlias") ?: "betachecker"
                keyPassword = signingValue("BETACHECKER_KEY_PASSWORD", "keyPassword")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("stable")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

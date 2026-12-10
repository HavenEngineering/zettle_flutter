plugins {
    id("com.android.application")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.ovatu.zettle_example"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    defaultConfig {
        applicationId = providers.environmentVariable("ZETTLE_APP_ID").orNull
            ?: "com.ovatu.zettle_example"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName

        val redirectScheme = providers.environmentVariable("ZETTLE_REDIRECT_SCHEME").orNull ?: "your-scheme"
        val redirectHost = providers.environmentVariable("ZETTLE_REDIRECT_HOST").orNull ?: "your-host"
        manifestPlaceholders["redirectScheme"] = redirectScheme
        manifestPlaceholders["redirectHost"] = redirectHost
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    packaging {
        resources {
            // Zettle SDK 2.66+ pulls in OkHttp 5 logging-interceptor, which ships
            // the same OSGi manifest as jspecify. Android does not use it.
            excludes += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
    }
}

flutter {
    source = "../.."
}

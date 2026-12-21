import java.util.Properties

plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
    // Firebase (App Distribution / FCM): butuh android/app/google-services.json (tidak di-commit, ada di .gitignore).
    id("com.google.gms.google-services")
}

android {
    namespace = "com.eastonpark.owner_easton_mobile"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.eastonpark.owner_easton_mobile"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    // Kunci upload Play Store. key.properties + upload-keystore.jks ada di root proyek (di luar git,
    // lihat .gitignore). Tanpa key.properties (mis. clone baru) release ditandatangani kunci debug
    // supaya `flutter run --release` tetap jalan, TAPI hasilnya tidak boleh diunggah ke Play Store.
    val keyProps = Properties().apply {
        val f = rootProject.file("../key.properties")
        if (f.exists()) f.inputStream().use { load(it) }
    }
    val punyaKunciRilis = keyProps.getProperty("storeFile") != null

    signingConfigs {
        if (punyaKunciRilis) {
            create("rilis") {
                storeFile = rootProject.file("../" + keyProps.getProperty("storeFile"))
                storePassword = keyProps.getProperty("storePassword")
                keyAlias = keyProps.getProperty("keyAlias")
                keyPassword = keyProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName(if (punyaKunciRilis) "rilis" else "debug")
        }
    }
}

flutter {
    source = "../.."
}

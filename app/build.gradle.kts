plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Set by GitHub Actions, or locally by the maintainer. Without it, release builds are unsigned.
val keystoreFile: String? = System.getenv("KEYSTORE_FILE")

android {
    namespace = "com.ytadsskipper"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ytadsskipper"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    if (keystoreFile != null) {
        val fixedKey = signingConfigs.create("fixed") {
            storeFile = file(keystoreFile)
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = "ytadsskipper"
            keyPassword = System.getenv("KEYSTORE_PASSWORD")
        }
        // Same key for both, so a debug build can replace a release without uninstalling.
        buildTypes.configureEach { signingConfig = fixedKey }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.04.01"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")

    testImplementation("junit:junit:4.13.2")
}

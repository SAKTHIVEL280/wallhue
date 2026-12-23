plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose)
}

// The same dedicated release key is required on every public release.
val releaseKeystorePath = providers.environmentVariable("WALLHUE_RELEASE_KEYSTORE").orNull
val releaseKeystorePassword = providers.environmentVariable("WALLHUE_RELEASE_KEYSTORE_PASSWORD").orNull
val releaseSigningReady = releaseKeystorePath?.takeIf { it.isNotBlank() }?.let { file(it).isFile } == true &&
    !releaseKeystorePassword.isNullOrBlank()

android {
    namespace = "dev.fl3xy.wallhue"
    compileSdk = 37

    defaultConfig {
        applicationId = "dev.fl3xy.wallhue"
        minSdk = 34
        targetSdk = 37
        versionCode = 3
        versionName = "1.0.2"
    }
    signingConfigs {
        if (releaseSigningReady) {
            create("wallhueRelease") {
                storeFile = file(releaseKeystorePath!!)
                storeType = "PKCS12"
                storePassword = releaseKeystorePassword
                keyAlias = "wallhue-release"
                keyPassword = releaseKeystorePassword
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.findByName("wallhueRelease")
        }
    }
    buildFeatures { compose = true; buildConfig = true; aidl = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// Do not emit a debug-signed or unsigned release if credentials are missing.
val requireReleaseSigning = tasks.register("requireWallhueReleaseSigning") {
    doLast {
        check(releaseSigningReady) {
            "Release signing requires WALLHUE_RELEASE_KEYSTORE and WALLHUE_RELEASE_KEYSTORE_PASSWORD. Use assembleDebug for local testing."
        }
    }
}
val releasePackagingTasks = setOf(
    "validateSigningRelease", "packageRelease", "packageReleaseBundle", "signReleaseBundle", "assembleRelease", "bundleRelease",
)
tasks.configureEach {
    if (name in releasePackagingTasks) dependsOn(requireReleaseSigning)
}

kotlin {
    compilerOptions {
        optIn.addAll(
            "androidx.compose.material3.ExperimentalMaterial3ExpressiveApi",
            "androidx.compose.material3.ExperimentalMaterial3Api",
        )
    }
}

dependencies {
    testImplementation(libs.junit)
    implementation(platform(libs.compose.bom))
    implementation(libs.material3)
    implementation(libs.icons)
    implementation(libs.ui)
    implementation(libs.activity.compose)
    implementation(libs.core.ktx)
    implementation(libs.material)
    implementation(libs.shizuku.api)
    implementation(libs.shizuku.provider)
    implementation(libs.hiddenapibypass)
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")
}

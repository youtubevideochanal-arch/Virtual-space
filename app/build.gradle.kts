plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.example.recordingspace"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.example.recordingspace"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0"
    }
}

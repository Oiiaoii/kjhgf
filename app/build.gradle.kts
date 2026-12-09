plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.floatimage.app"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.floatimage.app"
        minSdk = 28
        targetSdk = 33
        versionCode = 34
        versionName = "3.4"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

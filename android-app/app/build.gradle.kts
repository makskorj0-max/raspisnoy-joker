plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "ru.makskorj0.raspisnoyjoker"
    compileSdk = 35
    defaultConfig {
        applicationId = "ru.makskorj0.raspisnoyjoker"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

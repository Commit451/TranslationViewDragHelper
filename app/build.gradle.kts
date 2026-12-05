plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.translationviewdraghelper.sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.commit451.translationviewdraghelper.sample"
        minSdk = 21
        targetSdk = 36
        versionCode = 100
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}


dependencies {
    implementation(libs.appcompat)
    implementation(project(":translationviewdraghelper"))
}

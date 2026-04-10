plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.snapprise"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.snapprise"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"

        // BuildConfig fields from gradle properties or env
        buildConfigField("String", "ADMIN_PIN", "\"${project.findProperty("SNAPPRISE_ADMIN_PIN") ?: "1234"}\"")
        buildConfigField("String", "FIREBASE_PROJECT_ID", "\"${project.findProperty("SNAPPRISE_FIREBASE_PROJECT_ID") ?: ""}\"")
        buildConfigField("int", "LOCAL_SERVER_PORT", "${project.findProperty("SNAPPRISE_LOCAL_SERVER_PORT") ?: "8080"}")
        buildConfigField("long", "SESSION_TIMEOUT_MS", "${project.findProperty("SNAPPRISE_SESSION_TIMEOUT_MS") ?: "300000"}L")
    }

    buildTypes {
        release {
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

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:ui"))
    implementation(project(":core:model"))
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":presentation"))

    implementation(libs.core.ktx)
    implementation(libs.activity.compose)

    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)

    implementation(libs.navigation.compose)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.lifecycle.runtime.compose)
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.daniel.fooddelivery"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.daniel.fooddelivery"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Java/Kotlin compatibility
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {

    // -------------------------------
    // ANDROIDX CORE + LIFECYCLE
    // -------------------------------
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx.v2100)
    implementation(libs.androidx.runtime.livedata)

    // -------------------------------
    // COMPOSE BASE
    // -------------------------------
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.foundation)
    implementation(libs.firebase.database)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)

    // -------------------------------
    // COMPOSE TOOLS (DEBUG)
    // -------------------------------
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // -------------------------------
    // ACCOMPANIST
    // -------------------------------
    implementation(libs.accompanist.pager)
    implementation(libs.accompanist.pager.indicators)

    // -------------------------------
    // IMÁGENES
    // -------------------------------
    implementation(libs.coil.compose)
    implementation(libs.glide)

    // -------------------------------
    // CONSTRAINTLAYOUT COMPOSE
    // -------------------------------
    implementation(libs.androidx.constraintlayout.compose)

    // -------------------------------
    // GSON
    // -------------------------------
    implementation(libs.gson)

    // -------------------------------
    // TESTING
    // -------------------------------
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
}




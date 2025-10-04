//import org.json.JSONObject
//
//
//buildscript {
//    repositories {
//        mavenCentral()
//        google()
//    }
//    dependencies {
//        classpath("org.json:json:20231013")
//    }
//}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    id("kotlin-kapt")
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 34

    buildFeatures {
        buildConfig = true
        compose = true
    }

    defaultConfig {
        applicationId = "com.example.myapplication"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

//        val secretsFile = rootProject.file("secrets.json")
//        val secrets = if (secretsFile.exists()) {
//            JSONObject(secretsFile.readText())
//        } else {
//            JSONObject()
//        }
//
//        val authToken = secrets.optString("TMDB_AUTH_TOKEN", "")
//        val apiKey = secrets.optString("TMDB_API_KEY", "")
//
//        buildConfigField("String", "TMDB_AUTH_TOKEN", "\"$authToken\"")
//        buildConfigField("String", "TMDB_API_KEY", "\"$apiKey\"")

        // Simple JSON parsing using regex
        val secretsFile = rootProject.file("secrets.json")
        val secretsText = if (secretsFile.exists()) secretsFile.readText() else "{}"
        val regex = """"(\w+)"\s*:\s*"([^"]*)"""".toRegex()
        val secrets = regex.findAll(secretsText).associate { it.groupValues[1] to it.groupValues[2] }

        val authToken = secrets["TMDB_AUTH_TOKEN"] ?: ""
        val apiKey = secrets["TMDB_API_KEY"] ?: ""

        buildConfigField("String", "TMDB_AUTH_TOKEN", "\"$authToken\"")
        buildConfigField("String", "TMDB_API_KEY", "\"$apiKey\"")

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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.material.icons.extended)
//    implementation("com.squareup.retrofit2:retrofit:2.9.0")
//    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
//    implementation("com.squareup.okhttp3:okhttp:4.12.0")
//    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
//    implementation("io.coil-kt:coil-compose:2.5.0")

    implementation(libs.retrofit2)
//    implementation(libs.retrofit2.converter-gson)
    implementation(libs.okhttp3)
//    implementation(libs.okhttp3.logging-interceptor)
//    implementation(libs.coil-compose)

    implementation(libs.okhttp3.logging.interceptor)
    implementation(libs.retrofit2.converter.gson)
    implementation(libs.coil.compose)

    implementation(libs.moshi)
    implementation(libs.moshi.kotlin)
    implementation(libs.moshi.converter)

//    implementation(libs.navigationCompose)
    // Use direct dependency as a fallback for navigation-compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

//    implementation(libs.org.json)
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}

// No forced JavaPoet override; rely on Hilt/Dagger to supply compatible version

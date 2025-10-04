// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Ensure JavaPoet with canonicalName() is on the buildscript classpath for Gradle plugins (e.g., Hilt task)
        classpath("com.squareup:javapoet:1.13.0")
    }
}

// No global forced overrides; let plugins and processors resolve compatible versions

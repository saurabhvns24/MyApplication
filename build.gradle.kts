// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.kapt) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.ktlint) apply false
}

// Base plugin for common configuration
subprojects {
    apply(plugin = "base")
    
  /*  tasks.register("clean", Delete::class) {
        delete(rootProject.buildDir)
    }*/

    tasks.register<Delete>("cleanBuildFolder") {
        delete(rootProject.buildDir)
    }
}
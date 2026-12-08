
// Configuration générale du projet
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // Plugin KSP
    alias(libs.plugins.ksp) apply false

    // Plugin Hilt
    alias(libs.plugins.hilt.android) apply false
}

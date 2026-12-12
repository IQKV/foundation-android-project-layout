// Plugins are declared here and applied by the modules that need them.
//
// Android Gradle plugin 9 compiles Kotlin natively (built-in Kotlin), so the
// `org.jetbrains.kotlin.android` plugin is deliberately absent; the Compose
// compiler plugin below is what aligns the Kotlin Gradle plugin to 2.5.0.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    alias(libs.plugins.ktlint)
}

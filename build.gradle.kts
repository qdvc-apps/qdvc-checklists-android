plugins {
    id("com.android.application") version "9.5.3" apply false
    // AGP 9 compiles Kotlin itself (built-in Kotlin), so there is no
    // org.jetbrains.kotlin.android plugin any more. Declaring the Compose
    // compiler plugin here also pins the Kotlin Gradle plugin, and so the
    // Kotlin compiler, to this version instead of AGP's bundled default.
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.21" apply false
    // KSP 2.3.x is versioned independently of Kotlin and supports AGP 9's
    // built-in Kotlin.
    id("com.google.devtools.ksp") version "2.3.14" apply false
}

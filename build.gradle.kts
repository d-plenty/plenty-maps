plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(plenty.plugins.kotlin.compose) apply false
}

// Plenty Maps version. Raising it (or changing this file) on main publishes a release (see .github/workflows/android.yml). versionCode keeps climbing from the old 0.x releases so updates install over them.
val plentyVersion = "0.4.1"
rootProject.extra["versionName"] = plentyVersion
rootProject.extra["versionCode"] = 1000 + plentyVersion.split(".").map { it.toInt() }.let { it[0] * 10000 + it[1] * 100 + it[2] }

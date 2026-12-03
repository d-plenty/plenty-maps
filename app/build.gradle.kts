// Plenty Maps: CoMaps' own Android app (android/app at the engine's version), with Plenty's look and
// features on top. Kept close to CoMaps' build so their updates merge in easily (tools/plenty/upstream.py).
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

val appName = "Plenty Maps"
val appId = "org.plentysoftware.maps"

android {
    namespace = "app.organicmaps"

    // required for stripWebReleaseDebugSymbols
    ndkVersion = "28.2.13676358"

    dependenciesInfo {
        // Disables dependency metadata when building APKs for IzzyOnDroid, F-Droid, and Codeberg releases.
        includeInApk = false
        // Disables dependency metadata when building Android App Bundles (for Google Play)
        includeInBundle = false
    }

    buildFeatures {
        dataBinding = true
        buildConfig = true
        resValues = true
    }

    // Users are complaining that the app should be re-downloaded from the Play Store after changing the language.
    bundle {
        language {
            enableSplit = false
        }
    }

    compileSdk = providers.gradleProperty("propCompileSdkVersion").get().toInt()

    defaultConfig {
        versionCode = rootProject.ext.get("versionCode") as Int
        versionName = rootProject.ext.get("versionName") as String
        applicationId = appId
        minSdk = 26 // Plenty apps: Android 8 and newer
        targetSdk = providers.gradleProperty("propTargetSdkVersion").get().toInt()
        base.archivesName = "${appName.replace(" ", "")}-${defaultConfig.versionCode!!}"
        ndk.debugSymbolLevel = "full"
        buildConfigField("String", "REVIEW_URL", "\"\"")
        buildConfigField("String", "SUPPORT_MAIL", "\"\"") // Plenty: problems go to GitHub issues instead
        buildConfigField("String", "FLAVOR", "\"fdroid\"") // what CoMaps' F-Droid build is, for the engine
        println("Version: ${versionName!!}")
        println("VersionCode: ${versionCode!!}")
    }

    splits.abi {
        isEnable = project.hasProperty("splitApk").also { println("Create separate apks: $it") }
        reset()
        include("x86", "armeabi-v7a", "arm64-v8a", "x86_64")
        isUniversalApk = true
    }

    // Only bundle wrap.sh when arm64-v8a is actually compiled.
    val buildsArm64 = project.hasProperty("arm64") || project.hasProperty("arm64-v8a") ||
        !(project.hasProperty("arm32") || project.hasProperty("armeabi-v7a") ||
            project.hasProperty("x86") || project.hasProperty("x86_64") || project.hasProperty("x64"))
    if (buildsArm64) {
        sourceSets.getByName("debug") {
            resources.srcDir("src/debugArm64/resources")
        }
    }

    lint {
        disable += "MissingTranslation"
        // https://github.com/organicmaps/organicmaps/issues/3551
        disable += listOf("MissingQuantity", "UnusedQuantity")
        // https://github.com/organicmaps/organicmaps/issues/1077
        disable += "CustomSplashScreen"
        // https://github.com/organicmaps/organicmaps/issues/3610
        disable += "InsecureBaseConfiguration"
        abortOnError = false
    }

    gradle.projectsEvaluated {
        android.applicationVariants.configureEach {
            val taskName = name.replaceFirstChar(transform = Char::uppercase)
            tasks.register<Exec>(name = "run$taskName") {
                dependsOn("install$taskName")
                commandLine(
                    android.adbExecutable,
                    "shell",
                    "am",
                    "start",
                    "-n",
                    "$applicationId/app.organicmaps.DownloadResourcesActivity",
                    "-a",
                    "android.intent.action.MAIN",
                    "-c",
                    "android.intent.category.LAUNCHER"
                )
            }
        }
    }

    signingConfigs {
        // CI writes secure.properties from repository secrets (the Plenty Apps key); without it, release builds
        // use the debug key.
        val secure = rootProject.file("secure.properties")
        if (secure.exists()) {
            val p = Properties().apply { secure.inputStream().use { load(it) } }
            create("release") {
                storeFile = rootProject.file(p.getProperty("storeFile"))
                storePassword = p.getProperty("storePassword")
                keyAlias = p.getProperty("keyAlias")
                keyPassword = p.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug" // Allows installing debug and release builds together.
            versionNameSuffix = "-debug"
            resValue("string", "app_name", "$appName Debug")
            resValue("string", "app_home_name", "Maps Debug")
        }
        release {
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs["debug"]
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            resValue("string", "app_name", appName)
            // the phone's home screen shows the short name; "Plenty Maps" everywhere else
            resValue("string", "app_home_name", "Maps")
        }
    }

    // We don't compress these extensions in assets/ because our random FileReader can't read zip-compressed files from apk.
    // TODO: Load all minor files via separate call to ReadAsString which can correctly handle compressed files in zip containers.
    androidResources {
        ignoreAssetsPattern = "!.svn:!.git:!.DS_Store:!*.scc:.*:<dir>_*:!CVS:!thumbs.db:!picasa.ini:!*~"
        noCompress += listOf("txt", "bin", "html", "png", "json", "mwm", "ttf", "sdf", "ui", "config", "csv", "spv", "obj")
        // Some languages not supported by Android require to be specified here to be applied
        localeFilters += listOf("en", "en-rAU", "en-rGB")
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

androidComponents {
  onVariants(selector().withBuildType("debug")) { variant ->
    variant.packaging.jniLibs.useLegacyPackaging.set(true) // for HWAsan
    variant.packaging.jniLibs.keepDebugSymbols.add("**/liborganicmaps.so") // for debug syms
  }

}

dependencies {
    implementation(project(":sdk"))
    // Plenty: the shared Plenty code (from the plenty-apps submodule, see settings.gradle.kts)
    implementation("org.fossify:commons:plenty")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0") // Plenty Connect records
    coreLibraryDesugaring(libs.android.tools.desugar)

    // Google Play Location Services
    // TODO(@pastk): enabled via microG in all flavors,
    // so move google/java/app/organicmaps/location/* into main/ and remove symlinks.
    //
    // Please add symlinks to google/java/app/organicmaps/location for each new gms-enabled flavor below:
    // ```
    // mkdir -p src/$flavor/java/app/organicmaps/
    // ln -sf ../../../../google/java/app/organicmaps/location src/$flavor/java/app/organicmaps/
    // ls -la src/$flavor/java/app/organicmaps/location/GoogleFusedLocationProvider.java
    // ```
    //
    // microG project's FOSS re-implementation of the proprietary libs.google.services.location
    implementation(libs.microg.services.location)
    implementation(libs.androidx.core)
    implementation(platform(libs.jetbrains.kotlin.bom))
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.car.app)
    implementation(libs.androidx.car.app.projected)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.preference)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.work.runtime)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.documentfile)
    implementation(libs.android.material)
    // Fix for app/organicmaps/util/FileUploadWorker.java:14: error: cannot access ListenableFuture
    // https://github.com/organicmaps/organicmaps/issues/6106
    implementation(libs.google.guava)
    implementation(libs.appdevnext.androidchart)

    // Test Dependencies
    androidTestImplementation(libs.androidx.test.junit)
    testImplementation(libs.junit)
    testImplementation(libs.mockito.core)
}

android.applicationVariants.configureEach {
    val authorityValue = "$applicationId.provider"
    buildConfigField("String", "FILE_PROVIDER_AUTHORITY", "\"$authorityValue\"")
    getMergedFlavor().manifestPlaceholders["FILE_PROVIDER_PLACEHOLDER"] = authorityValue
    resValue("string", "app_id", applicationId)
}

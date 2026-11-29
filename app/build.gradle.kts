import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(plenty.plugins.kotlin.compose)
}

val appId = "family.plenty.maps"

android {
    namespace = "family.plenty.maps"
    compileSdk = providers.gradleProperty("propCompileSdkVersion").get().toInt()
    ndkVersion = "28.2.13676358"

    defaultConfig {
        applicationId = appId
        minSdk = 24
        targetSdk = providers.gradleProperty("propTargetSdkVersion").get().toInt()
        versionCode = rootProject.extra["versionCode"] as Int
        versionName = rootProject.extra["versionName"] as String
        buildConfigField("String", "FILE_PROVIDER_AUTHORITY", "\"$appId.provider\"")
        buildConfigField("String", "REPO", "\"d-plenty/plenty-maps\"")
        // Only the CI screenshot check builds with -Pscreenshots. Released apps never have it.
        buildConfigField("boolean", "SCREENSHOTS", if (project.hasProperty("screenshots")) "true" else "false")
        manifestPlaceholders["fileProviderAuthority"] = "$appId.provider"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    signingConfigs {
        // CI writes secure.properties from repository secrets; without it, release builds use the debug key.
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
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
            resValue("string", "app_name", "Plenty Maps Debug")
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug")
            resValue("string", "app_name", "Plenty Maps")
        }
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    // The engine reads these files straight out of the APK, so they must not be compressed.
    androidResources {
        ignoreAssetsPattern = "!.svn:!.git:!.DS_Store:!*.scc:.*:<dir>_*:!CVS:!thumbs.db:!picasa.ini:!*~"
        noCompress += listOf("txt", "bin", "html", "png", "json", "mwm", "ttf", "sdf", "ui", "config", "csv", "spv", "obj")
        generateLocaleConfig = false
    }

    packaging {
        jniLibs.useLegacyPackaging = true
    }

    lint {
        disable += listOf("MissingTranslation", "MissingQuantity", "UnusedQuantity", "InsecureBaseConfiguration")
        abortOnError = false
        checkDependencies = false
        checkReleaseBuilds = true
    }
}

dependencies {
    implementation(project(":sdk"))

    implementation(platform(plenty.compose.bom))
    implementation(plenty.compose.ui)
    implementation(plenty.compose.foundation)
    implementation(plenty.compose.material3)
    implementation(plenty.compose.icons)
    implementation(plenty.compose.ui.tooling.preview)
    debugImplementation(plenty.compose.ui.tooling)
    implementation(plenty.activity.compose)
    implementation(plenty.lifecycle.runtime.compose)
    implementation(plenty.lifecycle.viewmodel.compose)
    implementation(plenty.navigation.compose)
    implementation(plenty.datastore.preferences)
    implementation(plenty.coroutines.android)
    implementation(plenty.zxing)
    implementation(plenty.work.runtime)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.lifecycle.process)
    // Android Auto (beta), the same library version CoMaps uses.
    implementation(libs.androidx.car.app)
    implementation(libs.androidx.car.app.projected)
    coreLibraryDesugaring(libs.android.tools.desugar)

    testImplementation(libs.junit)
}

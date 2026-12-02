import org.gradle.api.initialization.resolve.RepositoriesMode
import java.net.URI

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
        maven { url = URI("https://www.jitpack.io") } // used by the CoMaps engine
    }
    versionCatalogs {
        // The engine's own library list, read straight from the CoMaps submodule so it never drifts, with the
        // build tools moved up to what the other Plenty apps use (so the shared Plenty code builds alongside).
        create("libs") {
            from(files("engine/android/gradle/libs.versions.toml"))
            version("androidGradlePlugin", "9.5.1")
            version("kotlin", "2.4.20")
        }
    }
}

rootProject.name = "PlentyMaps"
include(":app")
// The CoMaps map engine (drawing, search, routing, map downloads), used as is from the submodule.
include(":sdk")
project(":sdk").projectDir = file("engine/android/sdk")
// CoMaps' build for it, moved onto the newer build tools (see the file).
project(":sdk").buildFileName = "../../../tools/plenty/sdk.gradle.kts"

// The shared Plenty code (settings pages, look, Plenty Connect, sharing, recycle bin), the same as every Plenty app.
includeBuild("plenty-apps") {
    dependencySubstitution {
        substitute(module("org.fossify:commons")).using(project(":commons"))
    }
}

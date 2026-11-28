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
        // The engine's own library list, read straight from the CoMaps submodule so it never drifts.
        create("libs") { from(files("engine/android/gradle/libs.versions.toml")) }
        // Plenty Maps' own libraries (Compose and friends).
        create("plenty") { from(files("gradle/plenty.versions.toml")) }
    }
}

rootProject.name = "PlentyMaps"
include(":app")
// The CoMaps map engine (drawing, search, routing, map downloads), used as is from the submodule.
include(":sdk")
project(":sdk").projectDir = file("engine/android/sdk")

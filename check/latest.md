# check: success

- commit: 7998ae439d21db19d8e8a506c49f103e0b0f28c5
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47233242953
- time: 2026-12-04T00:36:53Z

## Errors
```
```
## End of the log
```
> Task :app:preReleaseBuild UP-TO-DATE
> Task :plenty-apps:commons:generateReleaseResources FROM-CACHE
> Task :plenty-apps:commons:packageReleaseResources FROM-CACHE
> Task :plenty-apps:commons:processReleaseNavigationResources FROM-CACHE
> Task :app:generateReleaseResValues FROM-CACHE
> Task :app:dataBindingMergeDependencyArtifactsRelease
> Task :app:generateReleaseResources
> Task :sdk:preBuild UP-TO-DATE
> Task :sdk:preReleaseBuild UP-TO-DATE
> Task :sdk:generateReleaseResources FROM-CACHE
> Task :plenty-apps:commons:dataBindingMergeDependencyArtifactsRelease
> Task :sdk:packageReleaseResources FROM-CACHE
> Task :plenty-apps:commons:parseReleaseLocalResources FROM-CACHE
> Task :plenty-apps:commons:dataBindingGenBaseClassesRelease FROM-CACHE
> Task :plenty-apps:commons:generateReleaseRFile FROM-CACHE
> Task :plenty-apps:commons:kspReleaseKotlin FROM-CACHE
> Task :plenty-apps:commons:compileReleaseKotlin FROM-CACHE
> Task :plenty-apps:commons:javaPreCompileRelease FROM-CACHE
> Task :plenty-apps:commons:compileReleaseJavaWithJavac FROM-CACHE
> Task :plenty-apps:commons:processReleaseManifest FROM-CACHE
> Task :plenty-apps:commons:extractDeepLinksRelease FROM-CACHE
> Task :plenty-apps:commons:prepareLintJarForPublish
> Task :plenty-apps:commons:compressReleaseJavaRes FROM-CACHE
> Task :plenty-apps:commons:extractProguardFiles
> Task :plenty-apps:commons:bundleLibCompileToJarRelease
> Task :plenty-apps:commons:bundleLibRuntimeToJarRelease
> Task :plenty-apps:commons:generateReleaseLintModel
> Task :plenty-apps:commons:createFullJarRelease
> Task :plenty-apps:commons:extractDeepLinksForAarRelease FROM-CACHE
> Task :plenty-apps:commons:checkReleaseAarMetadata
> Task :plenty-apps:commons:extractReleaseAnnotations FROM-CACHE
> Task :plenty-apps:commons:generateReleaseAssets UP-TO-DATE
> Task :plenty-apps:commons:mergeReleaseAssets
> Task :plenty-apps:commons:mergeReleaseGeneratedProguardFiles
> Task :plenty-apps:commons:mergeReleaseConsumerProguardFiles
> Task :plenty-apps:commons:prepareReleaseArtProfile
> Task :plenty-apps:commons:writeReleaseLintModelMetadata
> Task :plenty-apps:commons:writeReleaseAarMetadata
> Task :plenty-apps:commons:mergeReleaseJavaResource
> Task :plenty-apps:commons:lintAnalyzeRelease FROM-CACHE
> Task :plenty-apps:commons:syncReleaseLibJars FROM-CACHE
> Task :plenty-apps:commons:bundleReleaseLocalLintAar
> Task :app:packageReleaseResources
> Task :sdk:processReleaseNavigationResources FROM-CACHE
> Task :app:processReleaseNavigationResources
> Task :sdk:parseReleaseLocalResources FROM-CACHE
> Task :sdk:generateReleaseRFile FROM-CACHE
> Task :app:dataBindingTriggerRelease
> Task :app:generateReleaseBuildConfig
> Task :sdk:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :sdk:generateReleaseBuildConfig FROM-CACHE
> Task :sdk:compileReleaseKotlin NO-SOURCE
> Task :sdk:javaPreCompileRelease FROM-CACHE
> Task :sdk:compileReleaseJavaWithJavac FROM-CACHE
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :sdk:bundleLibCompileToJarRelease
> Task :app:parseReleaseLocalResources
> Task :app:buildKotlinToolingMetadata
> Task :app:extractProguardFiles
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :app:generateReleaseRFile

> Task :app:processReleaseMainManifest
/home/runner/work/plenty-maps/plenty-maps/app/src/main/AndroidManifest.xml Warning:
	uses-permission#com.samsung.android.providers.context.permission.WRITE_USE_APP_FEATURE_SURVEY was tagged at AndroidManifest.xml:0 to remove other declarations but no other declaration present

> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :sdk:extractProguardFiles
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :sdk:generateReleaseLintModel
> Task :sdk:createFullJarRelease
> Task :sdk:prepareLintJarForPublish
> Task :sdk:extractDeepLinksForAarRelease FROM-CACHE
> Task :sdk:checkReleaseAarMetadata
> Task :sdk:extractReleaseAnnotations FROM-CACHE
> Task :sdk:generateReleaseAssets UP-TO-DATE
> Task :sdk:mergeReleaseAssets
> Task :sdk:mergeReleaseGeneratedProguardFiles
> Task :sdk:mergeReleaseConsumerProguardFiles
> Task :sdk:prepareReleaseArtProfile
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:writeReleaseAarMetadata
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar
> Task :app:mergeReleaseResources
> Task :app:dataBindingGenBaseClassesRelease

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:221:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:367:43 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:428:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.

> Task :app:compileReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :app:generateReleaseLintReportModel
> Task :app:lintAnalyzeRelease

> Task :app:lintReportRelease
Wrote HTML report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.html
Wrote SARIF report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.sarif

> Task :app:lintRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1796344473394.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 2m 23s
83 actionable tasks: 50 executed, 33 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```

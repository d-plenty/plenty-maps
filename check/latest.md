# check: success

- commit: 988f1882435ba1646f86103ce375a969da56182c
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47569096185
- time: 2026-12-05T21:12:54Z

## Errors
```
```
## End of the log
```
> Task :plenty-apps:commons:compressDebugJavaRes FROM-CACHE
> Task :plenty-apps:commons:extractDeepLinksRelease FROM-CACHE
> Task :plenty-apps:commons:processReleaseManifest FROM-CACHE
> Task :plenty-apps:commons:prepareLintJarForPublish
> Task :plenty-apps:commons:extractProguardFiles
> Task :plenty-apps:commons:bundleLibRuntimeToJarDebug
> Task :app:compileReleaseJavaWithJavac FROM-CACHE
> Task :app:generateDebugResources FROM-CACHE
> Task :sdk:preDebugBuild UP-TO-DATE
> Task :sdk:generateDebugResources FROM-CACHE
> Task :sdk:packageDebugResources FROM-CACHE
> Task :plenty-apps:commons:generateReleaseLintModel
> Task :plenty-apps:commons:compressReleaseJavaRes FROM-CACHE
> Task :plenty-apps:commons:extractDeepLinksForAarRelease FROM-CACHE
> Task :plenty-apps:commons:bundleLibRuntimeToJarRelease
> Task :plenty-apps:commons:checkReleaseAarMetadata
> Task :plenty-apps:commons:extractReleaseAnnotations FROM-CACHE
> Task :plenty-apps:commons:createFullJarRelease
> Task :plenty-apps:commons:generateReleaseAssets UP-TO-DATE
> Task :plenty-apps:commons:mergeReleaseAssets
> Task :plenty-apps:commons:mergeReleaseGeneratedProguardFiles
> Task :plenty-apps:commons:mergeReleaseConsumerProguardFiles
> Task :plenty-apps:commons:prepareReleaseArtProfile
> Task :plenty-apps:commons:writeReleaseAarMetadata
> Task :plenty-apps:commons:writeReleaseLintModelMetadata
> Task :plenty-apps:commons:mergeReleaseJavaResource
> Task :plenty-apps:commons:lintAnalyzeRelease FROM-CACHE
> Task :plenty-apps:commons:syncReleaseLibJars FROM-CACHE
> Task :app:mergeDebugResources FROM-CACHE
> Task :plenty-apps:commons:bundleReleaseLocalLintAar
> Task :app:packageDebugResources FROM-CACHE
> Task :sdk:processDebugNavigationResources FROM-CACHE
> Task :app:processDebugNavigationResources FROM-CACHE
> Task :app:parseDebugLocalResources FROM-CACHE
> Task :sdk:parseDebugLocalResources FROM-CACHE
> Task :sdk:generateDebugRFile FROM-CACHE
> Task :app:dataBindingGenBaseClassesDebug FROM-CACHE
> Task :app:dataBindingTriggerDebug
> Task :app:generateDebugBuildConfig FROM-CACHE
> Task :app:generateDebugRFile FROM-CACHE
> Task :sdk:generateDebugBuildConfig FROM-CACHE
> Task :sdk:compileDebugKotlin NO-SOURCE
> Task :sdk:javaPreCompileDebug FROM-CACHE
> Task :sdk:compileDebugJavaWithJavac FROM-CACHE
> Task :app:javaPreCompileDebug FROM-CACHE
> Task :sdk:writeDebugAarMetadata
> Task :app:mapDebugSourceSetPaths
> Task :sdk:bundleLibCompileToJarDebug
> Task :app:checkDebugAarMetadata
> Task :app:compileDebugKotlin FROM-CACHE
> Task :app:compileDebugJavaWithJavac FROM-CACHE
> Task :app:compileDebugNavigationResources FROM-CACHE
> Task :app:createDebugCompatibleScreenManifests
> Task :app:extractDeepLinksDebug FROM-CACHE
> Task :sdk:extractDeepLinksDebug FROM-CACHE
> Task :sdk:processDebugManifest FROM-CACHE
> Task :app:processDebugMainManifest FROM-CACHE
> Task :app:processDebugManifest FROM-CACHE
> Task :app:processDebugManifestForPackage FROM-CACHE
> Task :sdk:mapDebugSourceSetPaths
> Task :sdk:compileDebugLibraryResources FROM-CACHE
> Task :app:processDebugResources FROM-CACHE
> Task :app:preDebugUnitTestBuild UP-TO-DATE
> Task :app:javaPreCompileDebugUnitTest FROM-CACHE
> Task :app:compressDebugJavaRes FROM-CACHE
> Task :sdk:compressDebugJavaRes NO-SOURCE
> Task :sdk:bundleLibRuntimeToJarDebug
> Task :app:bundleDebugClassesToRuntimeJar
> Task :app:bundleDebugClassesToCompileJar
> Task :app:buildKotlinToolingMetadata
> Task :app:compileDebugUnitTestKotlin NO-SOURCE
> Task :app:compileDebugUnitTestJavaWithJavac FROM-CACHE
> Task :app:compressDebugUnitTestJavaRes FROM-CACHE
> Task :app:extractDebugUnitTestJavaRes
> Task :app:testDebugUnitTest FROM-CACHE
> Task :app:extractProguardFiles
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :app:processReleaseMainManifest FROM-CACHE
> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :sdk:extractProguardFiles
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :sdk:generateReleaseLintModel
> Task :sdk:createFullJarRelease
> Task :sdk:prepareLintJarForPublish
> Task :sdk:checkReleaseAarMetadata
> Task :app:generateReleaseLintReportModel
> Task :sdk:extractDeepLinksForAarRelease FROM-CACHE
> Task :sdk:extractReleaseAnnotations FROM-CACHE
> Task :sdk:generateReleaseAssets UP-TO-DATE
> Task :sdk:mergeReleaseAssets
> Task :sdk:mergeReleaseGeneratedProguardFiles
> Task :sdk:mergeReleaseConsumerProguardFiles
> Task :sdk:prepareReleaseArtProfile
> Task :sdk:writeReleaseAarMetadata
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar
> Task :app:lintAnalyzeRelease FROM-CACHE

> Task :app:lintReportRelease
Wrote HTML report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.html
Wrote SARIF report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.sarif

> Task :app:lintRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1796505124971.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 50s
148 actionable tasks: 55 executed, 93 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```

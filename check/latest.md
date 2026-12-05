# check: success

- commit: 3618de38b781fc076ac7bb6f73077a982b9609d0
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47495649519
- time: 2026-12-05T08:11:20Z

## Errors
```
```
## End of the log
```
Add android.sync.suppressAgpWarnings=DEPRECATED_DSL to the gradle.properties file to suppress this warning.

> Configure project :plenty-apps:commons
WARNING: The option setting 'android.enableJetifier=true' is deprecated.
The current default is 'false'.
It will be removed in version 10.0 of the Android Gradle plugin.
Add android.sync.suppressAgpWarnings=UNSUPPORTED_PROJECT_OPTION_USE to the gradle.properties file to suppress this warning.

> Task :app:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :plenty-apps:commons:preBuild UP-TO-DATE
> Task :plenty-apps:commons:preReleaseBuild UP-TO-DATE
> Task :app:preBuild UP-TO-DATE
> Task :app:preReleaseBuild UP-TO-DATE
> Task :plenty-apps:commons:generateReleaseResources FROM-CACHE
> Task :plenty-apps:commons:packageReleaseResources FROM-CACHE
> Task :plenty-apps:commons:processReleaseNavigationResources FROM-CACHE
> Task :app:dataBindingMergeDependencyArtifactsRelease
> Task :app:generateReleaseResValues FROM-CACHE
> Task :app:generateReleaseResources FROM-CACHE
> Task :sdk:preBuild UP-TO-DATE
> Task :sdk:preReleaseBuild UP-TO-DATE
> Task :sdk:generateReleaseResources FROM-CACHE
> Task :plenty-apps:commons:dataBindingMergeDependencyArtifactsRelease
> Task :sdk:packageReleaseResources FROM-CACHE
> Task :plenty-apps:commons:parseReleaseLocalResources FROM-CACHE
> Task :plenty-apps:commons:dataBindingGenBaseClassesRelease FROM-CACHE
> Task :plenty-apps:commons:generateReleaseRFile FROM-CACHE
> Task :app:mergeReleaseResources FROM-CACHE
> Task :plenty-apps:commons:kspReleaseKotlin FROM-CACHE
> Task :app:packageReleaseResources FROM-CACHE
> Task :sdk:processReleaseNavigationResources FROM-CACHE
> Task :app:processReleaseNavigationResources FROM-CACHE
> Task :app:parseReleaseLocalResources FROM-CACHE
> Task :sdk:parseReleaseLocalResources FROM-CACHE
> Task :sdk:generateReleaseRFile FROM-CACHE
> Task :app:dataBindingTriggerRelease
> Task :app:generateReleaseBuildConfig FROM-CACHE
> Task :app:generateReleaseRFile FROM-CACHE
> Task :sdk:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :sdk:generateReleaseBuildConfig FROM-CACHE
> Task :sdk:compileReleaseKotlin NO-SOURCE
> Task :sdk:javaPreCompileRelease FROM-CACHE
> Task :plenty-apps:commons:compileReleaseKotlin FROM-CACHE
> Task :plenty-apps:commons:javaPreCompileRelease FROM-CACHE
> Task :sdk:compileReleaseJavaWithJavac FROM-CACHE
> Task :plenty-apps:commons:compileReleaseJavaWithJavac FROM-CACHE
> Task :plenty-apps:commons:extractDeepLinksRelease FROM-CACHE
> Task :plenty-apps:commons:processReleaseManifest FROM-CACHE
> Task :plenty-apps:commons:extractProguardFiles
> Task :plenty-apps:commons:bundleLibCompileToJarRelease
> Task :app:dataBindingGenBaseClassesRelease FROM-CACHE
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :sdk:bundleLibCompileToJarRelease
> Task :app:buildKotlinToolingMetadata
> Task :app:extractProguardFiles
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :sdk:extractProguardFiles
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :plenty-apps:commons:generateReleaseLintModel
> Task :plenty-apps:commons:prepareLintJarForPublish
> Task :plenty-apps:commons:compressReleaseJavaRes FROM-CACHE
> Task :plenty-apps:commons:bundleLibRuntimeToJarRelease
> Task :plenty-apps:commons:checkReleaseAarMetadata
> Task :sdk:generateReleaseLintModel
> Task :plenty-apps:commons:createFullJarRelease
> Task :plenty-apps:commons:extractDeepLinksForAarRelease FROM-CACHE
> Task :plenty-apps:commons:extractReleaseAnnotations FROM-CACHE
> Task :plenty-apps:commons:generateReleaseAssets UP-TO-DATE
> Task :plenty-apps:commons:mergeReleaseAssets
> Task :plenty-apps:commons:mergeReleaseGeneratedProguardFiles
> Task :plenty-apps:commons:mergeReleaseConsumerProguardFiles
> Task :plenty-apps:commons:prepareReleaseArtProfile
> Task :plenty-apps:commons:writeReleaseAarMetadata
> Task :plenty-apps:commons:writeReleaseLintModelMetadata
> Task :plenty-apps:commons:mergeReleaseJavaResource
> Task :plenty-apps:commons:lintAnalyzeRelease FROM-CACHE
> Task :app:compileReleaseKotlin FROM-CACHE
> Task :plenty-apps:commons:syncReleaseLibJars FROM-CACHE
> Task :plenty-apps:commons:bundleReleaseLocalLintAar
> Task :app:compileReleaseJavaWithJavac FROM-CACHE
> Task :app:processReleaseMainManifest FROM-CACHE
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
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar
> Task :app:lintAnalyzeRelease FROM-CACHE

> Task :app:lintReportRelease
Wrote HTML report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.html
Wrote SARIF report to file:///home/runner/work/plenty-maps/plenty-maps/app/build/reports/lint-results-release.sarif

> Task :app:lintRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1796458236299.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 42s
83 actionable tasks: 38 executed, 45 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```

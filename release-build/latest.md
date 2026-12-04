# release-build: success

- commit: 7998ae439d21db19d8e8a506c49f103e0b0f28c5
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47233242978
- time: 2026-12-04T01:11:03Z

## Errors
```
```
## End of the log
```
C/C++: [211/218] Building CXX object android/sdk/src/main/cpp/CMakeFiles/organicmaps.dir/Unity/unity_2_cxx.cxx.o
C/C++: [212/218] Building CXX object libs/search/CMakeFiles/search.dir/Unity/unity_2_cxx.cxx.o
C/C++: [213/218] Linking CXX static library libs/search/libsearch.a
C/C++: [214/218] Building CXX object android/sdk/src/main/cpp/CMakeFiles/organicmaps.dir/Unity/unity_1_cxx.cxx.o
C/C++: [215/218] Building CXX object android/sdk/src/main/cpp/CMakeFiles/organicmaps.dir/Unity/unity_0_cxx.cxx.o
C/C++: [216/218] Building CXX object libs/map/CMakeFiles/map.dir/Unity/unity_0_cxx.cxx.o
C/C++: [217/218] Linking CXX static library libs/map/libmap.a
C/C++: [218/218] Linking CXX shared library /home/runner/work/plenty-maps/plenty-maps/engine/android/sdk/build/intermediates/cxx/RelWithDebInfo/4e454y5c/obj/arm64-v8a/liborganicmaps.so

> Task :sdk:preReleaseBuild UP-TO-DATE
> Task :sdk:mergeReleaseJniLibFolders
> Task :sdk:prepareReleaseArtProfile
> Task :sdk:mergeReleaseNativeLibs
> Task :sdk:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :sdk:generateReleaseBuildConfig FROM-CACHE
> Task :app:mergeReleaseArtProfile
> Task :sdk:copyReleaseJniLibsProjectOnly
> Task :sdk:generateReleaseResources FROM-CACHE
> Task :app:mergeReleaseNativeLibs
> Task :app:stripReleaseDebugSymbols
> Task :app:expandReleaseL8ArtProfileWildcards
> Task :sdk:packageReleaseResources FROM-CACHE
> Task :sdk:processReleaseNavigationResources FROM-CACHE
> Task :sdk:parseReleaseLocalResources FROM-CACHE
> Task :sdk:generateReleaseRFile FROM-CACHE
> Task :sdk:compileReleaseKotlin NO-SOURCE
> Task :sdk:javaPreCompileRelease FROM-CACHE
> Task :sdk:compileReleaseJavaWithJavac FROM-CACHE
> Task :sdk:mergeReleaseGeneratedProguardFiles
> Task :sdk:exportReleaseConsumerProguardFiles
> Task :app:buildKotlinToolingMetadata
> Task :app:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :app:checkReleaseDuplicateClasses
> Task :app:generateReleaseResValues FROM-CACHE
> Task :app:dataBindingMergeDependencyArtifactsRelease
> Task :app:generateReleaseResources FROM-CACHE
> Task :app:mergeReleaseResources FROM-CACHE
> Task :app:packageReleaseResources FROM-CACHE
> Task :app:processReleaseNavigationResources FROM-CACHE
> Task :app:parseReleaseLocalResources FROM-CACHE
> Task :app:dataBindingGenBaseClassesRelease FROM-CACHE
> Task :app:dataBindingTriggerRelease
> Task :app:generateReleaseBuildConfig FROM-CACHE
> Task :app:generateReleaseRFile FROM-CACHE
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :sdk:bundleLibCompileToJarRelease
> Task :sdk:writeReleaseAarMetadata
> Task :app:mapReleaseSourceSetPaths
> Task :app:compileReleaseKotlin FROM-CACHE
> Task :app:compileReleaseJavaWithJavac FROM-CACHE
> Task :app:compileReleaseNavigationResources
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:checkReleaseAarMetadata
> Task :app:extractDeepLinksRelease FROM-CACHE
> Task :sdk:extractDeepLinksRelease FROM-CACHE
> Task :sdk:processReleaseManifest FROM-CACHE
> Task :app:processReleaseMainManifest FROM-CACHE
> Task :app:processReleaseManifest
> Task :sdk:mapReleaseSourceSetPaths
> Task :sdk:bundleLibRuntimeToJarRelease
> Task :app:processReleaseManifestForPackage
> Task :app:extractProguardFiles
> Task :app:compressReleaseJavaRes
> Task :sdk:compressReleaseJavaRes NO-SOURCE
> Task :sdk:compileReleaseLibraryResources
> Task :app:mergeReleaseJavaResource
> Task :app:mergeReleaseStartupProfile
> Task :app:generateReleaseAssets UP-TO-DATE
> Task :sdk:generateReleaseAssets UP-TO-DATE
> Task :app:extractReleaseNativeDebugMetadata
> Task :sdk:mergeReleaseAssets
> Task :app:mergeReleaseAssets
> Task :app:extractReleaseVersionControlInfo
> Task :sdk:createFullJarRelease
> Task :sdk:extractProguardFiles
> Task :sdk:generateReleaseLintModel
> Task :sdk:prepareLintJarForPublish
> Task :app:generateReleaseLintVitalReportModel
> Task :sdk:checkReleaseAarMetadata
> Task :sdk:extractDeepLinksForAarRelease FROM-CACHE
> Task :sdk:extractReleaseAnnotations FROM-CACHE
> Task :sdk:mergeReleaseConsumerProguardFiles
> Task :sdk:mergeReleaseJavaResource
> Task :sdk:syncReleaseLibJars FROM-CACHE
> Task :sdk:bundleReleaseLocalLintAar
> Task :app:compressReleaseAssets
> Task :sdk:writeReleaseLintModelMetadata
> Task :sdk:generateReleaseLintVitalModel
> Task :app:validateSigningRelease
> Task :app:writeReleaseAppMetadata
> Task :app:writeReleaseSigningConfigVersions
> Task :app:processReleaseResources
> Task :app:mergeReleaseGeneratedProguardFiles
> Task :app:expandReleaseArtProfileWildcards
> Task :sdk:lintVitalAnalyzeRelease
> Task :app:mergeReleaseNativeDebugMetadata
> Task :app:lintVitalAnalyzeRelease
> Task :app:lintVitalReportRelease
> Task :app:lintVitalRelease
> Task :app:minifyReleaseWithR8
> Task :app:convertShrunkResourcesToBinaryRelease
> Task :app:optimizeReleaseResources
> Task :app:l8DexDesugarLibRelease
> Task :app:compileReleaseArtProfile
> Task :app:packageRelease
> Task :app:createReleaseApkListingFileRedirect
> Task :app:assembleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_7-1796346165638.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 8m 7s
132 actionable tasks: 89 executed, 43 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.8.2/userguide/configuration_cache_enabling.html
```

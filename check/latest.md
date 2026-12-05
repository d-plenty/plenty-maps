# check: failure

- commit: 3bf98ec9f818cf987424252355a71a00a1f4cd6c
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47516326869
- time: 2026-12-05T11:55:12Z

## Errors
```
/home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
        if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                            ^
  symbol:   variable colorPrimary
  location: class attr
--
/home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
        if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                            ^
  symbol:   variable colorPrimary
  location: class attr
--
FAILURE: Build completed with 2 failures.

1: Task failed with an exception.
-----------
* What went wrong:
Execution failed for task ':app:compileReleaseJavaWithJavac' (registered by plugin 'com.android.internal.application').
> Compilation failed; see the compiler output below.
  /home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
          if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                              ^
    symbol:   variable colorPrimary
    location: class attr
--
* What went wrong:
Execution failed for task ':app:compileDebugJavaWithJavac' (registered by plugin 'com.android.internal.application').
> Compilation failed; see the compiler output below.
  /home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
          if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                              ^
    symbol:   variable colorPrimary
    location: class attr
```
## End of the log
```
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:141:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:141:28 'static field PROTOCOL_AIM: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:142:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:142:28 'static field PROTOCOL_YAHOO: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:143:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:143:28 'static field PROTOCOL_MSN: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:144:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:144:28 'static field PROTOCOL_ICQ: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:145:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:145:28 'static field PROTOCOL_SKYPE: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:146:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:146:28 'static field PROTOCOL_GOOGLE_TALK: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:147:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:147:28 'static field PROTOCOL_QQ: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:148:25 'class Im : Any, ContactsContract.CommonDataKinds.CommonColumns, ContactsContract.DataColumnsWithJoins' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:148:28 'static field PROTOCOL_JABBER: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/helpers/VcfExporter.kt:171:66 'static fun getBitmap(p0: ContentResolver!, p1: Uri!): Bitmap!' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/interfaces/ItemMoveCallback.kt:23:40 'val adapterPosition: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/interfaces/ItemMoveCallback.kt:23:64 'val adapterPosition: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/models/SimpleContact.kt:68:38 'static fun compare(p0: String!, p1: String!): Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/models/SimpleContact.kt:88:38 'static fun compare(p0: String!, p1: String!): Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/models/contacts/Contact.kt:242:34 'static fun compare(p0: String!, p1: String!): Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/models/contacts/Contact.kt:261:38 'static fun compare(p0: String!, p1: String!): Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/FingerprintTab.kt:22:35 'constructor(): Handler' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/MyRecyclerView.kt:20:37 'constructor(): Handler' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/MyRecyclerView.kt:232:23 'val adapterPosition: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/RenamePatternTab.kt:135:24 Java type mismatch: inferred type is 'Date?', but 'Date' was expected.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/bottomactionmenu/BottomActionMenuItemPopup.kt:124:35 'val defaultDisplay: Display!' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/bottomactionmenu/BottomActionMenuItemPopup.kt:124:50 'val width: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/bottomactionmenu/BottomActionMenuView.kt:144:35 'val defaultDisplay: Display!' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/fossify/commons/views/bottomactionmenu/BottomActionMenuView.kt:144:50 'val width: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/connect/ConnectJoinActivity.kt:222:32 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/connect/ConnectJoinActivity.kt:235:32 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/connect/FamilyContacts.kt:301:24 Unnecessary non-null assertion (!!) on a non-null receiver of type 'JsonObject'.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/settings/ColourDialog.kt:54:13 'lateinit' is unnecessary: definitely initialized in constructors.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/settings/ColourDialog.kt:55:13 'lateinit' is unnecessary: definitely initialized in constructors.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/settings/ColourDialog.kt:56:13 'lateinit' is unnecessary: definitely initialized in constructors.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/settings/ColourDialog.kt:57:13 'lateinit' is unnecessary: definitely initialized in constructors.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/settings/PlentySettingsScreen.kt:402:30 'var isChecked: Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/ui/PlentyUi.kt:345:30 'var isChecked: Boolean' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/welcome/PlentyWelcome.kt:155:16 'var statusBarColor: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/welcome/PlentyWelcome.kt:156:16 'var navigationBarColor: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/welcome/PlentyWelcome.kt:344:20 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/welcome/PlentyWelcome.kt:366:32 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-maps/plenty-maps/plenty-apps/commons/src/main/kotlin/org/plentysoftware/welcome/PlentyWelcome.kt:426:32 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.

> Task :plenty-apps:commons:compileDebugJavaWithJavac
> Task :plenty-apps:commons:compressDebugJavaRes FROM-CACHE
> Task :plenty-apps:commons:bundleLibCompileToJarDebug
> Task :plenty-apps:commons:bundleLibRuntimeToJarDebug

> Task :app:compileDebugKotlin
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyAlertBuilder.kt:36:18 This declaration overrides a deprecated member but is not marked as deprecated itself. Add the '@Deprecated' annotation or suppress the diagnostic.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:300:37 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:315:83 Unnecessary safe call on a non-null receiver of type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:336:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:485:43 Condition is always 'false'.
w: file:///home/runner/work/plenty-maps/plenty-maps/app/src/main/java/org/plentysoftware/maps/PlentyMapsSync.kt:546:45 Elvis operator (?:) always returns the left operand of non-nullable type 'BookmarkCategory'.

> Task :app:compileDebugJavaWithJavac FAILED
/home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
        if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                            ^
  symbol:   variable colorPrimary
  location: class attr
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 error
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1796471610622.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-maps/plenty-maps/build/reports/problems/problems-report.html

FAILURE: Build completed with 2 failures.

1: Task failed with an exception.
-----------
* What went wrong:
Execution failed for task ':app:compileReleaseJavaWithJavac' (registered by plugin 'com.android.internal.application').
> Compilation failed; see the compiler output below.
  /home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
          if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                              ^
    symbol:   variable colorPrimary
    location: class attr
  Note: Some input files use or override a deprecated API.
  Note: Recompile with -Xlint:deprecation for details.
  1 error

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
==============================================================================

2: Task failed with an exception.
-----------
* What went wrong:
Execution failed for task ':app:compileDebugJavaWithJavac' (registered by plugin 'com.android.internal.application').
> Compilation failed; see the compiler output below.
  /home/runner/work/plenty-maps/plenty-maps/app/src/main/java/app/organicmaps/search/SearchStartList.java:114: error: cannot find symbol
          if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
                                                                              ^
    symbol:   variable colorPrimary
    location: class attr
  Note: Some input files use or override a deprecated API.
  Note: Recompile with -Xlint:deprecation for details.
  1 error

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
==============================================================================

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.8.2/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD FAILED in 1m 42s
137 actionable tasks: 85 executed, 52 from cache
```

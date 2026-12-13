# Phase 1 automated verification

**State:** build and focused device gates passed; user reports manual validation successful and Phase 1 is explicitly accepted; see PLAN A01.
**Implementation:** [PLAN snapshot P1](../PLAN.md), [complete source/build/test delta](evidence/implementation.patch), relative to B0 fb4c5f8260b60d2eb13333be8dc656215159f500.
**Environment:** macOS aarch64; pinned Gradle 9.6.0, Kotlin 2.4.21, AGP 9.5.3, KSP 2.3.6, Java/Kotlin targets 21; existing Gradle Java 25 daemon criterion. Device emulator-5554, Pixel_10a / Android 17 as reported by installation. No data clear/uninstall.

## Invocations and task/runner facts

All shell commands ran from /Users/dru/gitbase/showly. Memory limits were command-local; gradle.properties was not modified.

Initial compatibility build:
```text
./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug --console=plain
```

Full required build/test/shrinking/lint gate:
```text
./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug --console=plain
```

| ID / check | Exit / observed result | Execution / count / limit |
| --- | --- | --- |
| P1-V01 / initial compatibility build above | 0; BUILD SUCCESSFUL in 2m 8s; 692 actionable tasks, all 692 executed | Fresh native common compilation/metadata plus owning Dagger application compiled/packaged with pinned Metro; APK assembly, not runtime testing |
| P1-V02 / full gate above | 0; BUILD SUCCESSFUL in 3m 19s; 2175 actionable tasks: 1484 executed, 691 up-to-date | Debug source compilation carried from V01; test APK compilation executed. Release compilation, R8 and lint executed. Eight project unit-test tasks executed; 23 NO-SOURCE. Unit runner case/failure/skip totals not independently extracted, so no unit-case count claimed |
| P1-V03 / ./gradlew :app:installDebug :app:installDebugAndroidTest --console=plain | 0; BUILD SUCCESSFUL in 11s; 727 actionable tasks: 2 executed, 725 up-to-date | Both app/test APKs installed on one device; no uninstall/clear. Installation is not test execution |
| P1-V04 / instrumentation command below | 0; OK (11 tests), 2.35 seconds | Fresh execution of nine original tests plus two pilot tests; no failures; separate skip count not emitted. [Small runner output](device-tests.log) retained |
| P1-V05 / ./gradlew :app:dependencyInsight --dependency dev.zacsweers.metro --configuration debugRuntimeClasspath --console=plain | 0; BUILD SUCCESSFUL in 1s; full report inspected | dev.zacsweers.metro:runtime and runtime-jvm resolve to 1.6.1 via common/app. No includeDagger or interop-dagger was added for this accessor-only bridge. Not a complete final dependency-removal audit |
| P1-V06 / jar + javap checks below | 0 | Actual generated debug graph/factory confirms deferred object construction; details below |
| P1-V07 / source and scoped Git review | Reviewed phase diff; final whitespace/scope checks recorded in report | Only intended Phase 1 code/build/test changes; prior user-approved status/planning edits excluded from implementation patch |

Instrumentation:
```text
adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.CommonGraphPilotTest,com.michaldrabik.showly2.di.FragmentMembersInjectionTest,com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner
```

Executed non-NO-SOURCE unit tasks: app, repository, ui-discover, ui-progress-movies, ui-search, ui-statistics, ui-statistics-movies, ui-trakt-sync. Their task success is distinguished from the explicit eleven-case device runner result. No assertions or baselines were weakened.

## Actual generated initialization

Inspected the built artifact (IDE file search excludes generated jars):
```text
jar tf common/build/intermediates/compile_library_classes_jar/debug/bundleLibCompileToJarDebug/classes.jar
javap -p -c -classpath common/build/intermediates/compile_library_classes_jar/debug/bundleLibCompileToJarDebug/classes.jar 'com.michaldrabik.common.di.CommonGraph$Impl'
javap -p -c -classpath common/build/intermediates/compile_library_classes_jar/debug/bundleLibCompileToJarDebug/classes.jar 'com.michaldrabik.common.dispatchers.DefaultCoroutineDispatchers$MetroFactory' 'com.michaldrabik.common.dispatchers.DefaultCoroutineDispatchers$MetroFactory$Companion'
```

The graph constructor calls MetroFactory.create and wraps that factory in DoubleCheck.provider; it does not construct DefaultCoroutineDispatchers. The accessor invokes the stored provider. The factory's create allocates only the factory; invoke calls newInstance, which invokes DefaultCoroutineDispatchers's constructor. This distinguishes graph/factory creation from actual object construction and confirms no eager dispatcher resolution was introduced into bootstrap. The actual dispatcher fields/body are unchanged.

The pilot runtime tests additionally verify:
- Same native graph returns the same dispatcher; another isolated test graph returns a distinct instance; Main/IO/Default/Unconfined remain the original kotlinx Dispatchers values.
- Dagger component creation and workerFactory lookup make zero calls to a counting facade around the real native graph. First actual App member-injection demand calls it.
- The real SettingsRepository and two freshly constructed ShowsMoviesSyncWorkers receive the exact same native dispatcher instance. Tests use an isolated attached App fixture, never replace the running production graph, never call fixture.onCreate, doWork or enqueue work.

The counting facade observes accessor demand; generated bytecode independently verifies native object construction timing. Neither is an allocation benchmark.

## Reconciliation, compatibility and limits

One original common interface alias and scoped implementation now have one native equivalent; the old root module include is removed and one graph dependency is supplied in the existing lazy bootstrap. No visibility widening, competing dispatcher provider, changed production scope frequency or new startup thread/blocking boundary. Application and ViewModel components remain Dagger. All 79 ViewModel registrations/139 case scopes/33 Android registrations/four worker routes and their hooks remain unchanged.

Pinned Metro 1.6.1 resolved and compiled on actual Kotlin 2.4.21/AGP/Gradle inputs, including debug/test and release compilation/R8. No compatibility/version suppression, toolchain upgrade, experimental Kotlin option or unsupported bridge was needed. This verifies the Phase 1 slice, not future root/interop phases.

Existing resource/deprecation/Unsafe warnings were retained; no unrelated suppressions or StrictMode policy changes. Intermittent Search-widget/query crash remains unresolved/currently not reproducible; investigation deferred. Signed release packaging/runtime remains unverified under the existing missing-keystore limit. Worker tests establish construction, not scheduling/backend delivery; saved-state tests are focused, not exhaustive process-death coverage. Full backup restore and performance are not claimed.

No failing compilation, assertion or required gate was observed. A read-only inspection handoff delayed output; its completed output was recovered. Editor alias/analysis warnings during automatic sync did not require source workarounds. Full successful logs were inspected and summarized rather than copied into the repository.

## Launch and final handoff inspection

Android CLI run completed successfully with the verified debug APK, install-options=-r and MainActivity, retaining app data. The first android layout inspection exited 1 because continuous FrameLayout events prevented idle detection; this is recorded as a UI-inspection tooling limit, not a test pass or diagnosed application failure. android layout --device=emulator-5554 --no-idle exited 0 and showed the active/focused Showly application on its Progress screen with normal navigation controls. This establishes a launched screen, not complete data/UX parity; user M01–M03 remain pending.

The initial hand-built snapshot did not reverse-check for one new file; no source changed. New-file hunks were recaptured using read-only git diff --no-index (exit 1 means differences exist) to preserve exact content/newline metadata. The corrected git apply --reverse --check exited 0, confirming the retained patch matches the current saved implementation. This read-only check did not apply or revert any change.

Manual results/acceptance: [checklist](manual-validation.md). Phase 2 remains unauthorized.

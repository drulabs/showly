# Phase 4 automated verification — passed; Phase 4 accepted

Authorized by user's “all the changes committed and pushed. execute next phase now.” Phase 3 accepted; clean branch experiment/metro matches origin at 056ee28707b797ea83a862fa3f03465bcbf484c4 (user Phase 3 commit). No pre-existing working-tree delta (shell-274/275). Phase 4 only; no Phase 5, skill edits, staging/commit/push.

Native conversion: 60 production files across ui-base non-worker infrastructure and ui-discover; 12 ViewModel registrations and 21 child cases, 18 application-scoped infrastructure classes, one Android contribution and its existing member annotation/hook, native Discover provider. New ViewModelScope lifetime token and matching scope on the existing ViewModelComponent retain legacy ViewModelScoped annotation/definition for unconverted cases; no new graph or registry. Three ui-base worker assisted declarations and Dagger processing remain unchanged. ui-discover drops its Dagger compiler/runtime and KSP plugin; includeJavax retains shared ApplicationContext recognition. T02–T04 remain temporary.

Pinned source checks: Metro 1.6.1 ClassKey.kt, SingleIn.kt and GraphExtension.kt confirm native class-key, lifetime and graph-extension syntax. Tagged interop documentation request failed; no API inference from that failed fetch. Existing root Class-key interop option remains unchanged. Actual integration compile determines compatibility.

shell-276 PASSED, exit 0, 1m14s, 687 tasks (131 executed/556 up-to-date): ./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :ui-base:clean :ui-discover:clean :app:assembleDebug --console=plain

This clean rebuild validates mixed native/legacy production graph composition with the existing Class-key option and matching child scopes; no compatibility workaround or toolchain adjustment needed. Original native replacements exactly match the planned import/annotation and twelve alias-signature transformations; no provider/constructor/business body change. Original thirteen contribution keys (twelve ViewModels, one Android) match the native set exactly. Source audit leaves only three ui-base worker assisted declarations, their two Named imports, GraphViewModelFactory Provider contract and ui-base Dagger build integration. ui-discover has no Dagger/javax DI declaration.

shell-277 PASSED, exit 0, 3m, 2162 tasks (374 executed/1788 up-to-date); both debug app and instrumentation APKs installed on Pixel_10a(AVD), Android 17. Exact gate: ./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug :app:installDebug :app:installDebugAndroidTest --console=plain

Unit task execution observed for app, repository, ui-discover, ui-search, ui-progress-movies, ui-statistics/ui-statistics-movies and ui-trakt-sync; many other modules NO-SOURCE. Unit XML case counts were not aggregated. Up-to-date/NO-SOURCE/SKIPPED tasks do not imply fresh test-body execution. Release R8 is compilation/minification evidence, not signed-release runtime. Existing toolchain/diagnostic settings remain unchanged; constructor-position native Inject advisory warnings are unsuppressed.

New Phase4MixedGraphTest adds two production graph tests; existing fifteen tests remain unchanged. shell-278 actual runner PASSED, exit 0, OK (17 tests), 2.456s. [Runner output and exact command](device-tests.log). Both new mixed tests passed: native cases cache within one child and differ across children while legacy Main cases retain their own scope on those same children; native Discover and legacy collection Class/Provider creator lookups resolve the same parent settings object. Existing whole-registry 79/33 key equality, deferred creators, AndroidX store/key/extras/saved state, automatic four-Fragment attachment, early worker configuration and all four legacy assisted worker/fallback constructions passed unchanged.

## Resolved scoped audit

Four invocations, each with two distinct project tasks (no Gradle repeated-task collapse):
`./gradlew --no-daemon --max-workers=2 :ui-discover:dependencyInsight --configuration <configuration> --dependency dagger :ui-base:dependencyInsight --configuration <configuration> --dependency dagger --console=plain`

| Session | Configuration | Observed result |
| --- | --- | --- |
| shell-279 | debugCompileClasspath | ui-discover no Dagger match; ui-base Dagger 2.60.1/interop-dagger 1.6.1 retained; exit 0, 7s, 2 tasks executed |
| shell-280 | releaseCompileClasspath | Same compile attribution; exit 0, 6s, 2 tasks executed |
| shell-281 | debugRuntimeClasspath | Both retain Dagger/interop; ui-discover paths explicitly through ui-base; exit 0, 8s, 2 tasks executed |
| shell-282 | releaseRuntimeClasspath | Same runtime attribution; exit 0, 6s, 2 tasks executed |

Separate shell-283/284 commands:
`./gradlew --no-daemon --max-workers=2 :ui-discover:dependencies --configuration <configuration> :ui-base:dependencies --configuration <configuration> --console=plain`
Actual configurations: kspDebugKotlinProcessorClasspath and kspReleaseKotlinProcessorClasspath. Both exit 0, 6s, two tasks executed. ui-discover: no dependencies. ui-base: dagger-compiler 2.60.1 retained for its three assisted workers. KSP task names can remain registered/skipped by integration even when a module no longer declares a KSP plugin/processor; no claim that task existence proves processing. Complete reports inspected; no required transitive excluded.

This phase removes ui-discover's direct legacy integration, not the runtime artifacts required by its mixed ui-base dependency. Final all-project/test/plugin/removal audit remains Phase 10. Room KSP untouched. [Independent 60/60 source reconciliation](evidence/target-reconciliation.md) and selected 17-test runtime boundary checks complement the dependency reports.

## Installed runnable smoke

shell-285: `android run --device=emulator-5554 --apks=/Users/dru/gitbase/showly/app/build/outputs/apk/debug/app-debug.apk --install-options=-r --activity=com.michaldrabik.showly2.ui.main.MainActivity`, exit 0, forced delta reinstall/restart of the verified unchanged APK; no installed data clear.

shell-286: `android layout --device=emulator-5554 --no-idle`, exit 0: active Showly Progress. shell-287 taps observed Discover navigation target (540,2239); shell-288 layout exit 0 shows actual What If...?/Phineas and Ferb results and existing Disney/Animation filters. shell-289 taps the observed network chip (438,483); shell-290 layout exit 0 shows rendered NETWORK sheet, populated network choices, Disney checked and Apply. Thus native member first-use and creator integration execute through the real rendered UI, in addition to the automatic attachment regression test. No filter changes applied.

shell-291 Back key; shell-292 layout exit 0 confirms Discover returned with the same filters. Broader manual M01–M05/M09 subsequently completed by the user (PLAN A04); this smoke does not establish all sheet/state/recreation routes. No screenshot baseline or policy changed.

shell-293 `adb -s emulator-5554 logcat -d -b crash -t 100` exited 0 with empty crash output after the route. Full gates, 17 device tests, scoped source/resolved audits and installed launch/Discover/network-sheet smoke passed. The then-retained application/build/test review patch included 62 tracked files and two new files over 056ee28707b797ea83a862fa3f03465bcbf484c4. `git apply --reverse --check .modernization/plans/dagger-to-metro/phase-4/evidence/implementation.patch` passed (shell-297, exit 0); git diff --check passed (shell-298, exit 0). No application changes after the passing gates. Scope/verification/manual records and the Phase 3 committed-reference correction are documentation outside this application patch. No staged changes, commit/push or later-phase implementation.

User reports manual validation complete and explicitly approves Phase 4 (PLAN A04). Acceptance-time reverse-check passed (shell-301); patch removed under the user's retention preference. At acceptance Phase 4 was uncommitted over Phase 3. Its accepted delta is now preserved in user commit 0192f6e003f659d2a8b0263287650e8b6b8fc56a, verified clean and matching origin before Phase 5 (shell-305/306); no agent commit/push. A few movie/show posters did not load; [observation unresolved, investigation deferred outside migration scope](../follow-ups/missing-posters/report.md), possibly pre-existing but not established. Search crash unresolved/currently not reproducible/investigation deferred; pre-existing StrictMode untouched. No signed-release runtime/restore/backend/full process-death/performance claim.

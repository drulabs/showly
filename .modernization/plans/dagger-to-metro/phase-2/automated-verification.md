# Phase 2 automated verification — passed; Phase 2 accepted

Baseline: accepted and user-committed Phase 1, `4360ec4cad8b3fca700dae8a99f028059c5088b7`. Authorization: [PLAN P02](../PLAN.md). Phase 2 manual validation and explicit acceptance are recorded in PLAN A02; no additional test rerun is implied by that acceptance.

## Integration diagnostics and corrections

All invocations use the pinned toolchain and the approved command-local memory settings:
`./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug --console=plain`.

- shell-200: failed at app Kotlin compilation after 31s, 684 actionable tasks (8 executed, 676 up-to-date). Metro requires explicit provider return types for app ServicesModule/WorkModule. Added ConnectivityManager/WorkManager types; provider bodies unchanged.
- shell-201: failed after 14s, 684 tasks (2 executed, 682 up-to-date). Metro reported UnprocessedUpstreamDeclaration for internal provider declarations in data-local and feature Android/provider modules despite existing Dagger processing. Applied Metro plugin and includeDagger metadata in the fourteen diagnosed modules, retaining legacy declarations and processors. This upstream compilation integration is explicitly included in Phase 2.
- shell-202: failed during plugin application after 7s: Metro applied before Kotlin cannot find the Kotlin extension. Reordered Metro after Kotlin; no toolchain or architecture change.
- shell-203: failed after 31s, 533 tasks (3 executed, 530 up-to-date). Metro rejects scopes on aliases. Removed the redundant Singleton on LocalDataModule's Binds alias; MainLocalDataSource remains Singleton. No provider body or lifetime owner changed.
- shell-204: failed after 25s, 553 tasks (13 executed, 540 up-to-date). Upstream Metro metadata processing requires assisted names to match; backup factory used context while its constructor uses appContext. Aligned only the factory parameter name with appContext, retaining Dagger assisted annotations, signature types/order, dispatch and scheduling. This compatibility prerequisite surfaced in Phase 2 rather than the planned Phase 8 native worker conversion; that conversion remains deferred.
- shell-205: failed after 41s, 585 tasks (60 executed, 525 up-to-date). BaseWidgetProvider requires HasMemberInjections for inherited fields under Metro metadata processing. Tagged 1.6.1 runtime source confirmed the marker requirement (shell-206). Added only this marker; existing javax Inject and before-super onReceive hook remain unchanged. Native widget declaration conversion remains Phase 9.
- shell-207: failed after 24s, 684 tasks (20 executed, 664 up-to-date). App graph reports MissingBinding for dagger.MembersInjector inputs in the Android adapter registry. This is the blocking selected-release boundary described in the [report/amendment](report.md). No adapter conversion was implemented.
- shell-208/209: bounded retrieval of tagged 1.6.1 interop and injection-types docs succeeded. Provider/Lazy runtime intrinsics and generated injector reuse are documented; native MembersInjector uses inject rather than Dagger injectMembers. No toolchain change was made.

Metadata modules: data-local, ui-discover-movies, ui-discover, ui-backup, ui-lists, ui-my-movies, ui-my-shows, ui-progress-movies, ui-progress, ui-search, ui-settings, ui-show, ui-trakt-sync, ui-widgets.

## Approved amendment: representative production adapter probe

User approved the amendment and required one production adapter to compile before expanding to the other 32. MainActivity's existing AppAndroidModule contribution is the probe: legacy Module/Provides/IntoMap/ClassKey, native MembersInjector input, unchanged facade/cast/body and real Dagger-annotated dependencies. The existing AppComponent's other twelve Android containers are temporarily omitted for this compile only. All other root/child bindings remain present. No alternate application graph, no probe APK installation or launch. Restore the full registry before final verification.

Probe command: same pinned Gradle/memory settings above, task `:app:compileDebugKotlin`.
- shell-216: failed after 19s; 524 tasks (2 executed, 522 up-to-date). Tagged guide example's `inject` call differs from runtime; tagged MembersInjector.kt fetched in shell-217 declares `injectMembers`. Corrected call to the actual API. Only the import needs changing from the original adapter.
- shell-218: failed after 17s; 524 tasks (2 executed, 522 up-to-date). Metro IR generation fails with “No expected binding found for key Provider<okhttp3.OkHttpClient>” while consuming legacy upstream factories. Native injector resolution is not yet proven by a successful compile.
- Added Metro/includeDagger metadata to data-remote as the supported upstream compilation integration already allowed in Phase 2; retained Dagger declarations/processors and provider bodies. Explicit OkHttpClient return types added for two providers.
- shell-219: failed after 24s; 424 tasks (3 executed, 421 up-to-date). Metadata processing requires explicit TmdbInterceptor return type and rejects RemoteDataModule's redundant scoped alias. Added type; removed alias scope while retaining Singleton on MainRemoteDataSource.
- shell-220: failed after 42s; 524 tasks (41 executed, 483 up-to-date). Data-remote metadata passes, but graph IR now reports the same upstream-factory issue for Provider<android.content.SharedPreferences>. Repository contains the qualified preference constructor consumers and has no Metro metadata yet. Added Metro/includeDagger to repository without changing declarations or processing. shell-221 failed after 1m23s, 524 tasks (71 executed, 453 up-to-date), with the same qualified preference factory issue. Inspection found qualified preference inputs on ui-base assisted worker factories. Added only Metro/includeDagger metadata there. shell-222 then PASSED in 1m5s, 524 tasks (65 executed, 459 up-to-date). This is the successful production-adapter gate before expansion. No remaining adapter had been changed at that checkpoint.
- After shell-222 success, changed the remaining twelve adapter files' MembersInjector imports (32 entries) and restored all twelve omitted root containers. Calls remain injectMembers; facade, keys, contribution annotations and hooks unchanged. shell-223 runs the full approved gate. Added a focused inherited-field test through all four production widget onReceive hooks without manual pre-injection; unknown action avoids updates/data side effects. Real launcher/service behavior remains a manual route.

## Full gate and bridge removal

shell-223 PASSED in 3m57s: 2174 actionable tasks, 478 executed and 1696 up-to-date. Selected debug/test APK assembly, project testDebugUnitTest tasks, app release R8 and debug lint all completed successfully. Selected tasks with NO-SOURCE/UP-TO-DATE do not imply fresh test-body execution. Individual unit XML case totals have not been aggregated.

After this pass, removed the now-unreferenced tracked CommonGraph.kt bridge (its latest IDE buffer was read immediately before deletion; no user delta was present). Native CommonModule is included directly by the single root. shell-225 repeats the same full gate plus installDebug/installDebugAndroidTest for this bridge-free final source state; PASSED as detailed below. No data clearing/uninstall.

Source audit through IDE search: no interface CommonGraph, DaggerAppComponent bootstrap or dagger.MembersInjector import remains under src Kotlin files. This is a targeted Phase 2 audit, not the Phase 10 total Dagger removal audit. Dagger declarations/processors remain intentionally.

## Final verification results

- shell-225 PASSED in 2m34s: 2176 actionable tasks (360 executed, 1816 up-to-date). Full approved gate repeated after bridge removal, plus both install tasks. Both APKs installed on Pixel_10a(AVD), Android 17. Unit task success includes cached/no-source results; no fresh case-count claim for those tasks.
- shell-226: runner exit 0, **OK (13 tests)** in 2.538s on emulator-5554. [Raw compact runner evidence](device-tests.log). Selection: CommonGraphPilotTest (2), Phase2RegistryTest (2), FragmentMembersInjectionTest (1), GraphViewModelFactoryTest (3), AppGraphTest (5). Original nine assertions preserved. New key-set check compares actual root/child keys with the independent approved B0 33/79 lists, finding zero missing/unintended keys. Widget test invokes four real production hooks; it is not a launcher broadcast/service test.
- shell-227: javap exit 0; [generated ownership/demand inspection and limits](evidence/generated-root-summary.md). Runtime counted-fake assertions corroborate deferred provision and graph-local identity.
- shell-228: debugRuntimeClasspath dependencyInsight for dev.zacsweers.metro PASSED in 8s (one task executed). Full 1569-line output read in bounded ranges; runtime/runtime-jvm, interop-dagger, interop-javax and interop-jakarta all resolve 1.6.1. This is targeted runtime verification, not final removal audit. Legacy Dagger/Room processing remains configured; no catalog/toolchain change in Phase 2.
- shell-229: Android CLI run/reinstall with -r returned exit 0; no data clear. shell-230 layout exit 0 shows active/focused Showly with Progress, Search, Discover and Collection UI. This is startup smoke evidence only.
- shell-231 crash-buffer query returned empty (exit 0); this does not resolve historical intermittent symptoms.
- shell-234 final patch reverse-check passed (exit 0). Source/build/test patch reconciliation is recorded with snapshot P2 in PLAN; manual M01–M07 subsequently passed by user report and Phase 2 explicitly accepted (PLAN A02). Acceptance-time patch reverse-check also passed (shell-236).

Existing StrictMode debt remains out of scope; diagnostic policies were not altered. Search-widget/query crash remains unresolved, currently not reproducible, investigation deferred. No signed-release runtime (missing historical keystore), full restore, backend-delivery, full process-death or performance claim. Phase 3 is not authorized.

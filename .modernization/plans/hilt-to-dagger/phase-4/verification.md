# Phase 4 final verification evidence

Status: automated checks passed; user manual validation and explicit Phase 4 approval received at 2026-12-13 00:15:29 IST (2026-12-12 18:45:29 UTC). Migration accepted within the documented scope.

Snapshot: 476d218b22d323ae78e181da2aadfc9c6a53d863 on experiment/pure-dagger. Initial tree clean, local upstream 0 ahead/0 behind; user reports committed/pushed. Phase 4 has no production/test/build/manifest changes, only closeout records.

## Build, unit tests, release and lint

Command:

```text
./gradlew :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug --console=plain
```

Result: BUILD SUCCESSFUL in 1m55s; 2176 actionable tasks, 775 executed/1401 up-to-date.

- Debug APK assembly succeeded.
- Android test APK assembly succeeded; its assembly task was UP-TO-DATE.
- All 31 modules' debug unit-test tasks were visited: eight tasks executed tests and 23 reported NO-SOURCE. Test-case counts and coverage percentages were not extracted from IDE-excluded generated reports.
- Executed unit-test tasks: app, repository, ui-discover, ui-progress-movies, ui-search, ui-statistics, ui-statistics-movies, ui-trakt-sync.
- Release R8 invocation succeeded but was UP-TO-DATE; the prior actual release R8 execution is recorded in [Phase 2 verification](../phase-2/verification.md).
- App lintDebug executed and passed (including dependency analysis). This is not a claim of zero warnings or that every module's standalone lint task was run.
- Signed release packaging was not rerun against the known missing keystore. No signing or shrinker rule was changed.

## Final source/configuration audit

Fresh IDE searches across Kotlin, Java, KTS, TOML, properties, XML, project shrinker files and .github found no active Hilt APIs/plugins/compiler dependencies or InstallIn/entry-point/custom-component integration. No remaining Groovy build scripts or dependency lock files were identified. Historical skill/evaluation/discovery text is retained and is not active DI.

Fresh reads of all 31 module scripts, root build/settings and catalog confirm:

- 31 included modules, no included build discovered.
- 28 Dagger runtime consumers and 28 Dagger compiler consumers.
- Dagger runtime/compiler remain 2.60.1; the old shared Hilt version was retained as the ordinary Dagger version, not deleted.
- KSP remains applied in all 31 modules; Room's unrelated processor remains in data-local.
- One handwritten application component, one ViewModel subcomponent, and one production DaggerAppComponent construction site in App.
- No Hilt-specific shrinker rule or unexplained cleanup candidate remains.
- Phase 3's full key/module reconciliation remains prior evidence: 79 ViewModel registrations, 29 Android injection targets, 17 original modules, 139 scoped case files. Production code has not changed since that audit.

Searches rely on the IDE's handwritten-source view. Generated/IDE-excluded output remains outside direct inspection; no excluded file was read through another path.

## Resolved dependency audit

Successful fresh invocation: BUILD SUCCESSFUL in 4s, 30 tasks all executed. The full tool output was inspected transiently and is not copied into the repository.

Results:

- App debug/release compile and runtime, debug unit/instrumentation compile/runtime, and debug/release/test KSP processor configurations present and resolved in the app report.
- Explicit release KSP processor reports for the other 27 Dagger-consuming modules; together with app, all 28 release processor graphs covered.
- Root and app buildEnvironment reports inspected.
- No case-insensitive Hilt matches in the inspected output; no dependency-resolution FAILED entries.
- Prior Phase 2 debug processor evidence for all 28 consumers remains valid prior evidence; this final check additionally closes the per-library release-processor audit gap.
- Unresolvable declaration buckets marked (n) are not presented as resolved classpaths.

App configurations:

- debugCompileClasspath
- debugRuntimeClasspath
- releaseCompileClasspath
- releaseRuntimeClasspath
- debugUnitTestCompileClasspath
- debugUnitTestRuntimeClasspath
- debugAndroidTestCompileClasspath
- debugAndroidTestRuntimeClasspath
- kspDebugKotlinProcessorClasspath
- kspReleaseKotlinProcessorClasspath
- kspDebugUnitTestKotlinProcessorClasspath
- kspDebugAndroidTestKotlinProcessorClasspath

Library processor configuration: kspReleaseKotlinProcessorClasspath.
Modules: common, data-local, data-remote, repository, ui-backup, ui-base, ui-comments, ui-discover, ui-discover-movies, ui-episodes, ui-gallery, ui-lists, ui-movie, ui-my-movies, ui-my-shows, ui-people, ui-premium, ui-progress, ui-progress-movies, ui-search, ui-settings, ui-show, ui-statistics, ui-statistics-movies, ui-streamings, ui-trakt-sync, ui-widgets.

Exact invocation:

```text
./gradlew :app:dependencies :common:dependencies --configuration kspReleaseKotlinProcessorClasspath :data-local:dependencies --configuration kspReleaseKotlinProcessorClasspath :data-remote:dependencies --configuration kspReleaseKotlinProcessorClasspath :repository:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-backup:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-base:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-comments:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-discover:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-discover-movies:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-episodes:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-gallery:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-lists:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-movie:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-my-movies:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-my-shows:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-people:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-premium:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-progress:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-progress-movies:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-search:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-settings:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-show:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-statistics:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-statistics-movies:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-streamings:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-trakt-sync:dependencies --configuration kspReleaseKotlinProcessorClasspath :ui-widgets:dependencies --configuration kspReleaseKotlinProcessorClasspath buildEnvironment :app:buildEnvironment --console=plain
```

## Fresh focused device verification

Both APKs installed using android install --device=emulator-5554 --install-options=-r, without uninstall/data clearing. Device is the connected sdk_gphone64_arm64 emulator; API 37 was verified in Phase 3.

```text
adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner
```

Result: OK (8 tests), 0.169s runner time. Fresh output is in [device-tests.log](device-tests.log).

Coverage includes owner/key reuse and separation, arguments/saved-state restoration, explicit missing-binding failure, application singleton sharing, actual per-ViewModel case isolation, assisted worker construction, unknown-worker fallback and configuration access before Application.onCreate. Worker doWork and backend operations are not run by these tests. Widget singleton injection coverage does not establish widget rendering/refresh UX.

## Remaining acceptance and limits

User manual results and Phase 4 approval are recorded in [manual-validation.md](manual-validation.md) at 2026-12-13 00:15:29 IST (2026-12-12 18:45:29 UTC); user reports the app working without hiccups. Phase 2 and Phase 3 accepted manual results are prior evidence, not rerun results. Widgets remain user-deferred until after migration closure; signed release runtime, older queued-work execution, backend delivery/retry, full backup restore, process-death restoration and benchmarks are not newly established.

No raw build/dependency/UI dump is retained; commands, scope, exact task/test results, known failures and the small device-test output are preserved. Skill immutability and whitespace/link checks are recorded in report.md at handoff.

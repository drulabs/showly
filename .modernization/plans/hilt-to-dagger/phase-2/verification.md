# Phase 2 verification evidence

Status: automated work complete within the scope below; user reports manual validation passed except widgets, explicitly deferred until after the entire migration; Phase 2 is done/accepted by explicit user approval at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC), with the widget deferral retained. No next phase has started. Source implementation was preserved during this completion pass; only migration records were updated.

## Automated results

| Check | Actual result and evidence |
| --- | --- |
| Baseline debug assembly + project debug unit tests | Passed; 941 tasks, 801 executed/140 up-to-date; [baseline evidence](../phase-1/report.md#baseline-evidence-retained-after-log-cleanup) |
| Post-cutover same debug assembly/unit-test command | Passed on first compile attempt; 858 tasks all executed; recorded result below |
| Release Kotlin compile + Android test APK assembly | Passed; 1233 tasks all executed; recorded result below |
| Final debug APK + release R8 | Passed; 1374 tasks, 6 executed/1368 up-to-date; recorded result below |
| Focused instrumentation | Fresh execution: OK (7 tests), emulator-5554, API 37, arm64; [device-tests.log](device-tests.log) |
| Dependency audit | Successful independent invocation; 30 tasks all executed; audit scope and command below |
| Source/configuration audit | Prior Phase 2 searches across all 31 modules returned no active Hilt/InstallIn/entry-point-accessor matches; Kotlin/KTS/TOML/properties checks had no matches; source was not changed during this completion pass |
| Whitespace and skill preservation | git diff --check passed; git diff --name-only -- .modernization/skills/hilt-to-dagger-migration returned no paths |
| Application launch | In-place installation and launch succeeded; foreground Showly window shows Welcome above populated Discover; startup observation recorded here |

Task counts are not test counts. Seven is the observed device-test count; local unit-test case totals/coverage were not extracted. The four worker classes are constructed but no worker doWork method is executed or request enqueued by these tests. No user validation is inferred from any automated result.

## Focused device tests

- GraphViewModelFactoryTest.storeAndKeyControlReuseAndChildCreation
- GraphViewModelFactoryTest.originalArgumentsAndSavedStateSurviveOwnerRecreation
- GraphViewModelFactoryTest.missingBindingFailsExplicitly
- AppGraphTest.androidMembersShareApplicationScopedInstances
- AppGraphTest.viewModelChildrenShareCasesLocallyAndIsolateDifferentChildren
- AppGraphTest.persistedWorkerClassesUseFreshAssistedConstruction
- AppGraphTest.unknownWorkerDelegatesToDefaultConstruction

Exact execution:

```text
adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner
```

Both app and test APKs were installed with android install --install-options=-r. They were not uninstalled after testing, and no storage-clearing command was used. Android CLI version: 1.1.16919734 (unchanged).

## Resolved dependency scope

The successful command is recorded below. The original full 1.19 MB report was inspected and contained no case-insensitive Hilt matches and no dependency-resolution FAILED entries. Its bulky raw output was removed at the user's request; this section retains the observed result, configuration/module scope and exact reproducible command. The app report includes production, local-test, instrumented-test, annotation-processor, KSP and plugin configurations; unresolvable declaration buckets marked (n) are not treated as resolved classpaths.

Named app classpaths verified in that report:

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

All 28 former Hilt-consuming modules have debug KSP processor evidence: app in the full app report, the other 27 via explicit kspDebugKotlinProcessorClasspath reports. Modules:

app, common, data-local, data-remote, repository, ui-backup, ui-base, ui-comments, ui-discover, ui-discover-movies, ui-episodes, ui-gallery, ui-lists, ui-movie, ui-my-movies, ui-my-shows, ui-people, ui-premium, ui-progress, ui-progress-movies, ui-search, ui-settings, ui-show, ui-statistics, ui-statistics-movies, ui-streamings, ui-trakt-sync, ui-widgets.

Root and app buildEnvironment reports contain no Hilt plugin artifacts. Dagger 2.60.1 runtime/compiler and the unrelated Room processor remain. These are reported dependency graphs, not behavioral test coverage. No distinct product flavors were discovered. Release processor evidence outside app is compilation plus unchanged shared dependency declarations; separate resolved release-processor queries for every library were not performed.

```text
./gradlew :app:dependencies :common:dependencies --configuration kspDebugKotlinProcessorClasspath :data-local:dependencies --configuration kspDebugKotlinProcessorClasspath :data-remote:dependencies --configuration kspDebugKotlinProcessorClasspath :repository:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-backup:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-base:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-comments:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-discover:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-discover-movies:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-episodes:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-gallery:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-lists:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-movie:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-my-movies:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-my-shows:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-people:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-premium:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-progress:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-progress-movies:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-search:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-settings:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-show:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-statistics:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-statistics-movies:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-streamings:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-trakt-sync:dependencies --configuration kspDebugKotlinProcessorClasspath :ui-widgets:dependencies --configuration kspDebugKotlinProcessorClasspath buildEnvironment :app:buildEnvironment --console=plain
```

The earlier combined release-packaging/dependency command failed because the release keystore is absent, and it ran only app's dependency report before stopping. Its raw log was removed after preserving the failure reason and partial-audit scope here; it is not used as the successful whole-audit invocation.

## Known limits and failed attempts

- Signed release packaging fails because app/keystore is absent, as already documented by prerequisite validation. No signing configuration or key was changed. Release Kotlin/Java compilation and R8 succeeded independently.
- Initial android layout could not obtain idle state due to FrameLayout events. The supported --no-idle retry succeeded and showed the active Showly window, Welcome overlay and Discover content. This establishes only a startup observation, not complete UI readiness or user acceptance.
- The installed state includes Phase 1 and Phase 2 together. The user has now reported the Phase 2 manual checklist complete except widgets; M01–M08 and M10 are recorded as passed. Independent Phase 1 acceptance remains unresolved. No data clearing was performed.
- IDE AI-exclude policies prevent direct inspection of generated build/test output directories. Observed task results and direct device runner output provide the evidence above; no excluded files were read through an alternative path. Verbose task logs were subsequently removed at the user's request; the measured results and limits are retained here.
- Physical-device, fresh-profile, signed release runtime, persisted queued-work execution, backend sync/retry/delivery, full backup import/restore, process-death restoration and benchmarks remain unverified.
- Tests use reflection to inspect an existing private MainViewModel dependency for scope identity; no production dependency field was exposed just for that assertion.

## Acceptance boundary

User-reported results are recorded in manual-validation.md: M01–M08 and M10 passed; M09 (widgets) is untested and explicitly deferred until after the entire migration. Carry M09 into closeout. Explicit Phase 2 approval was received at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC); Phase 2 is done with the widget deferral retained. The user explicitly instructed not to start Phase 3; wait for separate authorization. Phase 1's missing manual acceptance remains visible in ../plan.md. No overall migration completion or validated reference commit is claimed, and no commit/push was performed.

## Build commands and log retention

| Command | Recorded result |
| --- | --- |
| `./gradlew :app:assembleDebug testDebugUnitTest --console=plain` | Post-cutover: BUILD SUCCESSFUL in 2m17s; 858 tasks all executed |
| `./gradlew :app:compileReleaseKotlin :app:assembleDebugAndroidTest --console=plain` | BUILD SUCCESSFUL in 3m; 1233 tasks all executed |
| `./gradlew :app:assembleDebug :app:minifyReleaseWithR8 --console=plain` | BUILD SUCCESSFUL in 1m1s; 1374 tasks, 6 executed/1368 up-to-date |
| `./gradlew :app:assembleDebug :app:assembleRelease :app:dependencies :ui-base:dependencies :ui-backup:dependencies :data-local:dependencies buildEnvironment :app:buildEnvironment --console=plain` | Failed at validateSigningRelease: app/keystore missing; only app dependency report completed before stopping |

Removed at the user's request: full Gradle build/dependency logs, the failed idle-layout log, launch transcript and temporary UI JSON. They contained mostly dependency trees, repeated warnings or already summarized transient output. The original raw output is no longer retained in this record set; these summaries must not be presented as archived full traces. Retained: exact commands, measured task/test results, dependency scope, failure causes, acceptance history, source inventory, widget follow-up and the six-line device-test output. No checks were rerun for this documentation-only reorganization.

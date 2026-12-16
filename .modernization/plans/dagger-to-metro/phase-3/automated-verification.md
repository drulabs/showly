# Phase 3 automated verification — passed; Phase 3 accepted

Authorization: user's “execute phase 3 now.”; Phase 2 accepted at commit 9adfc82f2505e0248d1faae91f16f352b608e499. Pre-existing seven-path Phase 2 patch-cleanup documentation delta is preserved separately. Phase 3 subsequently explicitly accepted after user-reported completion of all manual validation (PLAN A03). Phase 4 remains unauthorized.

## Changes and initial integration

Native conversion covers 79 source files: 65 constructor injection annotations, 13 module/container declarations, two aliases, 72 provider functions and 110 original singleton annotations (providers plus types). Original unscoped classes remain unscoped; provider/constructor bodies and all application startup/scheduling/storage behavior remain unchanged. Qualifier use-site edits are explicit only on primary constructor parameters; erroneous param use-site markers on provider function parameters were caught by IDE diagnostics and corrected before compilation.

Dagger compiler/runtime declarations removed from common, data-local, data-remote and repository. Only data-local retains KSP for Room; shared javax qualifier/scope definitions remain unchanged in common and have a direct javax.inject:javax.inject:1 dependency. Core Metro interop narrows to includeJavax for these shared qualifier contracts; app/feature Dagger interop remains.

Initial clean integration command (shell-243):
`./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :common:clean :data-local:clean :data-remote:clean :repository:clean :app:assembleDebug --console=plain`

Result: failed at app graph compile after 2m2s; 603 tasks, all executed. Core native modules compiled and Room regenerated. MissingBinding reported for legacy javax Named miscPreferences/tipsPreferences consumers: native Metro Named denotes a distinct qualifier key under selected 1.6.1 interop. Preserve the existing shared javax Named preference contract through the mixed transition rather than duplicate bindings, change feature scope or add adapters. Eleven app/repository files retain javax Named; internal data-remote qualifiers are native Metro Named because their declarations/consumers convert together. All provider bodies and keys' string values remain intact. Named annotations remain at explicit constructor parameter use sites where applicable. This is supported javax annotation recognition, already required for ApplicationContext/ViewModelScoped and tracked in T04; native core constructor/scope/provider/container conversion proceeds. Final qualifier-family switch remains coordinated with last legacy consumers.

shell-244 debug retry failed after 15s (468 tasks: 3 executed/465 up-to-date): retaining javax Named requires an explicit repository compile dependency once Dagger is removed. Added the existing javax.inject:javax.inject:1 catalog dependency directly to repository, as already used by common; no Dagger runtime restored. Annotation interop mapping does not itself supply the annotation artifact.

shell-245 failed after 55s (678 tasks: 146 executed/532 up-to-date): StorageModule metadata lost ApplicationContext's javax Qualifier recognition because javax annotation classes were not on its compile classpath after Dagger removal. common's public legacy annotation definitions require that artifact in their public API. Changed common's existing javax.inject dependency from implementation to api; no qualifier definition, bound Context or provider behavior changed. Direct repository dependency remains explicit for its own shared Named imports.

shell-246 failed after 26s (679 tasks: 7 executed/672 up-to-date) with the same Context key mismatch after changing common's dependency exposure. This did not validate the dependency-only hypothesis. A read-only javap request then timed out at the Studio tool boundary after 300s; no inspection evidence was obtained and no mutation/build session remained. Reconnected successfully and started shell-247, repeating the four-core clean/debug integration gate with javax metadata now available from the outset to distinguish stale generated binding metadata from a persistent qualifier issue.

shell-247 PASSED after the dependency exposure fix plus clean core metadata regeneration: 44s, 690 tasks (131 executed/559 up-to-date). No source binding/annotation-definition change or extra Context binding was needed. This validates the final dependency configuration with regenerated native metadata and Room processing rather than cached Dagger factories.

## Final automated gate

shell-248 PASSED, exit 0, 3m25s; 2165 tasks: 1479 executed, 686 up-to-date. Both debug app and instrumentation APKs installed on Pixel_10a / emulator-5554, Android 17. Command:

`./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug :app:installDebug :app:installDebugAndroidTest --console=plain`

Command-local memory/worker limits address known build-daemon pressure; project/toolchain settings unchanged. Unit tasks completed successfully; unit XML case totals were not aggregated. Up-to-date tasks do not establish fresh test execution; NO-SOURCE tasks establish none. R8 success establishes release compilation/minification, not signed packaging/runtime.

shell-249 actual device runner PASSED: `OK (15 tests)`, 2.237s, exit 0. [Compact raw runner evidence](device-tests.log). Command:

`adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.Phase3CoreGraphTest,com.michaldrabik.showly2.di.CommonGraphPilotTest,com.michaldrabik.showly2.di.Phase2RegistryTest,com.michaldrabik.showly2.di.FragmentMembersInjectionTest,com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner`

Original thirteen tests are unchanged. Two new production-root tests verify shared local DAO/transactions/Mappers ownership, distinct instances of an originally unscoped IdsMapper, named misc/sync preference identity through a still-legacy TraktSyncWorker, and shared native network preferences. Workers are constructed only; no enqueue/doWork/backend delivery claim. Existing counting-dispatcher/registry and lifecycle checks still execute against the native core; startup deferral/child isolation are not inferred from APK assembly alone.

## Scoped removal and parity audit

Independently compared all 79 original/final source files. After ignoring import changes, annotation-family/use-site changes and whitespace, only two alias method-to-extension-property signatures differ. Provider/constructor bodies, visibility and unscoped classes are unchanged. Source search across the four core modules and app provider directory finds no Dagger imports/declarations; only common's two legacy meta-annotation imports, repository's ten javax Named imports and the app preference provider's javax Named remain. App/features outside this scope remain intentionally mixed.

Resolved four modules' actual configurations, one invocation per configuration with four distinct project tasks:

`./gradlew --no-daemon --max-workers=2 :common:dependencyInsight --configuration <configuration> --dependency dagger :data-local:dependencyInsight --configuration <configuration> --dependency dagger :data-remote:dependencyInsight --configuration <configuration> --dependency dagger :repository:dependencyInsight --configuration <configuration> --dependency dagger --console=plain`

| Session | Configuration | Result |
| --- | --- | --- |
| shell-250 | debugRuntimeClasspath | All four: no matching dependency; exit 0, 7s, 4 tasks executed |
| shell-251 | releaseRuntimeClasspath | All four: no matching dependency; exit 0, 6s, 4 tasks executed |
| shell-255 | debugCompileClasspath | All four: no matching dependency; exit 0, 6s, 4 tasks executed |
| shell-256 | releaseCompileClasspath | All four: no matching dependency; exit 0, 6s, 4 tasks executed |

shell-257/258 each ran `./gradlew --no-daemon --max-workers=2 :data-local:dependencies --configuration <configuration> --console=plain`, for kspDebugKotlinProcessorClasspath and kspReleaseKotlinProcessorClasspath respectively. Both passed, 6s/one executed task each; complete reports read: room-compiler 2.8.5 retained; no Dagger compiler/runtime coordinate. common/data-remote/repository no longer apply KSP. Four-core clean rebuild and subsequent release gate establish regenerated native metadata with Room processing, rather than dependence on old Dagger factories.

IDE discovery of generated classes.jar under data-local/build was blocked by AI exclude policy; no generated-artifact listing claim follows. The earlier javap timeout likewise supplies no inspection evidence. Source/resolved reports, clean compile and actual runtime tests are the evidence here. Final project-wide test/plugin/processor/interop removal remains Phase 10; this phase does not claim every project's configuration is Dagger-free.

## Runnable exit and exact snapshot

shell-252 `android run --device=emulator-5554 --apks=/Users/dru/gitbase/showly/app/build/outputs/apk/debug/app-debug.apk --install-options=-r --activity=com.michaldrabik.showly2.ui.main.MainActivity` exited 0. Existing app data preserved; CLI performed a forced delta reinstall/restart of the unchanged verified APK. No CLI update performed.

shell-253 `android layout --device=emulator-5554 --no-idle` exited 0: active Showly window, Progress empty-state view, Search and normal navigation observed. shell-254 `adb -s emulator-5554 logcat -d -b crash -t 100` exited 0 with empty crash output. shell-263 tapped the observed Discover navigation target (540,2239); shell-264 layout exited 0 and showed Discover selected, Trending/network/genre controls and Tulsa King/Sheriff Country results. shell-265 repeated the crash-buffer check with empty output. This is bounded launch/Discover smoke, not all manual routes or evidence that an intermittent crash is fixed.

The then-retained application patch covered 84 tracked files and one new test relative to accepted Phase 2 commit; shell-261 `git apply --reverse --check .modernization/plans/dagger-to-metro/phase-3/evidence/implementation.patch` passed, exit 0. Phase documentation and the seven pre-existing Phase 2 cleanup paths are separate. Final git diff --check passed (shell-267, exit 0), after shell-266 identified documentation-only trailing spaces/extra EOF blank lines that were corrected. No application source changed after the passing gates. No staging/commit/push, skill modification or Phase 4 work.

[Manual P3-M01–M07](manual-validation.md) are complete, user-reported; Phase 3 explicitly accepted (PLAN A03). The review patch was removed after explicit Phase 3 acceptance under the user's retention preference. Acceptance-time reverse-check passed (shell-270). At acceptance the delta was uncommitted over 9adfc82f2505e0248d1faae91f16f352b608e499. It is now preserved by user commit 056ee28707b797ea83a862fa3f03465bcbf484c4, verified clean and matching origin before Phase 4. The agent did not commit/push. Search-widget/query crash remains unresolved, currently not reproducible, investigation deferred; StrictMode debt remains untouched. No signed-release runtime, full restore, backend delivery, complete process-death or performance claim.

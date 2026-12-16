# Overall Dagger-to-Metro migration: Showly 2.0

**Status:** Complete within the accepted migration scope and recorded limitations. All ten phases accepted.
**Acceptance authority:** [PLAN approval ledger, A01–A10 and snapshots P1–P10](PLAN.md).
**Final acceptance:** User: “all manual tests passed, mark it as complete and generate the final report”; recorded 2026-12-15 IST, exact message timestamp unavailable. All nine P10-M01–M09 routes passed, user-reported; IDE context reports two successful app build/runs. Manual device/build identifiers were not separately supplied.

## Accepted implementation identity

Original pure-Dagger baseline B0: `fb4c5f8260b60d2eb13333be8dc656215159f500`, branch `experiment/metro`. Skill identity is the migration bundle at B0; it was not modified during execution. Selected native release: Metro **1.6.1**.

Final accepted snapshot P10 consists of accepted Phase 9 user commit `aa18a7e1c912668db09ef0d3a591665e326a2646` plus **47 tracked application/build/test modifications and one obsolete scope deletion**, all unstaged at acceptance. The ten-phase implementation is not yet represented by a new final commit. Exact current paths are listed below; their working-tree contents remain available over that committed base. The 48-path review patch passed reverse-check at handoff (shell-576) and acceptance (shell-580, exit 0), then was removed under the user's retention preference. No application changes were made while recording acceptance. Phase/status records and Phase 9 committed-reference corrections are separate documentation.

User-owned follow-up: commit/push the accepted snapshot and record the final Metro reference for later benchmarking. This report does not claim that commit exists or authorize agent staging/commit/push.

## Resulting architecture and preservation

Project-owned Dagger DI, Dagger processing/declarations and Metro Dagger/Javax compatibility are removed. The app uses one native Metro application graph and its existing per-ViewModel child extension. XML/navigation/module boundaries and installed data are preserved.

| Responsibility | Original integration | Accepted native result / evidence |
| --- | --- | --- |
| Application owner | Dagger AppComponent/bootstrap and shared singletons | Native graph/factory, AppScope, existing lazy bootstrap and direct App injection; graph-local identity and early worker access checked |
| ViewModel owner | Child component and 139 child-scoped case classes | ViewModelScope on existing graph extension; parent sharing/child isolation checked without adding a competing owner |
| Registries and demand | Class/Provider maps for 79 ViewModels and 33 Android targets | One KClass/function-creator representation; lookup/factory boundaries move together; deferred selected creation, repeated unscoped creation and explicit missing binding retained |
| Android lifecycle | Before-first-use Activity/Fragment/service/receiver member injection, inherited widget field | Same hooks/order and 44 declared member fields / 47 concrete responsibilities; direct App remains separate from 33 registry entries. Actual attachments, six framework service binds and inherited receive hooks tested |
| Saved state | AndroidX store/key/extras/arguments/SavedStateHandle | Existing GraphViewModelFactory retains AndroidX ownership; store/key reuse and saved-state recreation tests pass |
| WorkManager/backup | Four handwritten assisted factories and persisted worker routes | Native assisted construction and deferred factory inputs; class strings/parameter identity/freshness/fallback/pre-onCreate configuration preserved. Construction is not scheduling or delivery proof |
| Qualifiers/providers | Legacy meta-annotations, named preferences, scoped/unscoped providers | Native ApplicationContext/Named and sole native scope tokens; original keys/provider bodies and preference ownership preserved; no eager preload, extra cache or readiness barrier |
| Build/test composition | Dagger compiler/runtime and staged interop | Native metadata/plugins across required modules; isolated test compositions and assertions preserved; unrelated global KSP/Room retained |

Pinned Kotlin **2.4.21**, Gradle **9.6.0**, AGP **9.5.3**, KSP **2.3.6**, SDK configuration and Java/Kotlin targets remain unchanged. The pinned combination was exercised by real builds rather than a toolchain upgrade or disabled compatibility check. Signing and diagnostic policies, database/storage schemas and app IDs remain unchanged. No performance improvement is inferred.

## Phases, approvals and evidence

Commit prefixes below resolve the full accepted identities recorded in PLAN. Snapshot P10 remains the scoped working-tree delta described above. Dates are ledger dates; exact user message times are unavailable except where PLAN records a checkpoint. Device counts are each phase's selected actual runner results, not additive coverage totals.

| Phase | Accepted increment | Snapshot / acceptance | Final device tests | Records |
| --- | --- | --- | --- | --- |
| 1 | Production dispatcher pilot | 4360ec4cad8b; A01 / 2026-12-13 | 11 | [Report](phase-1/report.md), [verification](phase-1/automated-verification.md), [manual](phase-1/manual-validation.md) |
| 2 | Native root/child graph and 33 native MembersInjector adapters; approved amendment | 9adfc82f2505; A02 / 2026-12-13 | 13 | [Report](phase-2/report.md), [verification](phase-2/automated-verification.md), [manual](phase-2/manual-validation.md) |
| 3 | Native core, local/remote data, repositories and app providers | 056ee28707b7; A03 / 2026-12-13 | 15 | [Report](phase-3/report.md), [verification](phase-3/automated-verification.md), [manual](phase-3/manual-validation.md) |
| 4 | Shared UI infrastructure and representative Discover integration | 0192f6e003f6; A04 / 2026-12-14 | 17 | [Report](phase-4/report.md), [verification](phase-4/automated-verification.md), [manual](phase-4/manual-validation.md) |
| 5 | Detail and supporting feature flows | c2293f511b26; A05 / 2026-12-14 | 20 | [Report](phase-5/report.md), [verification](phase-5/automated-verification.md), [manual](phase-5/manual-validation.md) |
| 6 | Movie discovery, Search, collections and lists | e5c73c9cb2d9; A06 / 2026-12-15 | 23 | [Report](phase-6/report.md), [verification](phase-6/automated-verification.md), [manual](phase-6/manual-validation.md) |
| 7 | Progress, calendar and statistics producers | 491a569bc8d7; A07 / 2026-12-15 | 26 | [Report](phase-7/report.md), [verification](phase-7/automated-verification.md), [manual](phase-7/manual-validation.md) |
| 8 | Workers, backup, settings, Trakt, premium and app consumers | 9250c360f4ba; A08 / 2026-12-15 | 29 | [Report](phase-8/report.md), [verification](phase-8/automated-verification.md), [manual](phase-8/manual-validation.md) |
| 9 | Native widget/provider/service member injection | aa18a7e1c912; A09 / 2026-12-15 | 32 | [Report](phase-9/report.md), [verification](phase-9/automated-verification.md), [manual](phase-9/manual-validation.md) |
| 10 | Final native registries/qualifiers/scopes, interop removal and whole-app parity audit | P10 working-tree delta over aa18a7e1c912; A10 / 2026-12-15 | 32 | [Report](phase-10/report.md), [verification](phase-10/automated-verification.md), [manual](phase-10/manual-validation.md) |

Revision 2 replaced the oversized UI cutover with shared infrastructure plus dependency-connected feature increments. Shared Class/Provider contracts remained stable through Phase 9 and switched together only after their consumers were native. All 31 settings modules were included in final verification: feature-owning modules had phased conversions; verification-only modules kept their existing role; obsolete declarations were retired without module consolidation. [Assignments](discovery/module-phase-assignments.md) distinguish primary ownership from cross-phase/supporting edits; module count is not a phase count.

Independent B0/native reconstruction covers all **452 original source IDs**, **79 ViewModel registrations**, **139 child-scoped cases**, **33 Android registrations**, **54 containers**, **356 constructor files**, direct App injection and four worker routes. Exact registration sets have no missing/unintended keys. Original member bodies/hooks and constructor/provider relationships were reconciled, with legitimate graph/alias/API transformations classified. Obsolete ViewModelScoped S028 maps to the existing native ViewModelScope; new native tokens, facade and test support are explicit non-1:1 mappings. [Full stable-ID reconciliation](phase-10/evidence/target-reconciliation.md). This combines textual and runtime evidence; it is not a general Kotlin-parser or complete process-death proof.

## Transitional decisions and cleanup

[Temporary register](temporary-solution-register.md) has no active migration bridge:
- T01 dispatcher bridge: removed in accepted Phase 2 after native root composition.
- T02 Dagger interop/legacy processing: narrowed as consumers converted; final app interop/declarations removed in accepted Phase 10.
- T03 Class-key interop/Javax Provider registry contracts: root/child/App/factory/test endpoints converted coherently in Phase 10.
- T04 legacy qualifier/scope/preference keys: native provider/consumer conversion completed in Phase 10; obsolete scope and mixed legacy support removed.

A second application graph, duplicate registry representation, broad atomic feature conversion and initialization preloads were rejected or avoided. The approved Phase 2 amendment proved one representative production adapter before expanding the native MembersInjector pattern across all 33 targets. Native Named and Javax Named were distinct keys, so the shared-key conversion was deliberately deferred until all legacy consumers were gone. [Decisions](discovery/migration-decisions.md), [phase granularity](discovery/phase-4-granularity.md), [initialization contracts](discovery/initialization-contracts.md).

Source/configuration audits cover project DI imports/annotations/bootstrap, build scripts/catalog, processors, ProGuard and interop options. Historical documentation/skill matches remain as evidence. No included/custom buildscript or kapt integration was discovered. Final resolved audits cover eight app production/test compile/runtime configurations, 124 KSP processor configurations across 31 modules, four compiler-plugin classpaths and root/app build environments. Room compiler 2.8.5 and required transitives remain.

Required **build tooling** still contains Dagger/Javax Inject: AGP 9.5.3 → bundletool 1.18.3 → Dagger 2.28.3 → javax.inject:1; sdk-common 32.5.3/builder 9.5.3 also use javax.inject:1. These are classified tooling dependencies, absent from the audited app/test/DI-processor graphs. No required transitive was excluded and no SDK/toolchain was replaced to claim zero artifacts. [Exact audit configurations/owners](phase-10/automated-verification.md).

## Verification and historical corrections

Final automated checkpoint: debug/test assembly, project debug unit tasks, release R8, debug lint and both APK installs **passed**: 3m18s, 2107 tasks (1425 executed/682 up-to-date). Eight module unit tasks executed; 23 were NO-SOURCE. Non-Room KSP tasks were SKIPPED. Cache/NO-SOURCE outcomes are not fresh test-body evidence; no aggregate unit XML count is asserted.

Final installed Debug OSS runner on Pixel_10a Android 17 / emulator-5554: **32 tests passed in 9.314s**. [Raw runner](phase-10/device-tests.log). Checks include original keys, parent/child/fake identity, demand/freshness, saved-state/store/key/extras/recreation, worker identity/fallback/early configuration and framework lifecycle readiness. Installed Movies Progress → Home Alone details → Back smoke passed, existing data retained; crash buffer empty. All nine final manual routes subsequently passed, user-reported. [Commands, outcomes and scope](phase-10/automated-verification.md), [manual results](phase-10/manual-validation.md).

Preserved failure/recovery evidence includes the Phase 2 native member-injector amendment, Phase 3 key/metadata diagnostics, the Phase 8 new-test Context expectation corrected against selected WorkManager source, and Phase 10's missed test Provider.get() call corrected to function invocation without changing its expected failure assertion. No production workaround, assertion relaxation, screenshot regeneration or warning suppression was used to hide these findings. Earlier accepted states and failed evidence were not rewritten as if final checks had already passed.

## Unresolved observations and verification limitations

| Finding / limit | Current disposition and future boundary |
| --- | --- |
| Intermittent Search-widget/query crash | **Unresolved, currently not reproducible; investigation deferred.** No verified cause/fix. Prior acceptance and subsequent successful queries/tests do not resolve it. User/future separately authorized investigation owns recurrence capture and baseline comparison; see [M10](discovery/verification-strategy.md). |
| [Missing posters](follow-ups/missing-posters/report.md) | Unresolved; baseline attribution unknown; investigation deferred outside migration scope. No causal attribution or fix. User owns separate authorization and affected-title/reproduction evidence. |
| [Watchlist inclusion in widgets](follow-ups/watchlist-widget-inclusion/report.md) | Watchlisted movies appear in Movies Progress; unreleased watchlisted movies in Movies Calendar; watchlisted shows absent from Shows Progress. Unresolved, baseline unknown, investigation deferred/non-blocking. Intended behavior versus existing issue versus regression is undetermined; no investigation or speculation performed. |
| StrictMode | Pre-existing debt/out of scope; policies preserved, no suppression or speculative startup/IO correction. |
| Signed release | Missing keystore prevented signed-release runtime validation. Release R8/compilation is not signed runtime proof. |
| Backup/work | Screen/cancellation, construction/parameter/fallback/ownership and framework binds establish their observed scope; no destructive full restore, persisted queued-work execution or backend-delivery claim. |
| Lifecycle/performance | Tested owner recreation and background entry are not complete process-death coverage. No benchmark/performance conclusion; future Experiment 5 requires comparable committed references and a separately authorized harness. |
| Manual environment | User reports all final routes passed; exact manual device/build identifiers not separately supplied. Automated device/variant is recorded independently. |

No unanswered required migration gate remains: all ten phase implementations, automated gates and manual acceptance checkpoints are complete within these recorded limits. Deferred observations remain unresolved, and unavailable checks remain unavailable after acceptance.

## Final accepted application paths

These 48 paths identify the uncommitted P10 delta over the Phase 9 base. All are unstaged; ViewModelScoped.kt is deleted, the other 47 are modified. Migration documentation/evidence changes are outside this application snapshot.

- app/build.gradle.kts
- app/src/androidTest/java/com/michaldrabik/showly2/di/AppGraphTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/GraphViewModelFactoryTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase2RegistryTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase4MixedGraphTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase5DetailsGraphTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase6BrowsingGraphTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase7ProgressGraphTest.kt
- app/src/androidTest/java/com/michaldrabik/showly2/di/Phase8ConsumersGraphTest.kt
- app/src/main/java/com/michaldrabik/showly2/App.kt
- app/src/main/java/com/michaldrabik/showly2/di/AppComponent.kt
- app/src/main/java/com/michaldrabik/showly2/di/AppWorkerFactory.kt
- app/src/main/java/com/michaldrabik/showly2/di/ViewModelComponent.kt
- app/src/main/java/com/michaldrabik/showly2/di/module/PreferencesModule.kt
- app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt
- app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt
- app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt
- common/build.gradle.kts
- common/src/main/java/com/michaldrabik/common/di/ApplicationContext.kt
- common/src/main/java/com/michaldrabik/common/di/ViewModelScoped.kt
- data-local/build.gradle.kts
- data-remote/build.gradle.kts
- gradle/libs.versions.toml
- repository/build.gradle.kts
- repository/src/main/java/com/michaldrabik/repository/OnHoldItemsRepository.kt
- repository/src/main/java/com/michaldrabik/repository/PinnedItemsRepository.kt
- repository/src/main/java/com/michaldrabik/repository/TranslationsRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsFiltersRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsSortRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsSpoilersRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsSyncRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsViewModeRepository.kt
- repository/src/main/java/com/michaldrabik/repository/settings/SettingsWidgetsRepository.kt
- ui-backup/build.gradle.kts
- ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt
- ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt
- ui-base/build.gradle.kts
- ui-base/src/main/java/com/michaldrabik/ui_base/di/AndroidGraphOwner.kt
- ui-base/src/main/java/com/michaldrabik/ui_base/di/GraphViewModelFactory.kt
- ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt
- ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt
- ui-discover-movies/build.gradle.kts
- ui-discover/build.gradle.kts
- ui-lists/build.gradle.kts
- ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt
- ui-trakt-sync/build.gradle.kts
- ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt

## Completion boundary

The migration is complete within accepted scope; T01–T04 are removed, the skill/toolchain and existing data/diagnostic policies are preserved, and the overall report is distinct from the accepted Phase 10 report. Review patches for accepted Phases 2–10 were removed under the standing preference; the historical Phase 1 patch remains outside that requested cleanup.

No follow-up investigation, Compose migration, module consolidation, benchmarking, skill modification, staging/commit/push or publication is started or authorized by this completion. Those require separate user direction.

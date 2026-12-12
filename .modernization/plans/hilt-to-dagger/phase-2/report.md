# Atomic integration phase report

Status: implementation and automated verification complete. User-reported manual validation passed for M01–M08 and M10; widget check M09 is explicitly deferred until after the entire migration. Phase 2 is done/accepted by explicit user approval at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC), with the widget deferral retained. Phase 3 must not start. Independent Phase 1 acceptance remains unresolved.

## Outcome and ownership

The application now owns one lazy synchronized AppComponent. Seventeen original singleton-installed modules are explicitly assembled (using public facades for two internal binding modules). The graph exposes a ViewModel child factory, a lazy Android members-injector map and an assisted worker factory. Each GraphViewModelFactory.create call derives a SavedStateHandle from the original CreationExtras and creates a fresh child with the project-owned ViewModelScoped annotation. AndroidX stores/keys continue to control reuse.

Seventy-nine ViewModel bindings live in 22 feature-local modules, including internal ViewModels. Twenty-nine Android targets have feature-local typed members-injection adapters: MainActivity, 18 Fragment/sheet field consumers, 6 services and 4 receivers inheriting BaseWidgetProvider settings. MainActivity injection occurs before super.onCreate; field-bearing Fragments inject before super.onAttach; services inject before super.onCreate; widget injection precedes super.onReceive dispatch. Shared Fragment/sheet bases expose the new default factory. All original parent-owner lambdas remain unchanged.

Four workers retain their original classes, assisted runtime parameters, doWork implementations, schedules/input keys/unique-work policies. Nested AssistedFactory types and AppWorkerFactory replace Hilt integration. Unknown worker names return null; factory dependencies are Provider-wrapped to avoid eager initialization and WorkManager configuration recursion. The manifest already removed only the WorkManager initializer and remains unchanged.

## Scope, modules and compatibility

The agent initially interpreted the request as full-migration execution and advanced beyond the foundation before the user's expected manual gate. The user has now made manual validation and explicit approval mandatory at every phase boundary, and authorized finishing pending Phase 2 work only. Primary module coverage is the [discovery matrix](../phase-1/discovery.md) (31 assignments); common's assembly/build changes are integration work after its additive foundation phase. No compatibility bridges or competing Hilt/Dagger singleton roots were introduced. The current installation contains both phases; it does not independently establish Phase 1 acceptance.

Dagger runtime/compiler remain 2.60.1. Twenty-eight runtime/compiler declarations were replaced; 27 applied Hilt plugins plus root apply-false were removed. Three AndroidX Hilt Work runtime/compiler pairs and all obsolete Hilt catalog keys were removed. KSP and Room processing remain. data-local/data-remote now explicitly depend on common for the context qualifier; app explicitly depends on ui-people/ui-streamings for generated graph visibility. No module consolidation, toolchain upgrades, navigation migration, storage/schema changes, data clearing or worker renaming.

Two focused Android test classes are added. WorkManager work-testing uses the existing runtime version (2.12.0), solely in androidTest. App's component is internal with an explicit type so tests can inspect the existing application graph without creating a second root; it remains immutable.

## Verification so far

| Command/check                                                           | Actual outcome                                                                                                                                                                                         |
|-------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Baseline ./gradlew :app:assembleDebug testDebugUnitTest --console=plain | Passed, 1m26s; 941 tasks, 801 executed, 140 up-to-date; ../phase-1/report.md (baseline evidence)                                                                                                       |
| Same command after integration                                          | Passed on first compile attempt, 2m17s; 858 actionable tasks, all executed; verification.md (post-cutover debug result)                                                                                |
| IDE Kotlin audit: imports dagger.hilt/androidx.hilt, @Hilt, @InstallIn  | No matches                                                                                                                                                                                             |
| IDE *.kts and *.toml case-insensitive hilt audit                        | No matches                                                                                                                                                                                             |
| Release compile and Android test APK assembly                           | Passed; 1233 tasks all executed; verification.md (release/test compilation result)                                                                                                                     |
| Final debug assembly and release R8                                     | Passed; 1374 tasks, 6 executed/1368 up-to-date; verification.md (debug/R8 result)                                                                                                                      |
| Focused device tests                                                    | Fresh execution passed: OK (7 tests), emulator-5554/API 37; device-tests.log                                                                                                                           |
| Resolved dependency audit                                               | Passed independent invocation: 30 tasks, no Hilt matches; full app classpaths, all 28 former consumers' debug KSP processors, root/app build environments; verification.md (resolved dependency audit) |
| Production startup observation                                          | In-place install/launch succeeded; Welcome overlay above Discover observed using layout --no-idle; full manual flows remain pending                                                                    |
| Signed release packaging                                                | Pre-existing missing app/keystore; signing unchanged; independent compile/R8 passed                                                                                                                    |
| User manual validation                                                  | User reports all checklist items complete except widgets: M01–M08 and M10 passed; M09 deferred until after the entire migration                                                                        |
| Explicit phase approval                                                 | Approved; Phase 2 done at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC); Phase 3 explicitly not authorized                                                                                         |

Existing unit-test assertions and baselines were preserved. Task execution totals are not test counts. Editor errors for missing generated components/catalog accessors during the cutover were intermediate diagnostics; compilation subsequently passed. Both new Android test classes compiled and all seven tests ran successfully. Exact commands, dependency configurations, execution/cache states, failed attempts and limits are recorded in [verification.md](verification.md). User manual results are recorded separately: all checklist items passed except the explicitly deferred widget check. Explicit Phase 2 approval was received at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC); Phase 2 is done with the widget deferral retained.

## Concerns and interventions

| ID   | Decision/evidence                                                                        | State                                                                                                                                                                                                       |
|------|------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| C001 | Preserve ViewModelScoped cases via a child per factory creation, not singleton promotion | Implemented; focused child-scope and store/key/handle tests passed                                                                                                                                          |
| C002 | Internal feature types are contributed locally through public Dagger module facades      | Debug compiler passed                                                                                                                                                                                       |
| C003 | WorkManager configuration can request graph before App.onCreate                          | Lazy graph and Provider factories implemented; production application launch and worker construction passed; earliest pre-onCreate provider access not separately forced                                    |
| C004 | Worker identity/persistence                                                              | Class names/scheduling code preserved; worker construction/fallback tests and release R8 passed; existing queued-work execution remains manually unverified                                                 |
| C005 | Test bootstraps                                                                          | No Hilt fake graph/replacement tests existed; original tests unchanged                                                                                                                                      |
| C006 | Tool handoff stalls                                                                      | Two multi-command shell wrappers did not return expected background handoff; waits terminated, sessions checked, simple immediate-background commands used instead; no pass claimed for stalled invocations |
| C007 | User interruption                                                                        | User stopped earlier waiting turn and explicitly resumed; accepted foundation/doc changes preserved                                                                                                         |
| C008 | Reference commit                                                                         | User-owned validated Dagger commit remains pending; no commit/push authorized or performed                                                                                                                  |

The user reports the manual checklist complete except widgets. M01–M08 and M10 are recorded as passed; M09 remains untested and is deferred by the user until after the entire migration. Carry M09 into migration closeout without requesting it at intermediate gates. Explicit Phase 2 approval was received at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC); Phase 3 remains unstarted and unauthorized. The [manual checklist](manual-validation.md) covers startup/data, Discover/Search, show/movie detail/season/comments arguments, parent-child navigation, recreation, preferences, collection/progress, widgets and optional account/backup flows. No backend delivery/retry, device-wide process death, fresh-device behavior or performance result is claimed. Phase 1's independent manual gate is also unresolved. See [evaluation notes](../evaluation-notes.md) for the checkpoint overshoot and additional instructions required during this first attempt; the skill itself is unchanged.

## Complete implementation file list

This list covers phase implementation plus the two earlier foundation annotations, identified below; baseline was clean. Phase records are grouped in this directory; migration-wide records remain in its parent. Verbose raw logs were removed at the user's request; commands/results/limitations remain in verification.md and the small device-tests.log. No implementation files were deleted.

| Action                     | Path                                                                                                                                |
|----------------------------|-------------------------------------------------------------------------------------------------------------------------------------|
| Modified                   | app/build.gradle.kts                                                                                                                |
| Created                    | app/src/androidTest/java/com/michaldrabik/showly2/di/AppGraphTest.kt                                                                |
| Created                    | app/src/androidTest/java/com/michaldrabik/showly2/di/GraphViewModelFactoryTest.kt                                                   |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/App.kt                                                                                   |
| Created                    | app/src/main/java/com/michaldrabik/showly2/di/AppAndroidModule.kt                                                                   |
| Created                    | app/src/main/java/com/michaldrabik/showly2/di/AppComponent.kt                                                                       |
| Created                    | app/src/main/java/com/michaldrabik/showly2/di/AppViewModelModule.kt                                                                 |
| Created                    | app/src/main/java/com/michaldrabik/showly2/di/AppWorkerFactory.kt                                                                   |
| Created                    | app/src/main/java/com/michaldrabik/showly2/di/ViewModelComponent.kt                                                                 |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/di/module/PreferencesModule.kt                                                           |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/di/module/ServicesModule.kt                                                              |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/di/module/WorkModule.kt                                                                  |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/MainActivity.kt                                                                  |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/MainViewModel.kt                                                                 |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainAnnouncementsCase.kt                                                   |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt                                                          |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainClearingCase.kt                                                        |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt                                                        |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainModesCase.kt                                                           |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt                                                            |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTraktCase.kt                                                           |
| Modified                   | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/MainDeepLinksCase.kt                                              |
| Modified                   | build.gradle.kts                                                                                                                    |
| Modified                   | common/build.gradle.kts                                                                                                             |
| Created (foundation phase) | common/src/main/java/com/michaldrabik/common/di/ApplicationContext.kt                                                               |
| Modified                   | common/src/main/java/com/michaldrabik/common/di/CommonBindingModule.kt                                                              |
| Created                    | common/src/main/java/com/michaldrabik/common/di/CommonModule.kt                                                                     |
| Created (foundation phase) | common/src/main/java/com/michaldrabik/common/di/ViewModelScoped.kt                                                                  |
| Modified                   | data-local/build.gradle.kts                                                                                                         |
| Modified                   | data-local/src/main/java/com/michaldrabik/data_local/di/LocalDataModule.kt                                                          |
| Modified                   | data-local/src/main/java/com/michaldrabik/data_local/di/SourcesModule.kt                                                            |
| Modified                   | data-local/src/main/java/com/michaldrabik/data_local/di/StorageModule.kt                                                            |
| Modified                   | data-remote/build.gradle.kts                                                                                                        |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/AwsModule.kt                                                       |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/OkHttpModule.kt                                                    |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/PreferencesModule.kt                                               |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RemoteDataModule.kt                                                |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RetrofitModule.kt                                                  |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TmdbModule.kt                                                      |
| Modified                   | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TraktModule.kt                                                     |
| Modified                   | gradle/libs.versions.toml                                                                                                           |
| Modified                   | repository/build.gradle.kts                                                                                                         |
| Modified                   | ui-backup/build.gradle.kts                                                                                                          |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupBindingModule.kt                                                        |
| Created                    | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupModule.kt                                                               |
| Created                    | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt                                                    |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt                                          |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt                                         |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt                            |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt                                         |
| Modified                   | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportViewModel.kt                                        |
| Modified                   | ui-base/build.gradle.kts                                                                                                            |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/BaseBottomSheetFragment.kt                                                           |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/BaseFragment.kt                                                                      |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuBottomSheet.kt                      |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuViewModel.kt                        |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuHiddenCase.kt                 |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuLoadItemCase.kt               |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuMyMoviesCase.kt               |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuPinnedCase.kt                 |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuWatchlistCase.kt              |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuBottomSheet.kt                        |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuViewModel.kt                          |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuHiddenCase.kt                   |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuLoadItemCase.kt                 |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuMyShowsCase.kt                  |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuOnHoldCase.kt                   |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuPinnedCase.kt                   |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuWatchlistCase.kt                |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionBottomSheet.kt                             |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionViewModel.kt                               |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksBottomSheet.kt                                              |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksViewModel.kt                                                |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsBottomSheet.kt                                          |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsSheetViewModel.kt                                       |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsEpisodeCase.kt                                    |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsMovieCase.kt                                      |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsSeasonCase.kt                                     |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsShowCase.kt                                       |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenBottomSheet.kt       |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenViewModel.kt         |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/cases/RemoveTraktHiddenCase.kt        |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressBottomSheet.kt   |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressViewModel.kt     |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/cases/RemoveTraktProgressCase.kt    |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistBottomSheet.kt |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistViewModel.kt   |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/cases/RemoveTraktWatchlistCase.kt  |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/sort_order/SortOrderBottomSheet.kt                                     |
| Created                    | ui-base/src/main/java/com/michaldrabik/ui_base/di/AndroidGraphOwner.kt                                                              |
| Created                    | ui-base/src/main/java/com/michaldrabik/ui_base/di/GraphViewModelFactory.kt                                                          |
| Created                    | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt                                                          |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/AnnouncementManager.kt                                                 |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/MovieAnnouncementScheduler.kt                               |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/ShowAnnouncementScheduler.kt                                |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/sync/ShowsMoviesSyncWorker.kt                                                        |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt                                                             |
| Modified                   | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt                                                   |
| Modified                   | ui-comments/build.gradle.kts                                                                                                        |
| Created                    | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt                                              |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsFragment.kt                                                 |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsViewModel.kt                                                |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/DeleteCommentCase.kt                                          |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadCommentsCase.kt                                           |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadRepliesCase.kt                                            |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentBottomSheet.kt                                               |
| Modified                   | ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentViewModel.kt                                                 |
| Modified                   | ui-discover-movies/build.gradle.kts                                                                                                 |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesFragment.kt                                      |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesViewModel.kt                                     |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverFiltersCase.kt                                   |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverMoviesCase.kt                                    |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/DiscoverMoviesModule.kt                                     |
| Created                    | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt                          |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedBottomSheet.kt           |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedViewModel.kt             |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresBottomSheet.kt       |
| Modified                   | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresViewModel.kt         |
| Modified                   | ui-discover/build.gradle.kts                                                                                                        |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverFragment.kt                                                          |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverViewModel.kt                                                         |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverFiltersCase.kt                                                 |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverShowsCase.kt                                                   |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverTwitterCase.kt                                                 |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/DiscoverModule.kt                                                         |
| Created                    | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt                                              |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedBottomSheet.kt                               |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedViewModel.kt                                 |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresBottomSheet.kt                           |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresViewModel.kt                             |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt                       |
| Modified                   | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksViewModel.kt                         |
| Modified                   | ui-episodes/build.gradle.kts                                                                                                        |
| Modified                   | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsBottomSheet.kt                                         |
| Modified                   | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsViewModel.kt                                           |
| Modified                   | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsSeasonCase.kt                                    |
| Modified                   | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsWatchedCase.kt                                   |
| Modified                   | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/links/EpisodeLinksBottomSheet.kt                                     |
| Created                    | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/di/UiEpisodesViewModelModule.kt                                              |
| Modified                   | ui-gallery/build.gradle.kts                                                                                                         |
| Created                    | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/di/UiGalleryViewModelModule.kt                                                 |
| Modified                   | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryFragment.kt                                                   |
| Modified                   | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryViewModel.kt                                                  |
| Modified                   | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/cases/ArtLoadImagesCase.kt                                              |
| Modified                   | ui-lists/build.gradle.kts                                                                                                           |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListBottomSheet.kt                                                    |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListViewModel.kt                                                      |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/CreateListCase.kt                                                     |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/ListDetailsCase.kt                                                    |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsFragment.kt                                                     |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsViewModel.kt                                                    |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsItemsCase.kt                                              |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsMainCase.kt                                               |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsSortCase.kt                                               |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt                                               |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTranslationsCase.kt                                       |
| Created                    | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt                                                         |
| Created                    | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt                                                       |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsFragment.kt                                                             |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsViewModel.kt                                                            |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/MainListsCase.kt                                                       |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/SortOrderListsCase.kt                                                  |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsBottomSheet.kt                                                   |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsViewModel.kt                                                     |
| Modified                   | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/cases/ManageListsCase.kt                                                    |
| Modified                   | ui-movie/build.gradle.kts                                                                                                           |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsFragment.kt                                                            |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsViewModel.kt                                                           |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsHiddenCase.kt                                                    |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsListsCase.kt                                                     |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMainCase.kt                                                      |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMyMoviesCase.kt                                                  |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsTranslationCase.kt                                               |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsWatchlistCase.kt                                                 |
| Created                    | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt                                                       |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionBottomSheet.kt                  |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionViewModel.kt                    |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionDetailsCase.kt            |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionImagesCase.kt             |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionMoviesCase.kt             |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionTranslationsCase.kt       |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsFragment.kt                       |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsViewModel.kt                      |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/cases/MovieDetailsCollectionsCase.kt                     |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleFragment.kt                                      |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleViewModel.kt                                     |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/cases/MovieDetailsPeopleCase.kt                                    |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsFragment.kt                                    |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsViewModel.kt                                   |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingCase.kt                                   |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingSpoilersCase.kt                           |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedFragment.kt                                    |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedViewModel.kt                                   |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/cases/MovieDetailsRelatedCase.kt                                  |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsFragment.kt                              |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsViewModel.kt                             |
| Modified                   | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/cases/MovieDetailsStreamingCase.kt                             |
| Modified                   | ui-my-movies/build.gradle.kts                                                                                                       |
| Created                    | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt                                              |
| Created                    | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt                                            |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreBottomSheet.kt                         |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreViewModel.kt                           |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenFragment.kt                                                   |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenViewModel.kt                                                  |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenLoadMoviesCase.kt                                       |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenRatingsCase.kt                                          |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenSortOrderCase.kt                                        |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesFragment.kt                                             |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesViewModel.kt                                            |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesFragment.kt                                               |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesViewModel.kt                                              |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesLoadCase.kt                                         |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesRatingsCase.kt                                      |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesSortingCase.kt                                      |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistFragment.kt                                             |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistViewModel.kt                                            |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistFiltersCase.kt                                    |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistLoadMoviesCase.kt                                 |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistRatingsCase.kt                                    |
| Modified                   | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistSortOrderCase.kt                                  |
| Modified                   | ui-my-shows/build.gradle.kts                                                                                                        |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreBottomSheet.kt                    |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreViewModel.kt                      |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt                |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkViewModel.kt                  |
| Created                    | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt                                                 |
| Created                    | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt                                               |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenFragment.kt                                                     |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenViewModel.kt                                                    |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenLoadShowsCase.kt                                          |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenRatingsCase.kt                                            |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenSortOrderCase.kt                                          |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenTranslationsCase.kt                                       |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsFragment.kt                                                |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsViewModel.kt                                               |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsFragment.kt                                                   |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsViewModel.kt                                                  |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsLoadShowsCase.kt                                        |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsRatingsCase.kt                                          |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsSortingCase.kt                                          |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsTranslationsCase.kt                                     |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersBottomSheet.kt                                 |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersViewModel.kt                                   |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistFragment.kt                                               |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistViewModel.kt                                              |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistFiltersCase.kt                                      |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistLoadShowsCase.kt                                    |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistRatingsCase.kt                                      |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistSortOrderCase.kt                                    |
| Modified                   | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistTranslationsCase.kt                                 |
| Modified                   | ui-people/build.gradle.kts                                                                                                          |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsBottomSheet.kt                                              |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsViewModel.kt                                                |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsCreditsCase.kt                                        |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsImagesCase.kt                                         |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsLoadCase.kt                                           |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsTranslationsCase.kt                                   |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/details/links/PersonLinksBottomSheet.kt                                          |
| Created                    | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt                                                    |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryFragment.kt                                                 |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryViewModel.kt                                                |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/cases/PersonGalleryImagesCase.kt                                         |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListBottomSheet.kt                                                    |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListViewModel.kt                                                      |
| Modified                   | ui-people/src/main/java/com/michaldrabik/ui_people/list/cases/PeopleListItemsCase.kt                                                |
| Modified                   | ui-premium/build.gradle.kts                                                                                                         |
| Modified                   | ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumFragment.kt                                                             |
| Modified                   | ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumViewModel.kt                                                            |
| Created                    | ui-premium/src/main/java/com/michaldrabik/ui_premium/di/UiPremiumViewModelModule.kt                                                 |
| Modified                   | ui-progress-movies/build.gradle.kts                                                                                                 |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesFragment.kt                             |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesViewModel.kt                            |
| Created                    | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt                            |
| Created                    | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt                          |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainFragment.kt                             |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainViewModel.kt                            |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesFragment.kt                             |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesViewModel.kt                            |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesPinnedCase.kt                     |
| Modified                   | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesSortCase.kt                       |
| Modified                   | ui-progress/build.gradle.kts                                                                                                        |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarFragment.kt                                                 |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarViewModel.kt                                                |
| Created                    | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt                                                |
| Created                    | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt                                              |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryFragment.kt                                                   |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryViewModel.kt                                                  |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/filters/HistoryPeriodFilterBottomSheet.kt                            |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainFragment.kt                                                 |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainViewModel.kt                                                |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/cases/ProgressMainEpisodesCase.kt                                       |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressFragment.kt                                                 |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressViewModel.kt                                                |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressFiltersCase.kt                                        |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressHeadersCase.kt                                        |
| Modified                   | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressSortOrderCase.kt                                      |
| Modified                   | ui-search/build.gradle.kts                                                                                                          |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/SearchFragment.kt                                                                |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/SearchViewModel.kt                                                               |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchFiltersCase.kt                                                       |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchInvalidateItemCase.kt                                                |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchQueryCase.kt                                                         |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchRecentsCase.kt                                                       |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSortingCase.kt                                                       |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSuggestionsCase.kt                                                   |
| Modified                   | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchTranslationsCase.kt                                                  |
| Created                    | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchAndroidModule.kt                                                      |
| Created                    | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchViewModelModule.kt                                                    |
| Modified                   | ui-settings/build.gradle.kts                                                                                                        |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsFragment.kt                                                          |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsViewModel.kt                                                         |
| Created                    | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsAndroidModule.kt                                                |
| Created                    | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt                                              |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupFragment.kt                                    |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupViewModel.kt                                   |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralFragment.kt                                  |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralViewModel.kt                                 |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralMainCase.kt                            |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralStreamingsCase.kt                      |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscFragment.kt                                        |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscViewModel.kt                                       |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscCacheCase.kt                                 |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscUserCase.kt                                  |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsFragment.kt                      |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsViewModel.kt                     |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/cases/SettingsNotificationsMainCase.kt                |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersFragment.kt                                |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersViewModel.kt                               |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesBottomSheet.kt                    |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesViewModel.kt                      |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesBottomSheet.kt                        |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesViewModel.kt                          |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsBottomSheet.kt                          |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsViewModel.kt                            |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktFragment.kt                                      |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktViewModel.kt                                     |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktCase.kt                                    |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktMainCase.kt                                |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsFragment.kt                                  |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsViewModel.kt                                 |
| Modified                   | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/cases/SettingsWidgetsMainCase.kt                            |
| Modified                   | ui-show/build.gradle.kts                                                                                                            |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsFragment.kt                                                               |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsViewModel.kt                                                              |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsHiddenCase.kt                                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsListsCase.kt                                                        |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMainCase.kt                                                         |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMyShowsCase.kt                                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsTranslationCase.kt                                                  |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsWatchlistCase.kt                                                    |
| Created                    | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowAndroidModule.kt                                                            |
| Created                    | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt                                                          |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesFragment.kt                                              |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesViewModel.kt                                             |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesAnnouncementsCase.kt                                          |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesLoadShowCase.kt                                               |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesMarkWatchedCase.kt                                            |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesRatingCase.kt                                                 |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetEpisodeWatchedCase.kt                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetSeasonWatchedCase.kt                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesTranslationCase.kt                                            |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeFragment.kt                               |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeViewModel.kt                              |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsNextEpisodeCase.kt                             |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsTranslationCase.kt                             |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsWatchedCase.kt                                 |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleFragment.kt                                         |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleViewModel.kt                                        |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/cases/ShowDetailsPeopleCase.kt                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsFragment.kt                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsViewModel.kt                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingCase.kt                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingSpoilersCase.kt                              |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedFragment.kt                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedViewModel.kt                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/cases/ShowDetailsRelatedCase.kt                                     |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsFragment.kt                                       |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsViewModel.kt                                      |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsLoadSeasonsCase.kt                                 |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsQuickProgressCase.kt                               |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsWatchedSeasonCase.kt                               |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsFragment.kt                                 |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsViewModel.kt                                |
| Modified                   | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/cases/ShowDetailsStreamingCase.kt                                |
| Modified                   | ui-statistics-movies/build.gradle.kts                                                                                               |
| Modified                   | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesFragment.kt                                |
| Modified                   | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesViewModel.kt                               |
| Modified                   | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/cases/StatisticsMoviesLoadRatingsCase.kt                   |
| Created                    | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/di/UiStatisticsMoviesViewModelModule.kt                    |
| Modified                   | ui-statistics/build.gradle.kts                                                                                                      |
| Modified                   | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsFragment.kt                                                    |
| Modified                   | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsViewModel.kt                                                   |
| Modified                   | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/cases/StatisticsLoadRatingsCase.kt                                       |
| Created                    | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/di/UiStatisticsViewModelModule.kt                                        |
| Modified                   | ui-streamings/build.gradle.kts                                                                                                      |
| Modified                   | ui-trakt-sync/build.gradle.kts                                                                                                      |
| Modified                   | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncFragment.kt                                                     |
| Modified                   | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt                                                    |
| Created                    | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncAndroidModule.kt                                           |
| Created                    | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncViewModelModule.kt                                         |
| Modified                   | ui-widgets/build.gradle.kts                                                                                                         |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/BaseWidgetProvider.kt                                                          |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetProvider.kt                                             |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetService.kt                                              |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetProvider.kt                                |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetService.kt                                 |
| Created                    | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt                                                   |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetEpisodeCheckService.kt                                  |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetProvider.kt                                             |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetService.kt                                              |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetCheckService.kt                            |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetProvider.kt                                |
| Modified                   | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetService.kt                                 |

## Completion boundary

Phase 2 implementation and automated verification are complete within the scope in verification.md. User-reported manual validation is complete for M01–M08 and M10; widgets (M09) are explicitly deferred until after the entire migration. Phase 2 was explicitly approved and marked done at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC), retaining the widget deferral. Phase 3 is not authorized. Phase 1 manual acceptance remains unresolved. Stop here: do not begin review/final-verification phases, create an overall completion report, refine the skill, commit, push or start another experiment. Signed release packaging remains limited by the pre-existing missing keystore. The manual checklist and original skill are separate; the skill is unchanged.

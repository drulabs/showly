# Phase 4 original-target reconciliation

Original expected list: B0 stable source IDs in discovery/target-inventory.md; content at accepted Phase 3 commit 056ee28707b797ea83a862fa3f03465bcbf484c4. Independent inventory filter: ui-base/ui-discover entries assigned Phase 4, not the list of edited files. Expected 60; actual 60; zero missing and zero unintended source targets. S154 GraphViewModelFactory stays Phase 10; S161/S164/S174 workers stay Phase 8. New common ViewModelScope token and existing child graph scope registration are supporting lifetime edits, not extra feature responsibility.

All 60 final sources exactly match their original content with the recorded annotation/import changes and twelve native alias signatures only. Scope/qualifier definitions, all constructor/provider/business bodies, hooks, scheduling and unscoped status are preserved. Original and final contribution sets are identical: eight shared UI + four Discover ViewModels and Discover network-sheet Android contribution. Full original 79/33 key sets are checked separately by the unchanged Phase2RegistryTest. Selected runtime native/legacy owner checks supplement this source audit; this table alone is not runtime proof.

| Stable ID | Original path | Native replacement / retained behavior |
| --- | --- | --- |
| S127 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuViewModel.kt | Native Inject constructor; original unscoped behavior |
| S128 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuHiddenCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S129 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuLoadItemCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S130 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuMyMoviesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S131 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuPinnedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S132 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuWatchlistCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S133 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuViewModel.kt | Native Inject constructor; original unscoped behavior |
| S134 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuHiddenCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S135 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuLoadItemCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S136 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuMyShowsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S137 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuOnHoldCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S138 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuPinnedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S139 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuWatchlistCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S140 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionViewModel.kt | Native Inject constructor; original unscoped behavior |
| S141 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksViewModel.kt | Native Inject constructor; original unscoped behavior |
| S142 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsSheetViewModel.kt | Native Inject constructor; original unscoped behavior |
| S143 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsEpisodeCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S144 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsMovieCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S145 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsSeasonCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S146 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsShowCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S147 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenViewModel.kt | Native Inject constructor; original unscoped behavior |
| S148 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/cases/RemoveTraktHiddenCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S149 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressViewModel.kt | Native Inject constructor; original unscoped behavior |
| S150 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/cases/RemoveTraktProgressCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S151 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistViewModel.kt | Native Inject constructor; original unscoped behavior |
| S152 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/cases/RemoveTraktWatchlistCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S153 | ui-base/src/main/java/com/michaldrabik/ui_base/dates/DateFormatProvider.kt | SingleIn(AppScope); same application owner |
| S155 | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | Native binding container/aliases/ClassKey/IntoMap; original keys, unscoped creators |
| S156 | ui-base/src/main/java/com/michaldrabik/ui_base/events/EventsManager.kt | SingleIn(AppScope); same application owner |
| S157 | ui-base/src/main/java/com/michaldrabik/ui_base/network/NetworkStatusProvider.kt | SingleIn(AppScope); same application owner |
| S158 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/AnnouncementManager.kt | SingleIn(AppScope); same application owner |
| S159 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/MovieAnnouncementScheduler.kt | Native Inject constructor; original unscoped behavior |
| S160 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/ShowAnnouncementScheduler.kt | Native Inject constructor; original unscoped behavior |
| S162 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/MoviesSyncRunner.kt | SingleIn(AppScope); same application owner |
| S163 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/ShowsSyncRunner.kt | SingleIn(AppScope); same application owner |
| S165 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportListsRunner.kt | SingleIn(AppScope); same application owner |
| S166 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportRatingsRunner.kt | SingleIn(AppScope); same application owner |
| S167 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchedRunner.kt | SingleIn(AppScope); same application owner |
| S168 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchlistRunner.kt | SingleIn(AppScope); same application owner |
| S169 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportListsRunner.kt | SingleIn(AppScope); same application owner |
| S170 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportRatingsRunner.kt | SingleIn(AppScope); same application owner |
| S171 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchedRunner.kt | SingleIn(AppScope); same application owner |
| S172 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchlistRunner.kt | SingleIn(AppScope); same application owner |
| S173 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncManager.kt | SingleIn(AppScope); same application owner |
| S175 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncListsRunner.kt | SingleIn(AppScope); same application owner |
| S176 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncRunner.kt | SingleIn(AppScope); same application owner |
| S177 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateEpisodesCase.kt | Native Inject constructor; original unscoped behavior |
| S178 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateMoviesCase.kt | Native Inject constructor; original unscoped behavior |
| S179 | ui-base/src/main/java/com/michaldrabik/ui_base/utilities/NetworkIconProvider.kt | SingleIn(AppScope); same application owner |
| S193 | ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverViewModel.kt | Native Inject constructor; original unscoped behavior |
| S194 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverFiltersCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S195 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverShowsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S196 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverTwitterCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S197 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/DiscoverModule.kt | Native container/Provides; unchanged provider body/unscoped lifetime |
| S198 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverAndroidModule.kt | Native container/contribution; same MembersInjector facade/call and exact key |
| S199 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | Native binding container/aliases/ClassKey/IntoMap; original keys, unscoped creators |
| S200 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedViewModel.kt | Native Inject constructor; original unscoped behavior |
| S201 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresViewModel.kt | Native Inject constructor; original unscoped behavior |
| S202 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt | Native Inject field; unchanged before-super onAttach hook |
| S203 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksViewModel.kt | Native Inject constructor; original unscoped behavior |

# Phase 10 independent original/native reconciliation

B0 fb4c5f8260b60d2eb13333be8dc656215159f500; current Phase 10 over accepted Phase 9 aa18a7e1c912668db09ef0d3a591665e326a2646. Expected list is the frozen 452-source inventory, not current registry output. All 452 paths read through IDE in bounded batches. B0 source reconstructed independently from full-context git diff (shell-541, 45,122 lines/465 sections), read through IDE in bounded ranges; console output was truncated, full saved log was read. Whitespace stripped by range readback is normalized for comparison, not source edits. All existing original paths agree with reconstructed current source; S028 is intentionally deleted. Phase 5 test's final function invocation correction is separately read back after this snapshot.

Original and native sets: 79 ViewModel keys, 33 Android keys, 139 child-scoped cases, 54 binding containers and 356 constructor files. Exact original/current registration sets have zero missing/extra. All 139 original child case files map to existing ViewModelScope on the existing extension. Thirty-one member-declaring files include direct App and inherited BaseWidgetProvider; four concrete providers inherit its field, so file counts differ from 33 Android registrations. Original direct App injection remains separate. Four assisted worker routes S119/S161/S164/S174 retain constructor/factory matching, dispatch strings, parameter identity and bodies.

After ignoring imports/DI annotations/comments/whitespace, 354 of 356 constructor files match B0 bodies/signatures exactly. Exceptions: S006 replaces deferred javax Provider inputs/calls with native functions; S016 retains explicit @param:ApplicationContext qualifier use-site. No constructor business-body differences. All thirty non-App member-declaring classes retain bodies/hooks under the same normalization. App's approved graph bootstrap and registry representations change; lazy graph/factory boundaries, onCreate ordering, policy, data initialization and widget update bodies remain. Runtime tests complement these textual checks; no general Kotlin-parser/whole-process-death proof claimed.

Original modules become native BindingContainer declarations and explicit root/child composition; Binds receiver forms and common/backup contributed aliases preserve the original return/implementation relationships. Original Module, Binds/Provides, scope/qualifier semantics reviewed alongside native graph compilation and runtime identities. S028 legacy ViewModelScoped has no remaining consumer; removed definition/usages are replaced by the already-established native ViewModelScope token. No parallel owner or duplicate registry. New inventory-external source sections are ten phase-test files, AppScope/ViewModelScope tokens and AndroidGraphOwner facade; these are migration support, not unexplained extra production bindings.

## Stable original-path mapping

| ID | Original path | Native responsibility / disposition |
| --- | --- | --- |
| S001 | app/src/androidTest/java/com/michaldrabik/showly2/di/GraphViewModelFactoryTest.kt | test; preserved native responsibility at same path |
| S002 | app/src/main/java/com/michaldrabik/showly2/App.kt | production, members; preserved native responsibility at same path |
| S003 | app/src/main/java/com/michaldrabik/showly2/di/AppAndroidModule.kt | production, module; preserved native responsibility at same path |
| S004 | app/src/main/java/com/michaldrabik/showly2/di/AppComponent.kt | production, root; preserved native responsibility at same path |
| S005 | app/src/main/java/com/michaldrabik/showly2/di/AppViewModelModule.kt | production, module; preserved native responsibility at same path |
| S006 | app/src/main/java/com/michaldrabik/showly2/di/AppWorkerFactory.kt | production, constructor; preserved native responsibility at same path |
| S007 | app/src/main/java/com/michaldrabik/showly2/di/ViewModelComponent.kt | production, child; preserved native responsibility at same path |
| S008 | app/src/main/java/com/michaldrabik/showly2/di/module/PreferencesModule.kt | production, module; preserved native responsibility at same path |
| S009 | app/src/main/java/com/michaldrabik/showly2/di/module/ServicesModule.kt | production, module; preserved native responsibility at same path |
| S010 | app/src/main/java/com/michaldrabik/showly2/di/module/WorkModule.kt | production, module; preserved native responsibility at same path |
| S011 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainActivity.kt | production, members; preserved native responsibility at same path |
| S012 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainViewModel.kt | production, constructor; preserved native responsibility at same path |
| S013 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainAnnouncementsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S014 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S015 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainClearingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S016 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S017 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainModesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S018 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S019 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTraktCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S020 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/ImdbDeepLinkCase.kt | production, constructor; preserved native responsibility at same path |
| S021 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/MainDeepLinksCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S022 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TmdbDeepLinkCase.kt | production, constructor; preserved native responsibility at same path |
| S023 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TraktDeepLinkCase.kt | production, constructor; preserved native responsibility at same path |
| S024 | app/src/main/java/com/michaldrabik/showly2/utilities/deeplink/DeepLinkResolver.kt | production, constructor; preserved native responsibility at same path |
| S025 | common/src/main/java/com/michaldrabik/common/di/ApplicationContext.kt | production; preserved native responsibility at same path |
| S026 | common/src/main/java/com/michaldrabik/common/di/CommonBindingModule.kt | production, module; preserved native responsibility at same path |
| S027 | common/src/main/java/com/michaldrabik/common/di/CommonModule.kt | production, module; preserved native responsibility at same path |
| S028 | common/src/main/java/com/michaldrabik/common/di/ViewModelScoped.kt | Removed obsolete scope; sole replacement ViewModelScope on existing extension |
| S029 | common/src/main/java/com/michaldrabik/common/dispatchers/DefaultCoroutineDispatchers.kt | production, constructor; preserved native responsibility at same path |
| S030 | data-local/src/main/java/com/michaldrabik/data_local/LocalDataSource.kt | production, constructor; preserved native responsibility at same path |
| S031 | data-local/src/main/java/com/michaldrabik/data_local/di/LocalDataModule.kt | production, module; preserved native responsibility at same path |
| S032 | data-local/src/main/java/com/michaldrabik/data_local/di/SourcesModule.kt | production, module; preserved native responsibility at same path |
| S033 | data-local/src/main/java/com/michaldrabik/data_local/di/StorageModule.kt | production, module; preserved native responsibility at same path |
| S034 | data-remote/src/main/java/com/michaldrabik/data_remote/RemoteDataSource.kt | production, constructor; preserved native responsibility at same path |
| S035 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/AwsModule.kt | production, module; preserved native responsibility at same path |
| S036 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/OkHttpModule.kt | production, module; preserved native responsibility at same path |
| S037 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/PreferencesModule.kt | production, module; preserved native responsibility at same path |
| S038 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RemoteDataModule.kt | production, module; preserved native responsibility at same path |
| S039 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RetrofitModule.kt | production, module; preserved native responsibility at same path |
| S040 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TmdbModule.kt | production, module; preserved native responsibility at same path |
| S041 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TraktModule.kt | production, module; preserved native responsibility at same path |
| S042 | data-remote/src/main/java/com/michaldrabik/data_remote/token/TraktTokenProvider.kt | production; preserved native responsibility at same path |
| S043 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/auth/TraktPkceProvider.kt | production, constructor; preserved native responsibility at same path |
| S044 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktAuthenticator.kt | production, constructor; preserved native responsibility at same path |
| S045 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktAuthorizationInterceptor.kt | production, constructor; preserved native responsibility at same path |
| S046 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktHeadersInterceptor.kt | production, constructor; preserved native responsibility at same path |
| S047 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktRefreshTokenInterceptor.kt | production, constructor; preserved native responsibility at same path |
| S048 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktRetryInterceptor.kt | production, constructor; preserved native responsibility at same path |
| S049 | repository/src/main/java/com/michaldrabik/repository/CommentsRepository.kt | production, constructor; preserved native responsibility at same path |
| S050 | repository/src/main/java/com/michaldrabik/repository/EpisodesManager.kt | production, constructor; preserved native responsibility at same path |
| S051 | repository/src/main/java/com/michaldrabik/repository/ListsRepository.kt | production, constructor; preserved native responsibility at same path |
| S052 | repository/src/main/java/com/michaldrabik/repository/OnHoldItemsRepository.kt | production, constructor; preserved native responsibility at same path |
| S053 | repository/src/main/java/com/michaldrabik/repository/PeopleRepository.kt | production, constructor; preserved native responsibility at same path |
| S054 | repository/src/main/java/com/michaldrabik/repository/PinnedItemsRepository.kt | production, constructor; preserved native responsibility at same path |
| S055 | repository/src/main/java/com/michaldrabik/repository/RatingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S056 | repository/src/main/java/com/michaldrabik/repository/TranslationsRepository.kt | production, constructor; preserved native responsibility at same path |
| S057 | repository/src/main/java/com/michaldrabik/repository/UserTraktManager.kt | production, constructor; preserved native responsibility at same path |
| S058 | repository/src/main/java/com/michaldrabik/repository/images/EpisodeImagesProvider.kt | production, constructor; preserved native responsibility at same path |
| S059 | repository/src/main/java/com/michaldrabik/repository/images/MovieImagesProvider.kt | production, constructor; preserved native responsibility at same path |
| S060 | repository/src/main/java/com/michaldrabik/repository/images/PeopleImagesProvider.kt | production, constructor; preserved native responsibility at same path |
| S061 | repository/src/main/java/com/michaldrabik/repository/images/ShowImagesProvider.kt | production, constructor; preserved native responsibility at same path |
| S062 | repository/src/main/java/com/michaldrabik/repository/mappers/CollectionMapper.kt | production, constructor; preserved native responsibility at same path |
| S063 | repository/src/main/java/com/michaldrabik/repository/mappers/CommentMapper.kt | production, constructor; preserved native responsibility at same path |
| S064 | repository/src/main/java/com/michaldrabik/repository/mappers/CustomListMapper.kt | production, constructor; preserved native responsibility at same path |
| S065 | repository/src/main/java/com/michaldrabik/repository/mappers/EpisodeMapper.kt | production, constructor; preserved native responsibility at same path |
| S066 | repository/src/main/java/com/michaldrabik/repository/mappers/IdsMapper.kt | production, constructor; preserved native responsibility at same path |
| S067 | repository/src/main/java/com/michaldrabik/repository/mappers/ImageMapper.kt | production, constructor; preserved native responsibility at same path |
| S068 | repository/src/main/java/com/michaldrabik/repository/mappers/Mappers.kt | production, constructor; preserved native responsibility at same path |
| S069 | repository/src/main/java/com/michaldrabik/repository/mappers/MovieMapper.kt | production, constructor; preserved native responsibility at same path |
| S070 | repository/src/main/java/com/michaldrabik/repository/mappers/PersonMapper.kt | production, constructor; preserved native responsibility at same path |
| S071 | repository/src/main/java/com/michaldrabik/repository/mappers/RatingsMapper.kt | production, constructor; preserved native responsibility at same path |
| S072 | repository/src/main/java/com/michaldrabik/repository/mappers/SeasonMapper.kt | production, constructor; preserved native responsibility at same path |
| S073 | repository/src/main/java/com/michaldrabik/repository/mappers/SettingsMapper.kt | production, constructor; preserved native responsibility at same path |
| S074 | repository/src/main/java/com/michaldrabik/repository/mappers/ShowMapper.kt | production, constructor; preserved native responsibility at same path |
| S075 | repository/src/main/java/com/michaldrabik/repository/mappers/StreamingsMapper.kt | production, constructor; preserved native responsibility at same path |
| S076 | repository/src/main/java/com/michaldrabik/repository/mappers/TranslationMapper.kt | production, constructor; preserved native responsibility at same path |
| S077 | repository/src/main/java/com/michaldrabik/repository/mappers/UserRatingsMapper.kt | production, constructor; preserved native responsibility at same path |
| S078 | repository/src/main/java/com/michaldrabik/repository/movies/DiscoverMoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S079 | repository/src/main/java/com/michaldrabik/repository/movies/HiddenMoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S080 | repository/src/main/java/com/michaldrabik/repository/movies/MovieCollectionsRepository.kt | production, constructor; preserved native responsibility at same path |
| S081 | repository/src/main/java/com/michaldrabik/repository/movies/MovieDetailsRepository.kt | production, constructor; preserved native responsibility at same path |
| S082 | repository/src/main/java/com/michaldrabik/repository/movies/MovieStreamingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S083 | repository/src/main/java/com/michaldrabik/repository/movies/MoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S084 | repository/src/main/java/com/michaldrabik/repository/movies/MyMoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S085 | repository/src/main/java/com/michaldrabik/repository/movies/RelatedMoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S086 | repository/src/main/java/com/michaldrabik/repository/movies/WatchlistMoviesRepository.kt | production, constructor; preserved native responsibility at same path |
| S087 | repository/src/main/java/com/michaldrabik/repository/movies/ratings/MoviesExternalRatingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S088 | repository/src/main/java/com/michaldrabik/repository/movies/ratings/MoviesRatingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S089 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsFiltersRepository.kt | production, constructor; preserved native responsibility at same path |
| S090 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S091 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSortRepository.kt | production, constructor; preserved native responsibility at same path |
| S092 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSpoilersRepository.kt | production, constructor; preserved native responsibility at same path |
| S093 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSyncRepository.kt | production, constructor; preserved native responsibility at same path |
| S094 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsViewModeRepository.kt | production, constructor; preserved native responsibility at same path |
| S095 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsWidgetsRepository.kt | production, constructor; preserved native responsibility at same path |
| S096 | repository/src/main/java/com/michaldrabik/repository/shows/DiscoverShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S097 | repository/src/main/java/com/michaldrabik/repository/shows/HiddenShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S098 | repository/src/main/java/com/michaldrabik/repository/shows/MyShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S099 | repository/src/main/java/com/michaldrabik/repository/shows/RelatedShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S100 | repository/src/main/java/com/michaldrabik/repository/shows/ShowDetailsRepository.kt | production, constructor; preserved native responsibility at same path |
| S101 | repository/src/main/java/com/michaldrabik/repository/shows/ShowStreamingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S102 | repository/src/main/java/com/michaldrabik/repository/shows/ShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S103 | repository/src/main/java/com/michaldrabik/repository/shows/WatchlistShowsRepository.kt | production, constructor; preserved native responsibility at same path |
| S104 | repository/src/main/java/com/michaldrabik/repository/shows/ratings/ShowsExternalRatingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S105 | repository/src/main/java/com/michaldrabik/repository/shows/ratings/ShowsRatingsRepository.kt | production, constructor; preserved native responsibility at same path |
| S106 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupBindingModule.kt | production, module; preserved native responsibility at same path |
| S107 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupModule.kt | production, module; preserved native responsibility at same path |
| S108 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt | production, module; preserved native responsibility at same path |
| S109 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt | production, module; preserved native responsibility at same path |
| S110 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt | production, members; preserved native responsibility at same path |
| S111 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt | production, constructor; preserved native responsibility at same path |
| S112 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupJsonUseCase.kt | production, constructor; preserved native responsibility at same path |
| S113 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupSchemeFromJsonUseCase.kt | production, constructor; preserved native responsibility at same path |
| S114 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/ReadBackupJsonFromFileUseCase.kt | production, constructor; preserved native responsibility at same path |
| S115 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/WriteBackupJsonToFileUseCase.kt | production, constructor; preserved native responsibility at same path |
| S116 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportListsRunner.kt | production, constructor; preserved native responsibility at same path |
| S117 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportMoviesRunner.kt | production, constructor; preserved native responsibility at same path |
| S118 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportShowsRunner.kt | production, constructor; preserved native responsibility at same path |
| S119 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt | production; preserved native responsibility at same path |
| S120 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/DefaultBackupExportWorker.kt | production, constructor; preserved native responsibility at same path |
| S121 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt | production, members; preserved native responsibility at same path |
| S122 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportViewModel.kt | production, constructor; preserved native responsibility at same path |
| S123 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportListsRunner.kt | production, constructor; preserved native responsibility at same path |
| S124 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportMoviesRunner.kt | production, constructor; preserved native responsibility at same path |
| S125 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportShowsRunner.kt | production, constructor; preserved native responsibility at same path |
| S126 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/workers/DefaultBackupImportWorker.kt | production, constructor; preserved native responsibility at same path |
| S127 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuViewModel.kt | production, constructor; preserved native responsibility at same path |
| S128 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuHiddenCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S129 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuLoadItemCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S130 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuMyMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S131 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuPinnedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S132 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuWatchlistCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S133 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuViewModel.kt | production, constructor; preserved native responsibility at same path |
| S134 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuHiddenCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S135 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuLoadItemCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S136 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuMyShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S137 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuOnHoldCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S138 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuPinnedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S139 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuWatchlistCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S140 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionViewModel.kt | production, constructor; preserved native responsibility at same path |
| S141 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksViewModel.kt | production, constructor; preserved native responsibility at same path |
| S142 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsSheetViewModel.kt | production, constructor; preserved native responsibility at same path |
| S143 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsEpisodeCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S144 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsMovieCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S145 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsSeasonCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S146 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsShowCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S147 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenViewModel.kt | production, constructor; preserved native responsibility at same path |
| S148 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/cases/RemoveTraktHiddenCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S149 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressViewModel.kt | production, constructor; preserved native responsibility at same path |
| S150 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/cases/RemoveTraktProgressCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S151 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistViewModel.kt | production, constructor; preserved native responsibility at same path |
| S152 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/cases/RemoveTraktWatchlistCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S153 | ui-base/src/main/java/com/michaldrabik/ui_base/dates/DateFormatProvider.kt | production, constructor; preserved native responsibility at same path |
| S154 | ui-base/src/main/java/com/michaldrabik/ui_base/di/GraphViewModelFactory.kt | production; preserved native responsibility at same path |
| S155 | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | production, module; preserved native responsibility at same path |
| S156 | ui-base/src/main/java/com/michaldrabik/ui_base/events/EventsManager.kt | production, constructor; preserved native responsibility at same path |
| S157 | ui-base/src/main/java/com/michaldrabik/ui_base/network/NetworkStatusProvider.kt | production, constructor; preserved native responsibility at same path |
| S158 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/AnnouncementManager.kt | production, constructor; preserved native responsibility at same path |
| S159 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/MovieAnnouncementScheduler.kt | production, constructor; preserved native responsibility at same path |
| S160 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/ShowAnnouncementScheduler.kt | production, constructor; preserved native responsibility at same path |
| S161 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/ShowsMoviesSyncWorker.kt | production; preserved native responsibility at same path |
| S162 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/MoviesSyncRunner.kt | production, constructor; preserved native responsibility at same path |
| S163 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/ShowsSyncRunner.kt | production, constructor; preserved native responsibility at same path |
| S164 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt | production; preserved native responsibility at same path |
| S165 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportListsRunner.kt | production, constructor; preserved native responsibility at same path |
| S166 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportRatingsRunner.kt | production, constructor; preserved native responsibility at same path |
| S167 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchedRunner.kt | production, constructor; preserved native responsibility at same path |
| S168 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchlistRunner.kt | production, constructor; preserved native responsibility at same path |
| S169 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportListsRunner.kt | production, constructor; preserved native responsibility at same path |
| S170 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportRatingsRunner.kt | production, constructor; preserved native responsibility at same path |
| S171 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchedRunner.kt | production, constructor; preserved native responsibility at same path |
| S172 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchlistRunner.kt | production, constructor; preserved native responsibility at same path |
| S173 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncManager.kt | production, constructor; preserved native responsibility at same path |
| S174 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt | production; preserved native responsibility at same path |
| S175 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncListsRunner.kt | production, constructor; preserved native responsibility at same path |
| S176 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncRunner.kt | production, constructor; preserved native responsibility at same path |
| S177 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateEpisodesCase.kt | production, constructor; preserved native responsibility at same path |
| S178 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateMoviesCase.kt | production, constructor; preserved native responsibility at same path |
| S179 | ui-base/src/main/java/com/michaldrabik/ui_base/utilities/NetworkIconProvider.kt | production, constructor; preserved native responsibility at same path |
| S180 | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt | production, module; preserved native responsibility at same path |
| S181 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S182 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/DeleteCommentCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S183 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadCommentsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S184 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadRepliesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S185 | ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentViewModel.kt | production, constructor; preserved native responsibility at same path |
| S186 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S187 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S188 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S189 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/DiscoverMoviesModule.kt | production, module; preserved native responsibility at same path |
| S190 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | production, module; preserved native responsibility at same path |
| S191 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedViewModel.kt | production, constructor; preserved native responsibility at same path |
| S192 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresViewModel.kt | production, constructor; preserved native responsibility at same path |
| S193 | ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverViewModel.kt | production, constructor; preserved native responsibility at same path |
| S194 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S195 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S196 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverTwitterCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S197 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/DiscoverModule.kt | production, module; preserved native responsibility at same path |
| S198 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverAndroidModule.kt | production, module; preserved native responsibility at same path |
| S199 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | production, module; preserved native responsibility at same path |
| S200 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedViewModel.kt | production, constructor; preserved native responsibility at same path |
| S201 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresViewModel.kt | production, constructor; preserved native responsibility at same path |
| S202 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt | production, members; preserved native responsibility at same path |
| S203 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksViewModel.kt | production, constructor; preserved native responsibility at same path |
| S204 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S205 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsSeasonCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S206 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsWatchedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S207 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/di/UiEpisodesViewModelModule.kt | production, module; preserved native responsibility at same path |
| S208 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/di/UiGalleryViewModelModule.kt | production, module; preserved native responsibility at same path |
| S209 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryViewModel.kt | production, constructor; preserved native responsibility at same path |
| S210 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/cases/ArtLoadImagesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S211 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListViewModel.kt | production, constructor; preserved native responsibility at same path |
| S212 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/CreateListCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S213 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/ListDetailsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S214 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsFragment.kt | production, members; preserved native responsibility at same path |
| S215 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S216 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsItemsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S217 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S218 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsSortCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S219 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S220 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S221 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/helpers/ListDetailsSorter.kt | production, constructor; preserved native responsibility at same path |
| S222 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | production, module; preserved native responsibility at same path |
| S223 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | production, module; preserved native responsibility at same path |
| S224 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsFragment.kt | production, members; preserved native responsibility at same path |
| S225 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S226 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/MainListsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S227 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/SortOrderListsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S228 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/helpers/ListsSorter.kt | production, constructor; preserved native responsibility at same path |
| S229 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsBottomSheet.kt | production, members; preserved native responsibility at same path |
| S230 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S231 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/cases/ManageListsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S232 | ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S233 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsHiddenCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S234 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsListsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S235 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S236 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMyMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S237 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsTranslationCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S238 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsWatchlistCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S239 | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | production, module; preserved native responsibility at same path |
| S240 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionViewModel.kt | production, constructor; preserved native responsibility at same path |
| S241 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionDetailsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S242 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionImagesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S243 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S244 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S245 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S246 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/cases/MovieDetailsCollectionsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S247 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleViewModel.kt | production, constructor; preserved native responsibility at same path |
| S248 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/cases/MovieDetailsPeopleCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S249 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S250 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S251 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingSpoilersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S252 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedViewModel.kt | production, constructor; preserved native responsibility at same path |
| S253 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/cases/MovieDetailsRelatedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S254 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S255 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/cases/MovieDetailsStreamingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S256 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemFilter.kt | production, constructor; preserved native responsibility at same path |
| S257 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemSorter.kt | production, constructor; preserved native responsibility at same path |
| S258 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | production, module; preserved native responsibility at same path |
| S259 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | production, module; preserved native responsibility at same path |
| S260 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreViewModel.kt | production, constructor; preserved native responsibility at same path |
| S261 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenFragment.kt | production, members; preserved native responsibility at same path |
| S262 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenViewModel.kt | production, constructor; preserved native responsibility at same path |
| S263 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenLoadMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S264 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S265 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenSortOrderCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S266 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S267 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesFragment.kt | production, members; preserved native responsibility at same path |
| S268 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S269 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesLoadCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S270 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S271 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesSortingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S272 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/helpers/MyMoviesSorter.kt | production, constructor; preserved native responsibility at same path |
| S273 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistFragment.kt | production, members; preserved native responsibility at same path |
| S274 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistViewModel.kt | production, constructor; preserved native responsibility at same path |
| S275 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S276 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistLoadMoviesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S277 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S278 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistSortOrderCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S279 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreViewModel.kt | production, constructor; preserved native responsibility at same path |
| S280 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt | production, members; preserved native responsibility at same path |
| S281 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkViewModel.kt | production, constructor; preserved native responsibility at same path |
| S282 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | production, module; preserved native responsibility at same path |
| S283 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | production, module; preserved native responsibility at same path |
| S284 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenFragment.kt | production, members; preserved native responsibility at same path |
| S285 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenViewModel.kt | production, constructor; preserved native responsibility at same path |
| S286 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenLoadShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S287 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S288 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenSortOrderCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S289 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S290 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/helpers/HiddenItemSorter.kt | production, constructor; preserved native responsibility at same path |
| S291 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S292 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsFragment.kt | production, members; preserved native responsibility at same path |
| S293 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S294 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsLoadShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S295 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S296 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsSortingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S297 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S298 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersViewModel.kt | production, constructor; preserved native responsibility at same path |
| S299 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/helpers/MyShowsItemSorter.kt | production, constructor; preserved native responsibility at same path |
| S300 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistFragment.kt | production, members; preserved native responsibility at same path |
| S301 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistViewModel.kt | production, constructor; preserved native responsibility at same path |
| S302 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S303 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistLoadShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S304 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S305 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistSortOrderCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S306 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S307 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemFilter.kt | production, constructor; preserved native responsibility at same path |
| S308 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemSorter.kt | production, constructor; preserved native responsibility at same path |
| S309 | ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S310 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsCreditsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S311 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsImagesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S312 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsLoadCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S313 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S314 | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | production, module; preserved native responsibility at same path |
| S315 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryViewModel.kt | production, constructor; preserved native responsibility at same path |
| S316 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/cases/PersonGalleryImagesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S317 | ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListViewModel.kt | production, constructor; preserved native responsibility at same path |
| S318 | ui-people/src/main/java/com/michaldrabik/ui_people/list/cases/PeopleListItemsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S319 | ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumViewModel.kt | production, constructor; preserved native responsibility at same path |
| S320 | ui-premium/src/main/java/com/michaldrabik/ui_premium/di/UiPremiumViewModelModule.kt | production, module; preserved native responsibility at same path |
| S321 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesFragment.kt | production, members; preserved native responsibility at same path |
| S322 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S323 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesFutureCase.kt | production, constructor; preserved native responsibility at same path |
| S324 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesRecentsCase.kt | production, constructor; preserved native responsibility at same path |
| S325 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarFutureFilter.kt | production, constructor; preserved native responsibility at same path |
| S326 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarRecentsFilter.kt | production, constructor; preserved native responsibility at same path |
| S327 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarFutureGrouper.kt | production, constructor; preserved native responsibility at same path |
| S328 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarRecentsGrouper.kt | production, constructor; preserved native responsibility at same path |
| S329 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarFutureSorter.kt | production, constructor; preserved native responsibility at same path |
| S330 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarRecentsSorter.kt | production, constructor; preserved native responsibility at same path |
| S331 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt | production, module; preserved native responsibility at same path |
| S332 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | production, module; preserved native responsibility at same path |
| S333 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/helpers/ProgressMoviesItemsSorter.kt | production, constructor; preserved native responsibility at same path |
| S334 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainViewModel.kt | production, constructor; preserved native responsibility at same path |
| S335 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/cases/ProgressMoviesMainCase.kt | production, constructor; preserved native responsibility at same path |
| S336 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesFragment.kt | production, members; preserved native responsibility at same path |
| S337 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S338 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesItemsCase.kt | production, constructor; preserved native responsibility at same path |
| S339 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesPinnedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S340 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesSortCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S341 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarFragment.kt | production, members; preserved native responsibility at same path |
| S342 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarViewModel.kt | production, constructor; preserved native responsibility at same path |
| S343 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarFutureCase.kt | production, constructor; preserved native responsibility at same path |
| S344 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarRecentsCase.kt | production, constructor; preserved native responsibility at same path |
| S345 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/WatchlistAppender.kt | production, constructor; preserved native responsibility at same path |
| S346 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarFutureFilter.kt | production, constructor; preserved native responsibility at same path |
| S347 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarRecentsFilter.kt | production, constructor; preserved native responsibility at same path |
| S348 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarFutureGrouper.kt | production, constructor; preserved native responsibility at same path |
| S349 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarRecentsGrouper.kt | production, constructor; preserved native responsibility at same path |
| S350 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | production, module; preserved native responsibility at same path |
| S351 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | production, module; preserved native responsibility at same path |
| S352 | ui-progress/src/main/java/com/michaldrabik/ui_progress/helpers/ProgressItemsSorter.kt | production, constructor; preserved native responsibility at same path |
| S353 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryFragment.kt | production, members; preserved native responsibility at same path |
| S354 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryViewModel.kt | production, constructor; preserved native responsibility at same path |
| S355 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/usecases/GetHistoryItemsCase.kt | production, constructor; preserved native responsibility at same path |
| S356 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/utilities/groupers/HistoryItemsGrouper.kt | production, constructor; preserved native responsibility at same path |
| S357 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainViewModel.kt | production, constructor; preserved native responsibility at same path |
| S358 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/cases/ProgressMainEpisodesCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S359 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressFragment.kt | production, members; preserved native responsibility at same path |
| S360 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressViewModel.kt | production, constructor; preserved native responsibility at same path |
| S361 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S362 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressHeadersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S363 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressItemsCase.kt | production, constructor; preserved native responsibility at same path |
| S364 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressSortOrderCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S365 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchFragment.kt | production, members; preserved native responsibility at same path |
| S366 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchViewModel.kt | production, constructor; preserved native responsibility at same path |
| S367 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchFiltersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S368 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchInvalidateItemCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S369 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchQueryCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S370 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchRecentsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S371 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSortingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S372 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSuggestionsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S373 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchTranslationsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S374 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchAndroidModule.kt | production, module; preserved native responsibility at same path |
| S375 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchViewModelModule.kt | production, module; preserved native responsibility at same path |
| S376 | ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S377 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsAndroidModule.kt | production, module; preserved native responsibility at same path |
| S378 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | production, module; preserved native responsibility at same path |
| S379 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupViewModel.kt | production, constructor; preserved native responsibility at same path |
| S380 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralViewModel.kt | production, constructor; preserved native responsibility at same path |
| S381 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S382 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralStreamingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S383 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscViewModel.kt | production, constructor; preserved native responsibility at same path |
| S384 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscCacheCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S385 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscUserCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S386 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S387 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/cases/SettingsNotificationsMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S388 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersViewModel.kt | production, constructor; preserved native responsibility at same path |
| S389 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S390 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/helpers/SettingsSpoilersHelper.kt | production, constructor; preserved native responsibility at same path |
| S391 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S392 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S393 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktFragment.kt | production, members; preserved native responsibility at same path |
| S394 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktViewModel.kt | production, constructor; preserved native responsibility at same path |
| S395 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S396 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S397 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S398 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/cases/SettingsWidgetsMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S399 | ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S400 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsHiddenCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S401 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsListsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S402 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMainCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S403 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMyShowsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S404 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsTranslationCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S405 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsWatchlistCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S406 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowAndroidModule.kt | production, module; preserved native responsibility at same path |
| S407 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | production, module; preserved native responsibility at same path |
| S408 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S409 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesAnnouncementsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S410 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesLoadShowCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S411 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesMarkWatchedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S412 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesRatingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S413 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetEpisodeWatchedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S414 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetSeasonWatchedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S415 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesTranslationCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S416 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeViewModel.kt | production, constructor; preserved native responsibility at same path |
| S417 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsNextEpisodeCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S418 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsTranslationCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S419 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsWatchedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S420 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleViewModel.kt | production, constructor; preserved native responsibility at same path |
| S421 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/cases/ShowDetailsPeopleCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S422 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S423 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S424 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingSpoilersCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S425 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedViewModel.kt | production, constructor; preserved native responsibility at same path |
| S426 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/cases/ShowDetailsRelatedCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S427 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsFragment.kt | production, members; preserved native responsibility at same path |
| S428 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S429 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsLoadSeasonsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S430 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsQuickProgressCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S431 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsWatchedSeasonCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S432 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/helpers/SeasonsCache.kt | production, constructor; preserved native responsibility at same path |
| S433 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S434 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/cases/ShowDetailsStreamingCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S435 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesViewModel.kt | production, constructor; preserved native responsibility at same path |
| S436 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/cases/StatisticsMoviesLoadRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S437 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/di/UiStatisticsMoviesViewModelModule.kt | production, module; preserved native responsibility at same path |
| S438 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsViewModel.kt | production, constructor; preserved native responsibility at same path |
| S439 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/cases/StatisticsLoadRatingsCase.kt | production, constructor, child scope; preserved native responsibility at same path |
| S440 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/di/UiStatisticsViewModelModule.kt | production, module; preserved native responsibility at same path |
| S441 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncFragment.kt | production, members; preserved native responsibility at same path |
| S442 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt | production, constructor; preserved native responsibility at same path |
| S443 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncAndroidModule.kt | production, module; preserved native responsibility at same path |
| S444 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncViewModelModule.kt | production, module; preserved native responsibility at same path |
| S445 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/BaseWidgetProvider.kt | production, members; preserved native responsibility at same path |
| S446 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetService.kt | production, members; preserved native responsibility at same path |
| S447 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetService.kt | production, members; preserved native responsibility at same path |
| S448 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | production, module; preserved native responsibility at same path |
| S449 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetEpisodeCheckService.kt | production, members; preserved native responsibility at same path |
| S450 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetService.kt | production, members; preserved native responsibility at same path |
| S451 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetCheckService.kt | production, members; preserved native responsibility at same path |
| S452 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetService.kt | production, members; preserved native responsibility at same path |

Original-target and current-source searches exclude generated build outputs/history from editable-source counts. Full source/resolved audits and test runner evidence remain in automated-verification.md; all nine manual routes passed, user-reported, and Phase 10/migration completion accepted (PLAN A10). No historical follow-up attribution changed.

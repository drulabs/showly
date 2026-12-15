# Phase 8 original-target reconciliation

Expected reconstructed independently from B0 stable source IDs assigned to Phase 8, including App direct member injection (S002). Actual search across six modules found 75 original legacy DI targets; four intentional shared-contract files excluded: AppComponent, ViewModelComponent, app PreferencesModule and GraphViewModelFactory, owned by Phase 10. Expected/current 71, no missing/extra, compared with accepted Phase 7 user commit 491a569bc8d794f277ff1bb1f6fc7699836dd80e. Fifty regular constructors/four assisted constructors/factories; sixteen child cases, three application bindings, sixteen VM aliases/two backup interface aliases, eleven containers, twenty-one keys (sixteen VM/five Android), eleven member fields across direct App/five registered Android targets. Six Gradle scripts and focused new test supplement source mapping.

All 77 readbacks match planned native imports/annotations/container/alias declaration changes and explicit constructor qualifier markers. Original bodies/visibility/unscoped status/constructor inputs/factory signatures/member hooks/scheduling routes unchanged; root/child/bootstrap/Class/Provider maps/shared definitions/widgets untouched. Source-wide Kotlin audit in these six modules has no Dagger imports/annotation/generated implementation references. Remaining javax preferences/Provider/shared scopes are deliberate T03/T04; historical facade comment is not active Dagger DI. Runtime and manual verification remain separate evidence.

| Stable ID | Original path | Native responsibility / preservation |
| --- | --- | --- |
| S002 | app/src/main/java/com/michaldrabik/showly2/App.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S003 | app/src/main/java/com/michaldrabik/showly2/di/AppAndroidModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S005 | app/src/main/java/com/michaldrabik/showly2/di/AppViewModelModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S006 | app/src/main/java/com/michaldrabik/showly2/di/AppWorkerFactory.kt | original unscoped behavior; native constructor |
| S011 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainActivity.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S012 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainViewModel.kt | original unscoped behavior; native constructor |
| S013 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainAnnouncementsCase.kt | native ViewModelScope; native constructor |
| S014 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt | native ViewModelScope; native constructor |
| S015 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainClearingCase.kt | native ViewModelScope; native constructor |
| S016 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt | native ViewModelScope; native constructor |
| S017 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainModesCase.kt | native ViewModelScope; native constructor |
| S018 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt | native ViewModelScope; native constructor |
| S019 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTraktCase.kt | native ViewModelScope; native constructor |
| S020 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/ImdbDeepLinkCase.kt | original unscoped behavior; native constructor |
| S021 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/MainDeepLinksCase.kt | native ViewModelScope; native constructor |
| S022 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TmdbDeepLinkCase.kt | original unscoped behavior; native constructor |
| S023 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TraktDeepLinkCase.kt | original unscoped behavior; native constructor |
| S024 | app/src/main/java/com/michaldrabik/showly2/utilities/deeplink/DeepLinkResolver.kt | native AppScope; native constructor |
| S106 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupBindingModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S107 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S108 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S109 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S110 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S111 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt | original unscoped behavior; native constructor |
| S112 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupJsonUseCase.kt | original unscoped behavior; native constructor |
| S113 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupSchemeFromJsonUseCase.kt | original unscoped behavior; native constructor |
| S114 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/ReadBackupJsonFromFileUseCase.kt | original unscoped behavior; native constructor |
| S115 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/WriteBackupJsonToFileUseCase.kt | original unscoped behavior; native constructor |
| S116 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportListsRunner.kt | original unscoped behavior; native constructor |
| S117 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportMoviesRunner.kt | original unscoped behavior; native constructor |
| S118 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportShowsRunner.kt | original unscoped behavior; native constructor |
| S119 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt | original unscoped behavior; native Assisted/AssistedInject + original handwritten Factory/runtime names/types/order and schedules |
| S120 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/DefaultBackupExportWorker.kt | native AppScope; native constructor |
| S121 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S122 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportViewModel.kt | original unscoped behavior; native constructor |
| S123 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportListsRunner.kt | original unscoped behavior; native constructor |
| S124 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportMoviesRunner.kt | original unscoped behavior; native constructor |
| S125 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportShowsRunner.kt | original unscoped behavior; native constructor |
| S126 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/workers/DefaultBackupImportWorker.kt | native AppScope; native constructor |
| S161 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/ShowsMoviesSyncWorker.kt | original unscoped behavior; native Assisted/AssistedInject + original handwritten Factory/runtime names/types/order and schedules |
| S164 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt | original unscoped behavior; native Assisted/AssistedInject + original handwritten Factory/runtime names/types/order and schedules |
| S174 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt | original unscoped behavior; native Assisted/AssistedInject + original handwritten Factory/runtime names/types/order and schedules |
| S319 | ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumViewModel.kt | original unscoped behavior; native constructor |
| S320 | ui-premium/src/main/java/com/michaldrabik/ui_premium/di/UiPremiumViewModelModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S376 | ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsViewModel.kt | original unscoped behavior; native constructor |
| S377 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsAndroidModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S378 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S379 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupViewModel.kt | original unscoped behavior; native constructor |
| S380 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralViewModel.kt | original unscoped behavior; native constructor |
| S381 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralMainCase.kt | native ViewModelScope; native constructor |
| S382 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralStreamingsCase.kt | native ViewModelScope; native constructor |
| S383 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscViewModel.kt | original unscoped behavior; native constructor |
| S384 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscCacheCase.kt | native ViewModelScope; native constructor |
| S385 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscUserCase.kt | native ViewModelScope; native constructor |
| S386 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsViewModel.kt | original unscoped behavior; native constructor |
| S387 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/cases/SettingsNotificationsMainCase.kt | native ViewModelScope; native constructor |
| S388 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersViewModel.kt | original unscoped behavior; native constructor |
| S389 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesViewModel.kt | original unscoped behavior; native constructor |
| S390 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/helpers/SettingsSpoilersHelper.kt | original unscoped behavior; native constructor |
| S391 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesViewModel.kt | original unscoped behavior; native constructor |
| S392 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsViewModel.kt | original unscoped behavior; native constructor |
| S393 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktFragment.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S394 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktViewModel.kt | original unscoped behavior; native constructor |
| S395 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktCase.kt | native ViewModelScope; native constructor |
| S396 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktMainCase.kt | native ViewModelScope; native constructor |
| S397 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsViewModel.kt | original unscoped behavior; native constructor |
| S398 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/cases/SettingsWidgetsMainCase.kt | native ViewModelScope; native constructor |
| S441 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncFragment.kt | original unscoped behavior; native members + unchanged hook/bootstrap |
| S442 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt | original unscoped behavior; native constructor |
| S443 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncAndroidModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |
| S444 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncViewModelModule.kt | original unscoped behavior; native container/aliases/contributions + original keys/includes |

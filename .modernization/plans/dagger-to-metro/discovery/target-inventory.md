# Original targets and source inventory

Baseline B0: fb4c5f8260b60d2eb13333be8dc656215159f500. Original source content is reconstructable from this committed ref. Stable IDs below must survive phased conversion; add replacement/hook/result links rather than replacing the original expected list.

## Inspection and counting

IDE query for imports of dagger/javax.inject/jakarta.inject plus DaggerAppComponent/bootstrap under **/src/** produced 727 matches across **452 files**. Full overflow result was read, and the 452 identified Kotlin files were read through IDE buffers in bounded batches. Complementary source searches included standalone/multiline Inject, use-site targets, FQNs, aliases, ClassKey, assisted declarations, graph APIs and lifecycle hooks. DI annotation aliases/FQN injection/use-site patterns returned no additional matches in this indexed scope; fully qualified dagger.assisted.AssistedFactory is separately captured in four workers. Java DI search returned no matches; the Java-named navigation directory is not evidence of a Java DI consumer.

This is source inspection plus pattern/class/parent reconciliation, not a general Kotlin parser or proof about generated/excluded source. Generated build outputs are not editable-source counts. IDE memory reads preserve current buffers; unindexed/excluded/generated outputs and merged third-party manifests remain explicit limits. Baseline graph compilation and framework tests complement, not replace, original-source reconstruction.

Observed: **54 module declarations; 79 ViewModel registrations in 22 modules; 33 Android registrations in 13 modules; 139 child-scoped case classes; 356 files with injected constructors; four assisted workers**. App injection is separate from the 33-target registry. Counts are files/declarations/registrations, not executed tests or measured coverage.

## Independent baseline reconciliation

Expected Android responsibilities were reconstructed from multiline/inline injected member declarations and inheritance, independently of the registration list: 31 direct member-declaring files include App and abstract BaseWidgetProvider. Excluding those two and expanding the base into four concrete provider subclasses yields 33 exact concrete targets. Comparison to 33 registration keys found **zero missing and zero unintended targets**. App has direct appComponent.inject(this); concrete Fragment/Activity/service hooks use injectAndroid(this), and all four provider subclasses inherit before-dispatch injection from BaseWidgetProvider.

SearchWidgetProvider extends AppWidgetProvider directly, has no injected fields and is intentionally absent from the registry. Backup export/import and both network-filter sheets include their corrected attach-time calls. No blanket base-Fragment injection is proposed.

Separately, constructor-injected classes extending BaseViewModel/ViewModel reconstruct **79 ViewModel sources**, matching all 79 registration keys. Inspecting scope annotations yields 139 case classes plus the distinct scoped ViewModelComponent declaration. These comparisons are baseline consistency evidence; no Metro replacements exist yet. Repeat against these original responsibilities during relevant phases and final audit; do not infer completeness from a clean Dagger search.

Member lifecycle order was inspected in original bodies; the existing FragmentMembersInjectionTest exercises actual framework attachment for four historically missed targets. AppGraphTest's three direct injectAndroid calls prove identity only, not automatic lifecycle injection for every target. Broader real framework route coverage remains a migration verification responsibility.

## Revision 2 phase assignments

Original B0 paths, IDs, targets and counts below are unchanged. Unimplemented revision 1 Phase 4 assignments are superseded by [the six behavior checkpoints and dependency evidence](phase-4-granularity.md). Shared registry API conversion is Phase 10, distinct from native feature contributions. ui-base workers are Phase 8; ui-base shared ViewModels/cases are Phase 4. Phase 1 is authorized; its common dispatcher replacement is tracked in [the phase report](../phase-1/report.md). Phase 2 is now implemented under its approved amendment: single native root/child; all A001–A033 adapter inputs use native MembersInjector while their existing contribution declarations/hooks remain. Actual root/child registry key sets match the independent B0 33/79 sets exactly (13 device tests passed). The 79 feature bindings and 139 scoped case declarations remain for their assigned native phases. T01 bridge is deleted; [Phase 2 report/evidence](../phase-2/report.md). Phase 2 is explicitly accepted (PLAN A02). Phase 3 native core/data/app-provider conversion and automated verification are complete; user manual validation complete and Phase 3 explicitly accepted (PLAN A03); see the checkpoint below.

## Registrations

A IDs identify Android injector entries; V IDs identify ViewModel entries. Planned replacement is native feature-local registration, same intended owner and same first-use hook. Current replacement/evidence status: **Phase 2 native injector inputs/root-child composition implemented and accepted; 33/79 key sets preserved. Phase 3 changes core producers only. Native feature contributions remain for their assigned Phases 4–9; registry API conversion remains Phase 10.**

| ID | Category | Original concrete responsibility | Original registration site | Owner phase |
| --- | --- | --- | --- | --- |
| A001 | android | com.michaldrabik.showly2.ui.main.MainActivity | app/src/main/java/com/michaldrabik/showly2/di/AppAndroidModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V001 | viewmodel | com.michaldrabik.showly2.ui.main.MainViewModel | app/src/main/java/com/michaldrabik/showly2/di/AppViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| A002 | android | com.michaldrabik.ui_backup.features.export.BackupExportFragment | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| A003 | android | com.michaldrabik.ui_backup.features.import_.BackupImportFragment | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V002 | viewmodel | com.michaldrabik.ui_backup.features.export.BackupExportViewModel | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V003 | viewmodel | com.michaldrabik.ui_backup.features.import_.BackupImportViewModel | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V004 | viewmodel | com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V005 | viewmodel | com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V006 | viewmodel | com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V007 | viewmodel | com.michaldrabik.ui_base.common.sheets.links.LinksViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V008 | viewmodel | com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V009 | viewmodel | com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V010 | viewmodel | com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V011 | viewmodel | com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V012 | viewmodel | com.michaldrabik.ui_comments.fragment.CommentsViewModel | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V013 | viewmodel | com.michaldrabik.ui_comments.post.PostCommentViewModel | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V014 | viewmodel | com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V015 | viewmodel | com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V016 | viewmodel | com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A004 | android | com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverAndroidModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V017 | viewmodel | com.michaldrabik.ui_discover.DiscoverViewModel | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V018 | viewmodel | com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V019 | viewmodel | com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V020 | viewmodel | com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | 2 graph/interop; 4 native contribution/adapter; 10 map API |
| V021 | viewmodel | com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/di/UiEpisodesViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V022 | viewmodel | com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/di/UiGalleryViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| A005 | android | com.michaldrabik.ui_lists.details.ListDetailsFragment | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A006 | android | com.michaldrabik.ui_lists.lists.ListsFragment | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A007 | android | com.michaldrabik.ui_lists.manage.ManageListsBottomSheet | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V023 | viewmodel | com.michaldrabik.ui_lists.create.CreateListViewModel | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V024 | viewmodel | com.michaldrabik.ui_lists.details.ListDetailsViewModel | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V025 | viewmodel | com.michaldrabik.ui_lists.lists.ListsViewModel | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V026 | viewmodel | com.michaldrabik.ui_lists.manage.ManageListsViewModel | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V027 | viewmodel | com.michaldrabik.ui_movie.MovieDetailsViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V028 | viewmodel | com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V029 | viewmodel | com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V030 | viewmodel | com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V031 | viewmodel | com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V032 | viewmodel | com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V033 | viewmodel | com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| A008 | android | com.michaldrabik.ui_my_movies.hidden.HiddenFragment | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A009 | android | com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A010 | android | com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V034 | viewmodel | com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V035 | viewmodel | com.michaldrabik.ui_my_movies.hidden.HiddenViewModel | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V036 | viewmodel | com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V037 | viewmodel | com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V038 | viewmodel | com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A011 | android | com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A012 | android | com.michaldrabik.ui_my_shows.hidden.HiddenFragment | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A013 | android | com.michaldrabik.ui_my_shows.myshows.MyShowsFragment | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A014 | android | com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V039 | viewmodel | com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V040 | viewmodel | com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V041 | viewmodel | com.michaldrabik.ui_my_shows.hidden.HiddenViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V042 | viewmodel | com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V043 | viewmodel | com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V044 | viewmodel | com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V045 | viewmodel | com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V046 | viewmodel | com.michaldrabik.ui_people.details.PersonDetailsViewModel | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V047 | viewmodel | com.michaldrabik.ui_people.gallery.PersonGalleryViewModel | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V048 | viewmodel | com.michaldrabik.ui_people.list.PeopleListViewModel | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V049 | viewmodel | com.michaldrabik.ui_premium.PremiumViewModel | ui-premium/src/main/java/com/michaldrabik/ui_premium/di/UiPremiumViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| A015 | android | com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A016 | android | com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V050 | viewmodel | com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V051 | viewmodel | com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V052 | viewmodel | com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A017 | android | com.michaldrabik.ui_progress.calendar.CalendarFragment | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A018 | android | com.michaldrabik.ui_progress.history.HistoryFragment | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A019 | android | com.michaldrabik.ui_progress.progress.ProgressFragment | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V053 | viewmodel | com.michaldrabik.ui_progress.calendar.CalendarViewModel | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V054 | viewmodel | com.michaldrabik.ui_progress.history.HistoryViewModel | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V055 | viewmodel | com.michaldrabik.ui_progress.main.ProgressMainViewModel | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V056 | viewmodel | com.michaldrabik.ui_progress.progress.ProgressViewModel | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A020 | android | com.michaldrabik.ui_search.SearchFragment | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchAndroidModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| V057 | viewmodel | com.michaldrabik.ui_search.SearchViewModel | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchViewModelModule.kt | 2 graph/interop; 6 native contribution/adapter; 10 map API |
| A021 | android | com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsAndroidModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V058 | viewmodel | com.michaldrabik.ui_settings.SettingsViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V059 | viewmodel | com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V060 | viewmodel | com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V061 | viewmodel | com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V062 | viewmodel | com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V063 | viewmodel | com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V064 | viewmodel | com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V065 | viewmodel | com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V066 | viewmodel | com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V067 | viewmodel | com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V068 | viewmodel | com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| A022 | android | com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowAndroidModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V069 | viewmodel | com.michaldrabik.ui_show.ShowDetailsViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V070 | viewmodel | com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V071 | viewmodel | com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V072 | viewmodel | com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V073 | viewmodel | com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V074 | viewmodel | com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V075 | viewmodel | com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V076 | viewmodel | com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | 2 graph/interop; 5 native contribution/adapter; 10 map API |
| V077 | viewmodel | com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/di/UiStatisticsMoviesViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| V078 | viewmodel | com.michaldrabik.ui_statistics.StatisticsViewModel | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/di/UiStatisticsViewModelModule.kt | 2 graph/interop; 7 native contribution/adapter; 10 map API |
| A023 | android | com.michaldrabik.ui_trakt_sync.TraktSyncFragment | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncAndroidModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| V079 | viewmodel | com.michaldrabik.ui_trakt_sync.TraktSyncViewModel | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncViewModelModule.kt | 2 graph/interop; 8 native contribution/adapter; 10 map API |
| A024 | android | com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A025 | android | com.michaldrabik.ui_widgets.calendar.CalendarWidgetService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A026 | android | com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A027 | android | com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A028 | android | com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A029 | android | com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A030 | android | com.michaldrabik.ui_widgets.progress.ProgressWidgetService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A031 | android | com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A032 | android | com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |
| A033 | android | com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | 2 graph/interop; 9 native contribution/adapter; 10 map API |

## Source sites

Every row is a committed original file, not a promise to edit every file. Shared factory/annotation/provider changes may require coordinated cross-phase work as specified in PLAN. Constructor/member/multibinding declarations retain their original behavior and visibility. Tests adapt representations while preserving assertions.

| ID | Original exact file | Classified responsibility | Phase assignment |
| --- | --- | --- | --- |
| S001 | app/src/androidTest/java/com/michaldrabik/showly2/di/GraphViewModelFactoryTest.kt | test | All phase verification; 10 map API adaptation |
| S002 | app/src/main/java/com/michaldrabik/showly2/App.kt | production, members | 2 bootstrap; 8 injection; 10 lookup |
| S003 | app/src/main/java/com/michaldrabik/showly2/di/AppAndroidModule.kt | production, module | 8 app consumers/workers |
| S004 | app/src/main/java/com/michaldrabik/showly2/di/AppComponent.kt | production, root | 2 graphs; 10 map API |
| S005 | app/src/main/java/com/michaldrabik/showly2/di/AppViewModelModule.kt | production, module | 8 app consumers/workers |
| S006 | app/src/main/java/com/michaldrabik/showly2/di/AppWorkerFactory.kt | production, constructor | 8 app consumers/workers |
| S007 | app/src/main/java/com/michaldrabik/showly2/di/ViewModelComponent.kt | production, child | 2 graphs; 10 map API |
| S008 | app/src/main/java/com/michaldrabik/showly2/di/module/PreferencesModule.kt | production, module | 3 providers |
| S009 | app/src/main/java/com/michaldrabik/showly2/di/module/ServicesModule.kt | production, module | 3 providers |
| S010 | app/src/main/java/com/michaldrabik/showly2/di/module/WorkModule.kt | production, module | 3 providers |
| S011 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainActivity.kt | production, members | 8 app consumers/workers |
| S012 | app/src/main/java/com/michaldrabik/showly2/ui/main/MainViewModel.kt | production, constructor | 8 app consumers/workers |
| S013 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainAnnouncementsCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S014 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S015 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainClearingCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S016 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S017 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainModesCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S018 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S019 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTraktCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S020 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/ImdbDeepLinkCase.kt | production, constructor | 8 app consumers/workers |
| S021 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/MainDeepLinksCase.kt | production, constructor, child scope | 8 app consumers/workers |
| S022 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TmdbDeepLinkCase.kt | production, constructor | 8 app consumers/workers |
| S023 | app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/TraktDeepLinkCase.kt | production, constructor | 8 app consumers/workers |
| S024 | app/src/main/java/com/michaldrabik/showly2/utilities/deeplink/DeepLinkResolver.kt | production, constructor | 8 app consumers/workers |
| S025 | common/src/main/java/com/michaldrabik/common/di/ApplicationContext.kt | production | 10 shared meta-annotations |
| S026 | common/src/main/java/com/michaldrabik/common/di/CommonBindingModule.kt | production, module | 1 pilot; 2 integration; 3 native common |
| S027 | common/src/main/java/com/michaldrabik/common/di/CommonModule.kt | production, module | 1 pilot; 2 integration; 3 native common |
| S028 | common/src/main/java/com/michaldrabik/common/di/ViewModelScoped.kt | production | 10 shared meta-annotations |
| S029 | common/src/main/java/com/michaldrabik/common/dispatchers/DefaultCoroutineDispatchers.kt | production, constructor | 1 pilot; 2 integration; 3 native common |
| S030 | data-local/src/main/java/com/michaldrabik/data_local/LocalDataSource.kt | production, constructor | 3 |
| S031 | data-local/src/main/java/com/michaldrabik/data_local/di/LocalDataModule.kt | production, module | 3 |
| S032 | data-local/src/main/java/com/michaldrabik/data_local/di/SourcesModule.kt | production, module | 3 |
| S033 | data-local/src/main/java/com/michaldrabik/data_local/di/StorageModule.kt | production, module | 3 |
| S034 | data-remote/src/main/java/com/michaldrabik/data_remote/RemoteDataSource.kt | production, constructor | 3 |
| S035 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/AwsModule.kt | production, module | 3 |
| S036 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/OkHttpModule.kt | production, module | 3 |
| S037 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/PreferencesModule.kt | production, module | 3 |
| S038 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RemoteDataModule.kt | production, module | 3 |
| S039 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RetrofitModule.kt | production, module | 3 |
| S040 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TmdbModule.kt | production, module | 3 |
| S041 | data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TraktModule.kt | production, module | 3 |
| S042 | data-remote/src/main/java/com/michaldrabik/data_remote/token/TraktTokenProvider.kt | production | 3 |
| S043 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/auth/TraktPkceProvider.kt | production, constructor | 3 |
| S044 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktAuthenticator.kt | production, constructor | 3 |
| S045 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktAuthorizationInterceptor.kt | production, constructor | 3 |
| S046 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktHeadersInterceptor.kt | production, constructor | 3 |
| S047 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktRefreshTokenInterceptor.kt | production, constructor | 3 |
| S048 | data-remote/src/main/java/com/michaldrabik/data_remote/trakt/interceptors/TraktRetryInterceptor.kt | production, constructor | 3 |
| S049 | repository/src/main/java/com/michaldrabik/repository/CommentsRepository.kt | production, constructor | 3 |
| S050 | repository/src/main/java/com/michaldrabik/repository/EpisodesManager.kt | production, constructor | 3 |
| S051 | repository/src/main/java/com/michaldrabik/repository/ListsRepository.kt | production, constructor | 3 |
| S052 | repository/src/main/java/com/michaldrabik/repository/OnHoldItemsRepository.kt | production, constructor | 3 |
| S053 | repository/src/main/java/com/michaldrabik/repository/PeopleRepository.kt | production, constructor | 3 |
| S054 | repository/src/main/java/com/michaldrabik/repository/PinnedItemsRepository.kt | production, constructor | 3 |
| S055 | repository/src/main/java/com/michaldrabik/repository/RatingsRepository.kt | production, constructor | 3 |
| S056 | repository/src/main/java/com/michaldrabik/repository/TranslationsRepository.kt | production, constructor | 3 |
| S057 | repository/src/main/java/com/michaldrabik/repository/UserTraktManager.kt | production, constructor | 3 |
| S058 | repository/src/main/java/com/michaldrabik/repository/images/EpisodeImagesProvider.kt | production, constructor | 3 |
| S059 | repository/src/main/java/com/michaldrabik/repository/images/MovieImagesProvider.kt | production, constructor | 3 |
| S060 | repository/src/main/java/com/michaldrabik/repository/images/PeopleImagesProvider.kt | production, constructor | 3 |
| S061 | repository/src/main/java/com/michaldrabik/repository/images/ShowImagesProvider.kt | production, constructor | 3 |
| S062 | repository/src/main/java/com/michaldrabik/repository/mappers/CollectionMapper.kt | production, constructor | 3 |
| S063 | repository/src/main/java/com/michaldrabik/repository/mappers/CommentMapper.kt | production, constructor | 3 |
| S064 | repository/src/main/java/com/michaldrabik/repository/mappers/CustomListMapper.kt | production, constructor | 3 |
| S065 | repository/src/main/java/com/michaldrabik/repository/mappers/EpisodeMapper.kt | production, constructor | 3 |
| S066 | repository/src/main/java/com/michaldrabik/repository/mappers/IdsMapper.kt | production, constructor | 3 |
| S067 | repository/src/main/java/com/michaldrabik/repository/mappers/ImageMapper.kt | production, constructor | 3 |
| S068 | repository/src/main/java/com/michaldrabik/repository/mappers/Mappers.kt | production, constructor | 3 |
| S069 | repository/src/main/java/com/michaldrabik/repository/mappers/MovieMapper.kt | production, constructor | 3 |
| S070 | repository/src/main/java/com/michaldrabik/repository/mappers/PersonMapper.kt | production, constructor | 3 |
| S071 | repository/src/main/java/com/michaldrabik/repository/mappers/RatingsMapper.kt | production, constructor | 3 |
| S072 | repository/src/main/java/com/michaldrabik/repository/mappers/SeasonMapper.kt | production, constructor | 3 |
| S073 | repository/src/main/java/com/michaldrabik/repository/mappers/SettingsMapper.kt | production, constructor | 3 |
| S074 | repository/src/main/java/com/michaldrabik/repository/mappers/ShowMapper.kt | production, constructor | 3 |
| S075 | repository/src/main/java/com/michaldrabik/repository/mappers/StreamingsMapper.kt | production, constructor | 3 |
| S076 | repository/src/main/java/com/michaldrabik/repository/mappers/TranslationMapper.kt | production, constructor | 3 |
| S077 | repository/src/main/java/com/michaldrabik/repository/mappers/UserRatingsMapper.kt | production, constructor | 3 |
| S078 | repository/src/main/java/com/michaldrabik/repository/movies/DiscoverMoviesRepository.kt | production, constructor | 3 |
| S079 | repository/src/main/java/com/michaldrabik/repository/movies/HiddenMoviesRepository.kt | production, constructor | 3 |
| S080 | repository/src/main/java/com/michaldrabik/repository/movies/MovieCollectionsRepository.kt | production, constructor | 3 |
| S081 | repository/src/main/java/com/michaldrabik/repository/movies/MovieDetailsRepository.kt | production, constructor | 3 |
| S082 | repository/src/main/java/com/michaldrabik/repository/movies/MovieStreamingsRepository.kt | production, constructor | 3 |
| S083 | repository/src/main/java/com/michaldrabik/repository/movies/MoviesRepository.kt | production, constructor | 3 |
| S084 | repository/src/main/java/com/michaldrabik/repository/movies/MyMoviesRepository.kt | production, constructor | 3 |
| S085 | repository/src/main/java/com/michaldrabik/repository/movies/RelatedMoviesRepository.kt | production, constructor | 3 |
| S086 | repository/src/main/java/com/michaldrabik/repository/movies/WatchlistMoviesRepository.kt | production, constructor | 3 |
| S087 | repository/src/main/java/com/michaldrabik/repository/movies/ratings/MoviesExternalRatingsRepository.kt | production, constructor | 3 |
| S088 | repository/src/main/java/com/michaldrabik/repository/movies/ratings/MoviesRatingsRepository.kt | production, constructor | 3 |
| S089 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsFiltersRepository.kt | production, constructor | 3 |
| S090 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsRepository.kt | production, constructor | 3 |
| S091 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSortRepository.kt | production, constructor | 3 |
| S092 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSpoilersRepository.kt | production, constructor | 3 |
| S093 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsSyncRepository.kt | production, constructor | 3 |
| S094 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsViewModeRepository.kt | production, constructor | 3 |
| S095 | repository/src/main/java/com/michaldrabik/repository/settings/SettingsWidgetsRepository.kt | production, constructor | 3 |
| S096 | repository/src/main/java/com/michaldrabik/repository/shows/DiscoverShowsRepository.kt | production, constructor | 3 |
| S097 | repository/src/main/java/com/michaldrabik/repository/shows/HiddenShowsRepository.kt | production, constructor | 3 |
| S098 | repository/src/main/java/com/michaldrabik/repository/shows/MyShowsRepository.kt | production, constructor | 3 |
| S099 | repository/src/main/java/com/michaldrabik/repository/shows/RelatedShowsRepository.kt | production, constructor | 3 |
| S100 | repository/src/main/java/com/michaldrabik/repository/shows/ShowDetailsRepository.kt | production, constructor | 3 |
| S101 | repository/src/main/java/com/michaldrabik/repository/shows/ShowStreamingsRepository.kt | production, constructor | 3 |
| S102 | repository/src/main/java/com/michaldrabik/repository/shows/ShowsRepository.kt | production, constructor | 3 |
| S103 | repository/src/main/java/com/michaldrabik/repository/shows/WatchlistShowsRepository.kt | production, constructor | 3 |
| S104 | repository/src/main/java/com/michaldrabik/repository/shows/ratings/ShowsExternalRatingsRepository.kt | production, constructor | 3 |
| S105 | repository/src/main/java/com/michaldrabik/repository/shows/ratings/ShowsRatingsRepository.kt | production, constructor | 3 |
| S106 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupBindingModule.kt | production, module | 8 |
| S107 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupModule.kt | production, module | 8 |
| S108 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt | production, module | 8 |
| S109 | ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupViewModelModule.kt | production, module | 8 |
| S110 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt | production, members | 8 |
| S111 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt | production, constructor | 8 |
| S112 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupJsonUseCase.kt | production, constructor | 8 |
| S113 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/CreateBackupSchemeFromJsonUseCase.kt | production, constructor | 8 |
| S114 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/ReadBackupJsonFromFileUseCase.kt | production, constructor | 8 |
| S115 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/cases/WriteBackupJsonToFileUseCase.kt | production, constructor | 8 |
| S116 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportListsRunner.kt | production, constructor | 8 |
| S117 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportMoviesRunner.kt | production, constructor | 8 |
| S118 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/runners/BackupExportShowsRunner.kt | production, constructor | 8 |
| S119 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt | production | 8 |
| S120 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/DefaultBackupExportWorker.kt | production, constructor | 8 |
| S121 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt | production, members | 8 |
| S122 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportViewModel.kt | production, constructor | 8 |
| S123 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportListsRunner.kt | production, constructor | 8 |
| S124 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportMoviesRunner.kt | production, constructor | 8 |
| S125 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/runners/BackupImportShowsRunner.kt | production, constructor | 8 |
| S126 | ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/workers/DefaultBackupImportWorker.kt | production, constructor | 8 |
| S127 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S128 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuHiddenCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S129 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuLoadItemCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S130 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuMyMoviesCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S131 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuPinnedCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S132 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuWatchlistCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S133 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S134 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuHiddenCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S135 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuLoadItemCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S136 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuMyShowsCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S137 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuOnHoldCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S138 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuPinnedCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S139 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuWatchlistCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S140 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S141 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S142 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsSheetViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S143 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsEpisodeCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S144 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsMovieCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S145 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsSeasonCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S146 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsShowCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S147 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S148 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/cases/RemoveTraktHiddenCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S149 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S150 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/cases/RemoveTraktProgressCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S151 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistViewModel.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S152 | ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/cases/RemoveTraktWatchlistCase.kt | production, constructor, child scope | 4 shared UI; 8 worker compatibility retained |
| S153 | ui-base/src/main/java/com/michaldrabik/ui_base/dates/DateFormatProvider.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S154 | ui-base/src/main/java/com/michaldrabik/ui_base/di/GraphViewModelFactory.kt | production | 10 shared map API |
| S155 | ui-base/src/main/java/com/michaldrabik/ui_base/di/UiBaseViewModelModule.kt | production, module | 4 shared UI; 8 worker compatibility retained |
| S156 | ui-base/src/main/java/com/michaldrabik/ui_base/events/EventsManager.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S157 | ui-base/src/main/java/com/michaldrabik/ui_base/network/NetworkStatusProvider.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S158 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/AnnouncementManager.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S159 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/MovieAnnouncementScheduler.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S160 | ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/ShowAnnouncementScheduler.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S161 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/ShowsMoviesSyncWorker.kt | production | 8 assisted workers |
| S162 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/MoviesSyncRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S163 | ui-base/src/main/java/com/michaldrabik/ui_base/sync/runners/ShowsSyncRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S164 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt | production | 8 assisted workers |
| S165 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportListsRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S166 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportRatingsRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S167 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchedRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S168 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/exports/TraktExportWatchlistRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S169 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportListsRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S170 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportRatingsRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S171 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchedRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S172 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/imports/TraktImportWatchlistRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S173 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncManager.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S174 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt | production | 8 assisted workers |
| S175 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncListsRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S176 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/QuickSyncRunner.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S177 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateEpisodesCase.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S178 | ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/runners/cases/QuickSyncDuplicateMoviesCase.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S179 | ui-base/src/main/java/com/michaldrabik/ui_base/utilities/NetworkIconProvider.kt | production, constructor | 4 shared UI; 8 worker compatibility retained |
| S180 | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt | production, module | 5 |
| S181 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsViewModel.kt | production, constructor | 5 |
| S182 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/DeleteCommentCase.kt | production, constructor, child scope | 5 |
| S183 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadCommentsCase.kt | production, constructor, child scope | 5 |
| S184 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadRepliesCase.kt | production, constructor, child scope | 5 |
| S185 | ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentViewModel.kt | production, constructor | 5 |
| S186 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesViewModel.kt | production, constructor | 6 |
| S187 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverFiltersCase.kt | production, constructor, child scope | 6 |
| S188 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverMoviesCase.kt | production, constructor, child scope | 6 |
| S189 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/DiscoverMoviesModule.kt | production, module | 6 |
| S190 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | production, module | 6 |
| S191 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedViewModel.kt | production, constructor | 6 |
| S192 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresViewModel.kt | production, constructor | 6 |
| S193 | ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverViewModel.kt | production, constructor | 4 |
| S194 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverFiltersCase.kt | production, constructor, child scope | 4 |
| S195 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverShowsCase.kt | production, constructor, child scope | 4 |
| S196 | ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverTwitterCase.kt | production, constructor, child scope | 4 |
| S197 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/DiscoverModule.kt | production, module | 4 |
| S198 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverAndroidModule.kt | production, module | 4 |
| S199 | ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverViewModelModule.kt | production, module | 4 |
| S200 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedViewModel.kt | production, constructor | 4 |
| S201 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresViewModel.kt | production, constructor | 4 |
| S202 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt | production, members | 4 |
| S203 | ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksViewModel.kt | production, constructor | 4 |
| S204 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsViewModel.kt | production, constructor | 5 |
| S205 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsSeasonCase.kt | production, constructor, child scope | 5 |
| S206 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsWatchedCase.kt | production, constructor, child scope | 5 |
| S207 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/di/UiEpisodesViewModelModule.kt | production, module | 5 |
| S208 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/di/UiGalleryViewModelModule.kt | production, module | 5 |
| S209 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryViewModel.kt | production, constructor | 5 |
| S210 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/cases/ArtLoadImagesCase.kt | production, constructor, child scope | 5 |
| S211 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListViewModel.kt | production, constructor | 6 |
| S212 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/CreateListCase.kt | production, constructor, child scope | 6 |
| S213 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/ListDetailsCase.kt | production, constructor, child scope | 6 |
| S214 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsFragment.kt | production, members | 6 |
| S215 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsViewModel.kt | production, constructor | 6 |
| S216 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsItemsCase.kt | production, constructor, child scope | 6 |
| S217 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsMainCase.kt | production, constructor, child scope | 6 |
| S218 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsSortCase.kt | production, constructor, child scope | 6 |
| S219 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt | production, constructor, child scope | 6 |
| S220 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTranslationsCase.kt | production, constructor, child scope | 6 |
| S221 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/helpers/ListDetailsSorter.kt | production, constructor | 6 |
| S222 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | production, module | 6 |
| S223 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | production, module | 6 |
| S224 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsFragment.kt | production, members | 6 |
| S225 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsViewModel.kt | production, constructor | 6 |
| S226 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/MainListsCase.kt | production, constructor, child scope | 6 |
| S227 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/SortOrderListsCase.kt | production, constructor, child scope | 6 |
| S228 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/helpers/ListsSorter.kt | production, constructor | 6 |
| S229 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsBottomSheet.kt | production, members | 6 |
| S230 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsViewModel.kt | production, constructor | 6 |
| S231 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/cases/ManageListsCase.kt | production, constructor, child scope | 6 |
| S232 | ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsViewModel.kt | production, constructor | 5 |
| S233 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsHiddenCase.kt | production, constructor, child scope | 5 |
| S234 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsListsCase.kt | production, constructor, child scope | 5 |
| S235 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMainCase.kt | production, constructor, child scope | 5 |
| S236 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMyMoviesCase.kt | production, constructor, child scope | 5 |
| S237 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsTranslationCase.kt | production, constructor, child scope | 5 |
| S238 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsWatchlistCase.kt | production, constructor, child scope | 5 |
| S239 | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | production, module | 5 |
| S240 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionViewModel.kt | production, constructor | 5 |
| S241 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionDetailsCase.kt | production, constructor, child scope | 5 |
| S242 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionImagesCase.kt | production, constructor, child scope | 5 |
| S243 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionMoviesCase.kt | production, constructor, child scope | 5 |
| S244 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionTranslationsCase.kt | production, constructor, child scope | 5 |
| S245 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsViewModel.kt | production, constructor | 5 |
| S246 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/cases/MovieDetailsCollectionsCase.kt | production, constructor, child scope | 5 |
| S247 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleViewModel.kt | production, constructor | 5 |
| S248 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/cases/MovieDetailsPeopleCase.kt | production, constructor, child scope | 5 |
| S249 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsViewModel.kt | production, constructor | 5 |
| S250 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingCase.kt | production, constructor, child scope | 5 |
| S251 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingSpoilersCase.kt | production, constructor, child scope | 5 |
| S252 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedViewModel.kt | production, constructor | 5 |
| S253 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/cases/MovieDetailsRelatedCase.kt | production, constructor, child scope | 5 |
| S254 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsViewModel.kt | production, constructor | 5 |
| S255 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/cases/MovieDetailsStreamingCase.kt | production, constructor, child scope | 5 |
| S256 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemFilter.kt | production, constructor | 6 |
| S257 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemSorter.kt | production, constructor | 6 |
| S258 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | production, module | 6 |
| S259 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | production, module | 6 |
| S260 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreViewModel.kt | production, constructor | 6 |
| S261 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenFragment.kt | production, members | 6 |
| S262 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenViewModel.kt | production, constructor | 6 |
| S263 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenLoadMoviesCase.kt | production, constructor, child scope | 6 |
| S264 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenRatingsCase.kt | production, constructor, child scope | 6 |
| S265 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenSortOrderCase.kt | production, constructor, child scope | 6 |
| S266 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesViewModel.kt | production, constructor | 6 |
| S267 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesFragment.kt | production, members | 6 |
| S268 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesViewModel.kt | production, constructor | 6 |
| S269 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesLoadCase.kt | production, constructor, child scope | 6 |
| S270 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesRatingsCase.kt | production, constructor, child scope | 6 |
| S271 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesSortingCase.kt | production, constructor, child scope | 6 |
| S272 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/helpers/MyMoviesSorter.kt | production, constructor | 6 |
| S273 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistFragment.kt | production, members | 6 |
| S274 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistViewModel.kt | production, constructor | 6 |
| S275 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistFiltersCase.kt | production, constructor, child scope | 6 |
| S276 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistLoadMoviesCase.kt | production, constructor, child scope | 6 |
| S277 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistRatingsCase.kt | production, constructor, child scope | 6 |
| S278 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistSortOrderCase.kt | production, constructor, child scope | 6 |
| S279 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreViewModel.kt | production, constructor | 6 |
| S280 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt | production, members | 6 |
| S281 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkViewModel.kt | production, constructor | 6 |
| S282 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | production, module | 6 |
| S283 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | production, module | 6 |
| S284 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenFragment.kt | production, members | 6 |
| S285 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenViewModel.kt | production, constructor | 6 |
| S286 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenLoadShowsCase.kt | production, constructor, child scope | 6 |
| S287 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenRatingsCase.kt | production, constructor, child scope | 6 |
| S288 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenSortOrderCase.kt | production, constructor, child scope | 6 |
| S289 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenTranslationsCase.kt | production, constructor, child scope | 6 |
| S290 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/helpers/HiddenItemSorter.kt | production, constructor | 6 |
| S291 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsViewModel.kt | production, constructor | 6 |
| S292 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsFragment.kt | production, members | 6 |
| S293 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsViewModel.kt | production, constructor | 6 |
| S294 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsLoadShowsCase.kt | production, constructor, child scope | 6 |
| S295 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsRatingsCase.kt | production, constructor, child scope | 6 |
| S296 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsSortingCase.kt | production, constructor, child scope | 6 |
| S297 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsTranslationsCase.kt | production, constructor, child scope | 6 |
| S298 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersViewModel.kt | production, constructor | 6 |
| S299 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/helpers/MyShowsItemSorter.kt | production, constructor | 6 |
| S300 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistFragment.kt | production, members | 6 |
| S301 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistViewModel.kt | production, constructor | 6 |
| S302 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistFiltersCase.kt | production, constructor, child scope | 6 |
| S303 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistLoadShowsCase.kt | production, constructor, child scope | 6 |
| S304 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistRatingsCase.kt | production, constructor, child scope | 6 |
| S305 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistSortOrderCase.kt | production, constructor, child scope | 6 |
| S306 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistTranslationsCase.kt | production, constructor, child scope | 6 |
| S307 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemFilter.kt | production, constructor | 6 |
| S308 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemSorter.kt | production, constructor | 6 |
| S309 | ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsViewModel.kt | production, constructor | 5 |
| S310 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsCreditsCase.kt | production, constructor, child scope | 5 |
| S311 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsImagesCase.kt | production, constructor, child scope | 5 |
| S312 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsLoadCase.kt | production, constructor, child scope | 5 |
| S313 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsTranslationsCase.kt | production, constructor, child scope | 5 |
| S314 | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | production, module | 5 |
| S315 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryViewModel.kt | production, constructor | 5 |
| S316 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/cases/PersonGalleryImagesCase.kt | production, constructor, child scope | 5 |
| S317 | ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListViewModel.kt | production, constructor | 5 |
| S318 | ui-people/src/main/java/com/michaldrabik/ui_people/list/cases/PeopleListItemsCase.kt | production, constructor, child scope | 5 |
| S319 | ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumViewModel.kt | production, constructor | 8 |
| S320 | ui-premium/src/main/java/com/michaldrabik/ui_premium/di/UiPremiumViewModelModule.kt | production, module | 8 |
| S321 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesFragment.kt | production, members | 7 |
| S322 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesViewModel.kt | production, constructor | 7 |
| S323 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesFutureCase.kt | production, constructor | 7 |
| S324 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesRecentsCase.kt | production, constructor | 7 |
| S325 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarFutureFilter.kt | production, constructor | 7 |
| S326 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarRecentsFilter.kt | production, constructor | 7 |
| S327 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarFutureGrouper.kt | production, constructor | 7 |
| S328 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarRecentsGrouper.kt | production, constructor | 7 |
| S329 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarFutureSorter.kt | production, constructor | 7 |
| S330 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarRecentsSorter.kt | production, constructor | 7 |
| S331 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt | production, module | 7 |
| S332 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | production, module | 7 |
| S333 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/helpers/ProgressMoviesItemsSorter.kt | production, constructor | 7 |
| S334 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainViewModel.kt | production, constructor | 7 |
| S335 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/cases/ProgressMoviesMainCase.kt | production, constructor | 7 |
| S336 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesFragment.kt | production, members | 7 |
| S337 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesViewModel.kt | production, constructor | 7 |
| S338 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesItemsCase.kt | production, constructor | 7 |
| S339 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesPinnedCase.kt | production, constructor, child scope | 7 |
| S340 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesSortCase.kt | production, constructor, child scope | 7 |
| S341 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarFragment.kt | production, members | 7 |
| S342 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarViewModel.kt | production, constructor | 7 |
| S343 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarFutureCase.kt | production, constructor | 7 |
| S344 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarRecentsCase.kt | production, constructor | 7 |
| S345 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/WatchlistAppender.kt | production, constructor | 7 |
| S346 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarFutureFilter.kt | production, constructor | 7 |
| S347 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarRecentsFilter.kt | production, constructor | 7 |
| S348 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarFutureGrouper.kt | production, constructor | 7 |
| S349 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarRecentsGrouper.kt | production, constructor | 7 |
| S350 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | production, module | 7 |
| S351 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | production, module | 7 |
| S352 | ui-progress/src/main/java/com/michaldrabik/ui_progress/helpers/ProgressItemsSorter.kt | production, constructor | 7 |
| S353 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryFragment.kt | production, members | 7 |
| S354 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryViewModel.kt | production, constructor | 7 |
| S355 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/usecases/GetHistoryItemsCase.kt | production, constructor | 7 |
| S356 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/utilities/groupers/HistoryItemsGrouper.kt | production, constructor | 7 |
| S357 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainViewModel.kt | production, constructor | 7 |
| S358 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/cases/ProgressMainEpisodesCase.kt | production, constructor, child scope | 7 |
| S359 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressFragment.kt | production, members | 7 |
| S360 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressViewModel.kt | production, constructor | 7 |
| S361 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressFiltersCase.kt | production, constructor, child scope | 7 |
| S362 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressHeadersCase.kt | production, constructor, child scope | 7 |
| S363 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressItemsCase.kt | production, constructor | 7 |
| S364 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressSortOrderCase.kt | production, constructor, child scope | 7 |
| S365 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchFragment.kt | production, members | 6 |
| S366 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchViewModel.kt | production, constructor | 6 |
| S367 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchFiltersCase.kt | production, constructor, child scope | 6 |
| S368 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchInvalidateItemCase.kt | production, constructor, child scope | 6 |
| S369 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchQueryCase.kt | production, constructor, child scope | 6 |
| S370 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchRecentsCase.kt | production, constructor, child scope | 6 |
| S371 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSortingCase.kt | production, constructor, child scope | 6 |
| S372 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSuggestionsCase.kt | production, constructor, child scope | 6 |
| S373 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchTranslationsCase.kt | production, constructor, child scope | 6 |
| S374 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchAndroidModule.kt | production, module | 6 |
| S375 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchViewModelModule.kt | production, module | 6 |
| S376 | ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsViewModel.kt | production, constructor | 8 |
| S377 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsAndroidModule.kt | production, module | 8 |
| S378 | ui-settings/src/main/java/com/michaldrabik/ui_settings/di/UiSettingsViewModelModule.kt | production, module | 8 |
| S379 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupViewModel.kt | production, constructor | 8 |
| S380 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralViewModel.kt | production, constructor | 8 |
| S381 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralMainCase.kt | production, constructor, child scope | 8 |
| S382 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralStreamingsCase.kt | production, constructor, child scope | 8 |
| S383 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscViewModel.kt | production, constructor | 8 |
| S384 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscCacheCase.kt | production, constructor, child scope | 8 |
| S385 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscUserCase.kt | production, constructor, child scope | 8 |
| S386 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsViewModel.kt | production, constructor | 8 |
| S387 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/cases/SettingsNotificationsMainCase.kt | production, constructor, child scope | 8 |
| S388 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersViewModel.kt | production, constructor | 8 |
| S389 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesViewModel.kt | production, constructor | 8 |
| S390 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/helpers/SettingsSpoilersHelper.kt | production, constructor | 8 |
| S391 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesViewModel.kt | production, constructor | 8 |
| S392 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsViewModel.kt | production, constructor | 8 |
| S393 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktFragment.kt | production, members | 8 |
| S394 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktViewModel.kt | production, constructor | 8 |
| S395 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktCase.kt | production, constructor, child scope | 8 |
| S396 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktMainCase.kt | production, constructor, child scope | 8 |
| S397 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsViewModel.kt | production, constructor | 8 |
| S398 | ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/cases/SettingsWidgetsMainCase.kt | production, constructor, child scope | 8 |
| S399 | ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsViewModel.kt | production, constructor | 5 |
| S400 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsHiddenCase.kt | production, constructor, child scope | 5 |
| S401 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsListsCase.kt | production, constructor, child scope | 5 |
| S402 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMainCase.kt | production, constructor, child scope | 5 |
| S403 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMyShowsCase.kt | production, constructor, child scope | 5 |
| S404 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsTranslationCase.kt | production, constructor, child scope | 5 |
| S405 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsWatchlistCase.kt | production, constructor, child scope | 5 |
| S406 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowAndroidModule.kt | production, module | 5 |
| S407 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | production, module | 5 |
| S408 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesViewModel.kt | production, constructor | 5 |
| S409 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesAnnouncementsCase.kt | production, constructor, child scope | 5 |
| S410 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesLoadShowCase.kt | production, constructor, child scope | 5 |
| S411 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesMarkWatchedCase.kt | production, constructor, child scope | 5 |
| S412 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesRatingCase.kt | production, constructor, child scope | 5 |
| S413 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetEpisodeWatchedCase.kt | production, constructor, child scope | 5 |
| S414 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetSeasonWatchedCase.kt | production, constructor, child scope | 5 |
| S415 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesTranslationCase.kt | production, constructor, child scope | 5 |
| S416 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeViewModel.kt | production, constructor | 5 |
| S417 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsNextEpisodeCase.kt | production, constructor, child scope | 5 |
| S418 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsTranslationCase.kt | production, constructor, child scope | 5 |
| S419 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsWatchedCase.kt | production, constructor, child scope | 5 |
| S420 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleViewModel.kt | production, constructor | 5 |
| S421 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/cases/ShowDetailsPeopleCase.kt | production, constructor, child scope | 5 |
| S422 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsViewModel.kt | production, constructor | 5 |
| S423 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingCase.kt | production, constructor, child scope | 5 |
| S424 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingSpoilersCase.kt | production, constructor, child scope | 5 |
| S425 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedViewModel.kt | production, constructor | 5 |
| S426 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/cases/ShowDetailsRelatedCase.kt | production, constructor, child scope | 5 |
| S427 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsFragment.kt | production, members | 5 |
| S428 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsViewModel.kt | production, constructor | 5 |
| S429 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsLoadSeasonsCase.kt | production, constructor, child scope | 5 |
| S430 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsQuickProgressCase.kt | production, constructor, child scope | 5 |
| S431 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsWatchedSeasonCase.kt | production, constructor, child scope | 5 |
| S432 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/helpers/SeasonsCache.kt | production, constructor | 5 |
| S433 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsViewModel.kt | production, constructor | 5 |
| S434 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/cases/ShowDetailsStreamingCase.kt | production, constructor, child scope | 5 |
| S435 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesViewModel.kt | production, constructor | 7 |
| S436 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/cases/StatisticsMoviesLoadRatingsCase.kt | production, constructor, child scope | 7 |
| S437 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/di/UiStatisticsMoviesViewModelModule.kt | production, module | 7 |
| S438 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsViewModel.kt | production, constructor | 7 |
| S439 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/cases/StatisticsLoadRatingsCase.kt | production, constructor, child scope | 7 |
| S440 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/di/UiStatisticsViewModelModule.kt | production, module | 7 |
| S441 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncFragment.kt | production, members | 8 |
| S442 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt | production, constructor | 8 |
| S443 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncAndroidModule.kt | production, module | 8 |
| S444 | ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/di/UiTraktSyncViewModelModule.kt | production, module | 8 |
| S445 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/BaseWidgetProvider.kt | production, members | 9 |
| S446 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetService.kt | production, members | 9 |
| S447 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetService.kt | production, members | 9 |
| S448 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/di/UiWidgetsAndroidModule.kt | production, module | 9 |
| S449 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetEpisodeCheckService.kt | production, members | 9 |
| S450 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetService.kt | production, members | 9 |
| S451 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetCheckService.kt | production, members | 9 |
| S452 | ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetService.kt | production, members | 9 |

## Phase 3 implementation checkpoint — accepted

Native conversion covers data-local/data-remote/repository constructors, thirteen core/app provider containers and two aliases; common dispatcher bindings were already native. Dagger runtime/compiler declarations are removed from all four core modules; only data-local retains KSP for Room. Pinned toolchain unchanged. App/features remain intentionally mixed; root/bootstrap, Class/Provider registries, child scope and lifecycle hooks remain unchanged. Shared preference javax Named keys and common legacy annotation definitions remain under T04, with explicit javax.inject dependency visibility. Native network qualifiers convert together. Clean core rebuild/full gate and fifteen production device tests passed; no whole-project removal claim. User reports all manual validation complete and explicitly approves Phase 3 (PLAN A03); Phase 4 remains unauthorized. [Report](../phase-3/report.md), [verification](../phase-3/automated-verification.md).

## Phase 4 checkpoint — accepted

Shared ui-base non-worker infrastructure and Discover are now native: twelve ViewModel contributions, twenty-one ViewModelScope cases, eighteen AppScope infrastructure classes and one native Android contribution/member field. Existing ViewModelComponent adds native ViewModelScope while retaining legacy ViewModelScoped on the same owner; no scope-definition or registry API change. Native/legacy Class/Provider keys remain one map under the existing app option. ui-base retains Dagger processing for three legacy workers; ui-discover removes its direct Dagger/compiler/KSP integration. Original provider bodies, unscoped ImageTypeProvider and before-super network-sheet hook are unchanged. [Original-target reconciliation](../phase-4/evidence/target-reconciliation.md), [verification](../phase-4/automated-verification.md), [manual checklist](../phase-4/manual-validation.md). User manual validation complete and Phase 4 explicitly accepted (PLAN A04). [Missing posters](../follow-ups/missing-posters/report.md) remain unresolved; investigation deferred outside migration scope. Phase 5 remains unauthorized.

## Phase 5 checkpoint — accepted

Comments/people/gallery/episodes/movie/show DI is now native; streamings removes unused legacy build integration only. All 83 original source targets and 23 contribution keys reconciled; 22 ViewModels, 52 native child cases, application-owned SeasonsCache and seasons member injection retain original owner/demand/hooks. No graph, shared annotation or map API change. Seven modules remove direct Dagger compiler/runtime and redundant local KSP declarations; five newly apply pinned Metro, ui-show drops local includeDagger, global KSP and Room remain unchanged. Source bodies/unscoped status preserved. [Target reconciliation](../phase-5/evidence/target-reconciliation.md), [verification](../phase-5/automated-verification.md), [manual checklist](../phase-5/manual-validation.md). All seven manual routes passed, user-reported; Phase 5 explicitly accepted (PLAN A05). Phase 6 explicitly withheld; poster/Search/StrictMode findings and deferrals retained.

## Phase 6 checkpoint — accepted

All 92 original stable Phase 6 source IDs reconcile two ways with current native replacements; zero missing/extra. Twenty ViewModels, forty-two child cases, seven AppScope helpers, ten containers, twelve providers, eleven Android registrations/twelve fields; all 31 contribution keys preserved. Five Gradle files and one focused new test supplement source targets. Original 79/33 key-set test unchanged and passed. Detailed per-target roles remain in the phase reconciliation rather than rewriting baseline inventory.

[Reconciliation](../phase-6/evidence/target-reconciliation.md), [report](../phase-6/report.md), [automated verification](../phase-6/automated-verification.md), [completed manual checklist](../phase-6/manual-validation.md). Clean/full gates, 23 device tests and representative installed browsing smoke passed; all seven manual routes passed, user-reported; Phase 6 explicitly accepted (PLAN A06/P6). Historical Search crash/poster deferrals and StrictMode limits retained. Phase 7 not authorized.

## Phase 7 checkpoint — accepted

All 50 original Phase 7 stable source IDs reconcile two ways, no missing/extra: thirty-nine constructors, eight child cases, nineteen application bindings, nine ViewModel aliases, six containers and five member targets/fields. Fourteen exact keys (nine ViewModels/five Android) retained; unchanged whole-map tests still pass. Four Gradle scripts and one new test supplement this table.

[Target reconciliation](../phase-7/evidence/target-reconciliation.md), [report](../phase-7/report.md), [verification](../phase-7/automated-verification.md), [completed manual checklist](../phase-7/manual-validation.md). Clean/full gates, 26 device tests, scoped audits and installed Progress/Calendar/Statistics smoke passed. All seven manual routes passed, user-reported; Phase 7 explicitly accepted (PLAN A07/P7); Phase 8 not authorized. Historical findings/deferrals and verification limits preserved.

## Phase 8 checkpoint — accepted

All 71 Phase 8 stable source targets reconciled independently; 75 initial source matches minus four intentionally retained shared contract files. Fifty normal/four assisted constructors, four handwritten factories, sixteen child cases, three application bindings, sixteen VM/two backup aliases, eleven containers, twenty-one keys and eleven member fields. Six Gradle files and new focused test supplement mapping; all 77 readbacks match planned transformations. Root/child/map APIs/widgets unchanged.

[Original reconciliation](../phase-8/evidence/target-reconciliation.md), [report](../phase-8/report.md), [verification](../phase-8/automated-verification.md), [completed checklist](../phase-8/manual-validation.md). Clean/full gates, 29 device tests, scoped audits and installed settings/premium/backup cancellation smoke passed. All eight manual routes complete, user-reported; Phase 8 explicitly accepted (PLAN A08/P8); Phase 9 not authorized. Historical findings/deferrals and limits retained.

## Phase 9 checkpoint — accepted

All eight stable Phase 9 targets S445–S452 reconciled; fourteen declarations represent seventeen concrete field responsibilities, ten unchanged registry contributions. One widget build script and one new three-test class supplement the mapping. Nine source/build readbacks match intended transformations. Whole 33 Android/79 ViewModel map tests pass unchanged.

[Reconciliation](../phase-9/evidence/target-reconciliation.md), [report](../phase-9/report.md), [verification](../phase-9/automated-verification.md), [passed manual routes](../phase-9/manual-validation.md). Clean/full/unit/lint/R8/install gates, 32 device tests and scoped audits passed. Installed launch/background receiver smoke passed; no Showly launcher widgets were bound during automated smoke. Subsequently all eight manual routes passed, user-reported, including actual launcher widget creation/rendering/updates/interactions/background operation; Phase 9 explicitly accepted (PLAN A09/P9). Review patch removed after acceptance-time reverse-check passed. [Watchlist inclusion observation](../follow-ups/watchlist-widget-inclusion/report.md) unresolved, baseline attribution unknown, investigation deferred/non-blocking. Historical findings/limits preserved. Stop; Phase 10 not authorized.

## Phase 10 checkpoint — accepted

All 452 original source IDs independently reconciled; same 79/33 exact registry sets, 139 child cases, 356 constructor files, 54 containers and 44 declared member fields (47 concrete responsibilities). S028 obsolete scope intentionally removed in favor of existing native ViewModelScope. Original direct App and four assisted routes retained. New tokens/facade/test support classified; no missing/unintended registry bindings.

[Reconciliation](../phase-10/evidence/target-reconciliation.md), [report](../phase-10/report.md), [verification](../phase-10/automated-verification.md), [passed manual checklist](../phase-10/manual-validation.md). Full gate, 32 device tests, removal audits and installed detail/Back smoke passed. All nine manual routes passed, user-reported; completion accepted in PLAN A10/P10. Search crash, missing posters, watchlist inclusion and all diagnostic/signing/runtime limitations preserved. All ten phases complete within accepted scope/limits; [overall final report](../final-report.md) generated after A10. No next experiment authorized.

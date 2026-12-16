# Phase 3 registration audit

Snapshot: committed production code at 61bf75a21651be78c743eda90bf7783c48c6ebf6. The only subsequent Kotlin edit is the focused Android test in AppGraphTest.kt.

Method: reread all 336 Kotlin files named by the original [import inventory](../phase-1/baseline-hilt-imports.txt), plus the 35 added Dagger modules (22 ViewModel modules, 11 Android injector modules, 2 public module facades). Extract original HiltViewModel file identities, map current package/class declarations, and compare them with ClassKey contributions and component module lists. This is a source consistency check, not runtime coverage or an additional executable test suite.

## Results

- Original ViewModels: 79; current ViewModel keys: 79. No missing, extra or duplicate keys.
- All 22 ViewModel modules are explicitly included in ViewModelComponent.
- Android injector keys: 29. All 25 direct member-injection consumers in the original Hilt file set have entries, plus four concrete widget providers inheriting the settings field.
- All 11 Android injector modules are included in AppComponent.
- All 17 original InstallIn modules are assembled, including CommonBindingModule and BackupBindingModule through their public facades.
- All 139 ViewModelScoped files remain scoped through the project-owned annotation; all 13 ApplicationContext consumers use the project qualifier.
- Reviewed MainActivity before-super injection, the 18 field-bearing Fragment/sheet attach paths, six service onCreate paths, widget receiver before-dispatch injection, shared base default factories and per-ViewModel child creation.
- Fresh Kotlin/KTS/TOML/properties/XML searches found no active Hilt imports, annotations, dependencies or plugin declarations. No project AGENTS.md found. Generated/IDE-excluded paths remain outside direct source inspection.
- Four original workers differ only by removed Hilt import/annotation and added nested AssistedFactory. Their names, constructors' invocation parameters, scheduling constants, input keys, work policies and doWork bodies are unchanged.
- No temporary adapter or alternate production root was found. The new test's attached-but-not-created Application is an isolated fixture; it neither replaces nor installs a second running production graph.
- No production Kotlin/build/manifest change was required by this review.

## ViewModel keys

- com.michaldrabik.showly2.ui.main.MainViewModel
- com.michaldrabik.ui_backup.features.export.BackupExportViewModel
- com.michaldrabik.ui_backup.features.import_.BackupImportViewModel
- com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel
- com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel
- com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel
- com.michaldrabik.ui_base.common.sheets.links.LinksViewModel
- com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel
- com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel
- com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel
- com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel
- com.michaldrabik.ui_comments.fragment.CommentsViewModel
- com.michaldrabik.ui_comments.post.PostCommentViewModel
- com.michaldrabik.ui_discover.DiscoverViewModel
- com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel
- com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel
- com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel
- com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel
- com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel
- com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel
- com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel
- com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel
- com.michaldrabik.ui_lists.create.CreateListViewModel
- com.michaldrabik.ui_lists.details.ListDetailsViewModel
- com.michaldrabik.ui_lists.lists.ListsViewModel
- com.michaldrabik.ui_lists.manage.ManageListsViewModel
- com.michaldrabik.ui_movie.MovieDetailsViewModel
- com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel
- com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel
- com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel
- com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel
- com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel
- com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel
- com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel
- com.michaldrabik.ui_my_movies.hidden.HiddenViewModel
- com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel
- com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel
- com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel
- com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel
- com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel
- com.michaldrabik.ui_my_shows.hidden.HiddenViewModel
- com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel
- com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel
- com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel
- com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel
- com.michaldrabik.ui_people.details.PersonDetailsViewModel
- com.michaldrabik.ui_people.gallery.PersonGalleryViewModel
- com.michaldrabik.ui_people.list.PeopleListViewModel
- com.michaldrabik.ui_premium.PremiumViewModel
- com.michaldrabik.ui_progress.calendar.CalendarViewModel
- com.michaldrabik.ui_progress.history.HistoryViewModel
- com.michaldrabik.ui_progress.main.ProgressMainViewModel
- com.michaldrabik.ui_progress.progress.ProgressViewModel
- com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel
- com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel
- com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel
- com.michaldrabik.ui_search.SearchViewModel
- com.michaldrabik.ui_settings.SettingsViewModel
- com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel
- com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel
- com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel
- com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel
- com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel
- com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel
- com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel
- com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel
- com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel
- com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel
- com.michaldrabik.ui_show.ShowDetailsViewModel
- com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel
- com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel
- com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel
- com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel
- com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel
- com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel
- com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel
- com.michaldrabik.ui_statistics.StatisticsViewModel
- com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel
- com.michaldrabik.ui_trakt_sync.TraktSyncViewModel

## Android injector keys

- com.michaldrabik.showly2.ui.main.MainActivity
- com.michaldrabik.ui_lists.details.ListDetailsFragment
- com.michaldrabik.ui_lists.lists.ListsFragment
- com.michaldrabik.ui_lists.manage.ManageListsBottomSheet
- com.michaldrabik.ui_my_movies.hidden.HiddenFragment
- com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment
- com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment
- com.michaldrabik.ui_my_shows.hidden.HiddenFragment
- com.michaldrabik.ui_my_shows.myshows.MyShowsFragment
- com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment
- com.michaldrabik.ui_progress.calendar.CalendarFragment
- com.michaldrabik.ui_progress.history.HistoryFragment
- com.michaldrabik.ui_progress.progress.ProgressFragment
- com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment
- com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment
- com.michaldrabik.ui_search.SearchFragment
- com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment
- com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment
- com.michaldrabik.ui_trakt_sync.TraktSyncFragment
- com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider
- com.michaldrabik.ui_widgets.calendar.CalendarWidgetService
- com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider
- com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService
- com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService
- com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider
- com.michaldrabik.ui_widgets.progress.ProgressWidgetService
- com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService
- com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider
- com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService

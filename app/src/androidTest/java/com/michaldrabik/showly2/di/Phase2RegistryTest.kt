package com.michaldrabik.showly2.di

import androidx.lifecycle.SavedStateHandle
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import org.junit.Assert.assertEquals
import org.junit.Test

/** Exact original responsibility sets from the approved pre-cutover inventory; never resolve creators. */
class Phase2RegistryTest {
  @Test
  fun nativeGraphsRetainEveryOriginalRegistrationWithoutExtraKeys() {
    val app = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App
    assertEquals(expectedAndroid, app.appComponent.androidInjectors().keys.map { it.java.name }.toSet())
    val child = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    assertEquals(expectedViewModels, child.viewModels().keys.map { it.java.name }.toSet())
  }

  @Test
  fun widgetReceiveHookInjectsInheritedFieldWithoutPriorInjection() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val app = instrumentation.targetContext.applicationContext as App
    instrumentation.runOnMainSync {
      val widgets = listOf(
        com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider(),
        com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider(),
        com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider(),
        com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider(),
      )
      val field = com.michaldrabik.ui_widgets.BaseWidgetProvider::class.java
        .getDeclaredField("settingsRepository")
      widgets.forEach { widget ->
        org.junit.Assert.assertNull(field.get(widget))
        // Exercise the production receive hook; unknown action avoids updating user widgets/data.
        widget.onReceive(app, android.content.Intent("com.michaldrabik.showly2.DI_INJECTION_PROBE"))
        org.junit.Assert.assertSame(app.settingsRepository, field.get(widget))
      }
      // This checks hook/inheritance integration, not real launcher broadcast/service execution.
    }
  }

  private val expectedAndroid = setOf(
    "com.michaldrabik.showly2.ui.main.MainActivity",
    "com.michaldrabik.ui_backup.features.export.BackupExportFragment",
    "com.michaldrabik.ui_backup.features.import_.BackupImportFragment",
    "com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet",
    "com.michaldrabik.ui_lists.details.ListDetailsFragment",
    "com.michaldrabik.ui_lists.lists.ListsFragment",
    "com.michaldrabik.ui_lists.manage.ManageListsBottomSheet",
    "com.michaldrabik.ui_my_movies.hidden.HiddenFragment",
    "com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment",
    "com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment",
    "com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet",
    "com.michaldrabik.ui_my_shows.hidden.HiddenFragment",
    "com.michaldrabik.ui_my_shows.myshows.MyShowsFragment",
    "com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment",
    "com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment",
    "com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment",
    "com.michaldrabik.ui_progress.calendar.CalendarFragment",
    "com.michaldrabik.ui_progress.history.HistoryFragment",
    "com.michaldrabik.ui_progress.progress.ProgressFragment",
    "com.michaldrabik.ui_search.SearchFragment",
    "com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment",
    "com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment",
    "com.michaldrabik.ui_trakt_sync.TraktSyncFragment",
    "com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider",
    "com.michaldrabik.ui_widgets.calendar.CalendarWidgetService",
    "com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider",
    "com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService",
    "com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService",
    "com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider",
    "com.michaldrabik.ui_widgets.progress.ProgressWidgetService",
    "com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService",
    "com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider",
    "com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService",
  )

  private val expectedViewModels = setOf(
    "com.michaldrabik.showly2.ui.main.MainViewModel",
    "com.michaldrabik.ui_backup.features.export.BackupExportViewModel",
    "com.michaldrabik.ui_backup.features.import_.BackupImportViewModel",
    "com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel",
    "com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel",
    "com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel",
    "com.michaldrabik.ui_base.common.sheets.links.LinksViewModel",
    "com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel",
    "com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel",
    "com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel",
    "com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel",
    "com.michaldrabik.ui_comments.fragment.CommentsViewModel",
    "com.michaldrabik.ui_comments.post.PostCommentViewModel",
    "com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel",
    "com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel",
    "com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel",
    "com.michaldrabik.ui_discover.DiscoverViewModel",
    "com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel",
    "com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel",
    "com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel",
    "com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel",
    "com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel",
    "com.michaldrabik.ui_lists.create.CreateListViewModel",
    "com.michaldrabik.ui_lists.details.ListDetailsViewModel",
    "com.michaldrabik.ui_lists.lists.ListsViewModel",
    "com.michaldrabik.ui_lists.manage.ManageListsViewModel",
    "com.michaldrabik.ui_movie.MovieDetailsViewModel",
    "com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel",
    "com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel",
    "com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel",
    "com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel",
    "com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel",
    "com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel",
    "com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel",
    "com.michaldrabik.ui_my_movies.hidden.HiddenViewModel",
    "com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel",
    "com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel",
    "com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel",
    "com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel",
    "com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel",
    "com.michaldrabik.ui_my_shows.hidden.HiddenViewModel",
    "com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel",
    "com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel",
    "com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel",
    "com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel",
    "com.michaldrabik.ui_people.details.PersonDetailsViewModel",
    "com.michaldrabik.ui_people.gallery.PersonGalleryViewModel",
    "com.michaldrabik.ui_people.list.PeopleListViewModel",
    "com.michaldrabik.ui_premium.PremiumViewModel",
    "com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel",
    "com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel",
    "com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel",
    "com.michaldrabik.ui_progress.calendar.CalendarViewModel",
    "com.michaldrabik.ui_progress.history.HistoryViewModel",
    "com.michaldrabik.ui_progress.main.ProgressMainViewModel",
    "com.michaldrabik.ui_progress.progress.ProgressViewModel",
    "com.michaldrabik.ui_search.SearchViewModel",
    "com.michaldrabik.ui_settings.SettingsViewModel",
    "com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel",
    "com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel",
    "com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel",
    "com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel",
    "com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel",
    "com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel",
    "com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel",
    "com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel",
    "com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel",
    "com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel",
    "com.michaldrabik.ui_show.ShowDetailsViewModel",
    "com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel",
    "com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel",
    "com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel",
    "com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel",
    "com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel",
    "com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel",
    "com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel",
    "com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel",
    "com.michaldrabik.ui_statistics.StatisticsViewModel",
    "com.michaldrabik.ui_trakt_sync.TraktSyncViewModel",
  )
}

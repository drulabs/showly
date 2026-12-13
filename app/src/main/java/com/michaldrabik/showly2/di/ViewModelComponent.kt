package com.michaldrabik.showly2.di

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.michaldrabik.common.di.ViewModelScoped
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides
import javax.inject.Provider

@ViewModelScoped
@GraphExtension(
  scope = ViewModelScope::class,
  bindingContainers = [
    com.michaldrabik.showly2.di.AppViewModelModule::class,
    com.michaldrabik.ui_backup.di.UiBackupViewModelModule::class,
    com.michaldrabik.ui_base.di.UiBaseViewModelModule::class,
    com.michaldrabik.ui_comments.di.UiCommentsViewModelModule::class,
    com.michaldrabik.ui_discover_movies.di.UiDiscoverMoviesViewModelModule::class,
    com.michaldrabik.ui_discover.di.UiDiscoverViewModelModule::class,
    com.michaldrabik.ui_episodes.di.UiEpisodesViewModelModule::class,
    com.michaldrabik.ui_gallery.di.UiGalleryViewModelModule::class,
    com.michaldrabik.ui_lists.di.UiListsViewModelModule::class,
    com.michaldrabik.ui_movie.di.UiMovieViewModelModule::class,
    com.michaldrabik.ui_my_movies.di.UiMyMoviesViewModelModule::class,
    com.michaldrabik.ui_my_shows.di.UiMyShowsViewModelModule::class,
    com.michaldrabik.ui_people.di.UiPeopleViewModelModule::class,
    com.michaldrabik.ui_premium.di.UiPremiumViewModelModule::class,
    com.michaldrabik.ui_progress_movies.di.UiProgressMoviesViewModelModule::class,
    com.michaldrabik.ui_progress.di.UiProgressViewModelModule::class,
    com.michaldrabik.ui_search.di.UiSearchViewModelModule::class,
    com.michaldrabik.ui_settings.di.UiSettingsViewModelModule::class,
    com.michaldrabik.ui_show.di.UiShowViewModelModule::class,
    com.michaldrabik.ui_statistics_movies.di.UiStatisticsMoviesViewModelModule::class,
    com.michaldrabik.ui_statistics.di.UiStatisticsViewModelModule::class,
    com.michaldrabik.ui_trakt_sync.di.UiTraktSyncViewModelModule::class,
  ],
)
interface ViewModelComponent {

  fun viewModels(): Map<Class<*>, @JvmSuppressWildcards Provider<ViewModel>>

  @GraphExtension.Factory
  interface Factory {
    fun create(@Provides savedStateHandle: SavedStateHandle): ViewModelComponent
  }
}

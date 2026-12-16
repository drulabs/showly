package com.michaldrabik.ui_discover_movies.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiDiscoverMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel::class)
  internal abstract val com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel::class)
  internal abstract val com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel.bind2: ViewModel
}

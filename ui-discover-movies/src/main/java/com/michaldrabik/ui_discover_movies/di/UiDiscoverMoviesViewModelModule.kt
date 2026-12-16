package com.michaldrabik.ui_discover_movies.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiDiscoverMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_discover_movies.DiscoverMoviesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_discover_movies.filters.feed.DiscoverMoviesFiltersFeedViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_discover_movies.filters.genres.DiscoverMoviesFiltersGenresViewModel,
  ): ViewModel
}

package com.michaldrabik.ui_my_movies.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiMyMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.hidden.HiddenViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_my_movies.hidden.HiddenViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel,
  ): ViewModel
}

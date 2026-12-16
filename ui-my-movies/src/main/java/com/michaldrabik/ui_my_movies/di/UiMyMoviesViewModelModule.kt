package com.michaldrabik.ui_my_movies.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiMyMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel::class)
  internal abstract val com.michaldrabik.ui_my_movies.filters.genre.CollectionFiltersGenreViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.hidden.HiddenViewModel::class)
  internal abstract val com.michaldrabik.ui_my_movies.hidden.HiddenViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_my_movies.main.FollowedMoviesViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel::class)
  internal abstract val com.michaldrabik.ui_my_movies.watchlist.WatchlistViewModel.bind4: ViewModel
}

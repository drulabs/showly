package com.michaldrabik.ui_my_shows.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiMyShowsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.hidden.HiddenViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_my_shows.hidden.HiddenViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel::class)
  internal abstract fun bind5(
    viewModel: com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel::class)
  internal abstract fun bind6(
    viewModel: com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel,
  ): ViewModel
}

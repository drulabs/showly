package com.michaldrabik.ui_my_shows.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiMyShowsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.common.filters.genre.CollectionFiltersGenreViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.hidden.HiddenViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.hidden.HiddenViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.main.FollowedShowsViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel.bind4: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.myshows.filters.MyShowsFiltersViewModel.bind5: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel::class)
  internal abstract val com.michaldrabik.ui_my_shows.watchlist.WatchlistViewModel.bind6: ViewModel
}

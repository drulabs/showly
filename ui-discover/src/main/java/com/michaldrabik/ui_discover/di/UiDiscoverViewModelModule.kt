package com.michaldrabik.ui_discover.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiDiscoverViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.DiscoverViewModel::class)
  internal abstract val com.michaldrabik.ui_discover.DiscoverViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel::class)
  internal abstract val com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel::class)
  internal abstract val com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel::class)
  internal abstract val com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel.bind3: ViewModel
}

package com.michaldrabik.ui_discover.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiDiscoverViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.DiscoverViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_discover.DiscoverViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_discover.filters.feed.DiscoverFiltersFeedViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_discover.filters.genres.DiscoverFiltersGenresViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel,
  ): ViewModel
}

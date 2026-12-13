package com.michaldrabik.ui_discover.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object UiDiscoverAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet) }
}

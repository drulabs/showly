package com.michaldrabik.ui_my_shows.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object UiMyShowsAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet::class)
  internal fun provideNetworkFilters(
    injector: MembersInjector<com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target ->
      injector.injectMembers(target as com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet)
    }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.hidden.HiddenFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_my_shows.hidden.HiddenFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_shows.hidden.HiddenFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.myshows.MyShowsFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_my_shows.myshows.MyShowsFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_shows.myshows.MyShowsFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment::class)
  internal fun provide2(
    injector: MembersInjector<com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment) }
}

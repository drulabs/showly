package com.michaldrabik.ui_my_movies.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiMyMoviesAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.hidden.HiddenFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_my_movies.hidden.HiddenFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_movies.hidden.HiddenFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment::class)
  internal fun provide2(
    injector: MembersInjector<com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment) }
}

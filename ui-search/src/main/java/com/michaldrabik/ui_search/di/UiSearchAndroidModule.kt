package com.michaldrabik.ui_search.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object UiSearchAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_search.SearchFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_search.SearchFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_search.SearchFragment) }
}

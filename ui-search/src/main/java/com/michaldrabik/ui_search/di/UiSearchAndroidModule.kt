package com.michaldrabik.ui_search.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiSearchAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_search.SearchFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_search.SearchFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_search.SearchFragment) }
}

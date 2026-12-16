package com.michaldrabik.ui_show.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiShowAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment) }
}

package com.michaldrabik.ui_lists.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiListsAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.details.ListDetailsFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_lists.details.ListDetailsFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_lists.details.ListDetailsFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.lists.ListsFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_lists.lists.ListsFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_lists.lists.ListsFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.manage.ManageListsBottomSheet::class)
  internal fun provide2(
    injector: MembersInjector<com.michaldrabik.ui_lists.manage.ManageListsBottomSheet>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_lists.manage.ManageListsBottomSheet) }
}

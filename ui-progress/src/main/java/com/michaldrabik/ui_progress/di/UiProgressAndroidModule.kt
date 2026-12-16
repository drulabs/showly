package com.michaldrabik.ui_progress.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiProgressAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.calendar.CalendarFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_progress.calendar.CalendarFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_progress.calendar.CalendarFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.history.HistoryFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_progress.history.HistoryFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_progress.history.HistoryFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.progress.ProgressFragment::class)
  internal fun provide2(
    injector: MembersInjector<com.michaldrabik.ui_progress.progress.ProgressFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_progress.progress.ProgressFragment) }
}

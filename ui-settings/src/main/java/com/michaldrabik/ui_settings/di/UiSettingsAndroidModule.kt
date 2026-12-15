package com.michaldrabik.ui_settings.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiSettingsAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment) }
}

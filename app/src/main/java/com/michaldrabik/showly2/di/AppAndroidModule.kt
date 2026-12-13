package com.michaldrabik.showly2.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object AppAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.showly2.ui.main.MainActivity::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.showly2.ui.main.MainActivity>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.showly2.ui.main.MainActivity) }
}

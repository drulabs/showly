package com.michaldrabik.data_remote.di.module

import android.content.Context
import android.content.SharedPreferences
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object PreferencesModule {

  @Provides
  @SingleIn(AppScope::class)
  @Named("networkPreferences")
  fun providesNetworkPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_NETWORK",
      Context.MODE_PRIVATE,
    )
}

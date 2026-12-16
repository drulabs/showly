package com.michaldrabik.data_remote.di.module

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import com.michaldrabik.common.di.ApplicationContext
import javax.inject.Named
import javax.inject.Singleton

@Module
object PreferencesModule {

  @Provides
  @Singleton
  @Named("networkPreferences")
  fun providesNetworkPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_NETWORK",
      Context.MODE_PRIVATE,
    )
}

package com.michaldrabik.showly2.di.module

import android.content.Context
import android.content.SharedPreferences
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
class PreferencesModule {

  @Provides
  @SingleIn(AppScope::class)
  @Named("tipsPreferences")
  fun providesTutorialsPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_TUTORIALS",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("watchlistPreferences")
  fun providesProgressShowsPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_WATCHLIST",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("progressOnHoldPreferences")
  fun providesProgressShowsOnHoldPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_PROGRESS_SHOWS_ON_HOLD",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("progressMoviesPreferences")
  fun providesProgressMoviesPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_PROGRESS_MOVIES",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("miscPreferences")
  fun providesMiscPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_MISC",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("spoilersPreferences")
  fun providesSpoilersPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_SPOILERS",
      Context.MODE_PRIVATE,
    )

  @Provides
  @SingleIn(AppScope::class)
  @Named("syncPreferences")
  fun providesSyncPreferences(
    @ApplicationContext context: Context,
  ): SharedPreferences =
    context.applicationContext.getSharedPreferences(
      "PREFERENCES_SYNC",
      Context.MODE_PRIVATE,
    )
}

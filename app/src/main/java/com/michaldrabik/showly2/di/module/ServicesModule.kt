package com.michaldrabik.showly2.di.module

import android.content.Context
import android.net.ConnectivityManager
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
class ServicesModule {

  @Provides
  @SingleIn(AppScope::class)
  fun providesConnectivityManager(
    @ApplicationContext context: Context,
  ): ConnectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
}

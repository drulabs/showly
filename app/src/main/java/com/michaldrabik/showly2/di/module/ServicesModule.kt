package com.michaldrabik.showly2.di.module

import android.content.Context
import android.net.ConnectivityManager
import dagger.Module
import dagger.Provides
import com.michaldrabik.common.di.ApplicationContext
import javax.inject.Singleton

@Module
class ServicesModule {

  @Provides
  @Singleton
  fun providesConnectivityManager(
    @ApplicationContext context: Context,
  ): ConnectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
}

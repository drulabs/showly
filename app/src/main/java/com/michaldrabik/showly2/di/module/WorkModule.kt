package com.michaldrabik.showly2.di.module

import android.content.Context
import androidx.work.WorkManager
import dagger.Module
import dagger.Provides
import com.michaldrabik.common.di.ApplicationContext
import javax.inject.Singleton

@Module
class WorkModule {

  @Provides
  @Singleton
  fun providesWorkManager(
    @ApplicationContext context: Context,
  ): WorkManager = WorkManager.getInstance(context)
}

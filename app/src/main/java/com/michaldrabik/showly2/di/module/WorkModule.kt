package com.michaldrabik.showly2.di.module

import android.content.Context
import androidx.work.WorkManager
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
class WorkModule {

  @Provides
  @SingleIn(AppScope::class)
  fun providesWorkManager(
    @ApplicationContext context: Context,
  ): WorkManager = WorkManager.getInstance(context)
}

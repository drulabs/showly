package com.michaldrabik.ui_widgets.progress_movies

import android.content.Intent
import android.widget.RemoteViewsService
import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_progress_movies.progress.cases.ProgressMoviesItemsCase
import dev.zacsweers.metro.Inject

class ProgressMoviesWidgetService : RemoteViewsService() {

  override fun onCreate() {
    (application as com.michaldrabik.ui_base.di.AndroidGraphOwner).injectAndroid(this)
    super.onCreate()
  }

  @Inject lateinit var progressLoadItemsCase: ProgressMoviesItemsCase
  @Inject lateinit var settingsRepository: SettingsRepository

  override fun onGetViewFactory(intent: Intent?) =
    ProgressMoviesWidgetViewsFactory(
      applicationContext,
      progressLoadItemsCase,
      settingsRepository,
    )
}

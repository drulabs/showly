package com.michaldrabik.ui_widgets.progress

import android.content.Intent
import android.widget.RemoteViewsService
import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_progress.progress.cases.ProgressItemsCase
import dev.zacsweers.metro.Inject

class ProgressWidgetService : RemoteViewsService() {

  override fun onCreate() {
    (application as com.michaldrabik.ui_base.di.AndroidGraphOwner).injectAndroid(this)
    super.onCreate()
  }

  @Inject lateinit var progressItemsCase: ProgressItemsCase
  @Inject lateinit var settingsRepository: SettingsRepository

  override fun onGetViewFactory(intent: Intent?) =
    ProgressWidgetViewsFactory(
      applicationContext,
      progressItemsCase,
      settingsRepository,
    )
}

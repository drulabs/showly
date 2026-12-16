package com.michaldrabik.ui_widgets.calendar

import android.appwidget.AppWidgetManager
import android.content.Intent
import android.widget.RemoteViewsService
import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_progress.calendar.cases.items.CalendarFutureCase
import com.michaldrabik.ui_progress.calendar.cases.items.CalendarRecentsCase
import dev.zacsweers.metro.Inject

class CalendarWidgetService : RemoteViewsService() {

  override fun onCreate() {
    (application as com.michaldrabik.ui_base.di.AndroidGraphOwner).injectAndroid(this)
    super.onCreate()
  }

  @Inject lateinit var calendarFutureCase: CalendarFutureCase
  @Inject lateinit var calendarRecentsCase: CalendarRecentsCase
  @Inject lateinit var settingsRepository: SettingsRepository

  override fun onGetViewFactory(intent: Intent?): CalendarWidgetViewsFactory {
    val widgetId = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID) ?: 0
    return CalendarWidgetViewsFactory(
      widgetId,
      applicationContext,
      calendarFutureCase,
      calendarRecentsCase,
      settingsRepository,
    )
  }
}

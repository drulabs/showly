package com.michaldrabik.showly2.di

import android.content.Intent
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class Phase7ProgressGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun allEightNativeChildCasesCacheAndIsolateAcrossChildren() = onMain {
    val first = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val other = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    try {
      mapOf(
        "com.michaldrabik.ui_progress.main.ProgressMainViewModel" to listOf("episodesCase"),
        "com.michaldrabik.ui_progress.progress.ProgressViewModel" to listOf("filtersCase", "headersCase", "sortOrderCase"),
        "com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel" to listOf("pinnedCase", "sortCase"),
        "com.michaldrabik.ui_statistics.StatisticsViewModel" to listOf("ratingsCase"),
        "com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel" to listOf("ratingsCase"),
      ).forEach { (name, members) ->
        val a = resolve(first, name).also { instances += it }
        val b = resolve(first, name).also { instances += it }
        val c = resolve(other, name).also { instances += it }
        assertNotSame(a, b)
        members.forEach { member ->
          assertSame(field(a, member), field(b, member))
          assertNotSame(field(a, member), field(c, member))
        }
      }
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun unchangedLegacyWidgetAdaptersReuseNativeApplicationProducers() = onMain {
    val first = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val other = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    try {
      // Explicit adapter/identity test, not a claim of framework service launch.
      val routes = listOf(
        Triple("calendar.CalendarWidgetService", "com.michaldrabik.ui_progress.calendar.CalendarViewModel", mapOf("calendarFutureCase" to "futureCase", "calendarRecentsCase" to "recentsCase")),
        Triple("calendar_movies.CalendarMoviesWidgetService", "com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel", mapOf("calendarFutureCase" to "futureCase", "calendarRecentsCase" to "recentsCase")),
        Triple("progress.ProgressWidgetService", "com.michaldrabik.ui_progress.progress.ProgressViewModel", mapOf("progressItemsCase" to "itemsCase")),
        Triple("progress_movies.ProgressMoviesWidgetService", "com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel", mapOf("progressLoadItemsCase" to "itemsCase")),
        Triple("progress_movies.ProgressMoviesWidgetCheckService", "com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel", mapOf("progressMoviesCase" to "moviesCase")),
      )
      routes.forEach { (serviceName, vmName, members) ->
        val a = resolve(first, vmName).also { instances += it }
        val b = resolve(other, vmName).also { instances += it }
        val service = Class.forName("com.michaldrabik.ui_widgets.$serviceName").getDeclaredConstructor().newInstance()
        try {
          members.keys.forEach { assertNull(service.javaClass.getDeclaredField(it).apply { isAccessible = true }.get(service)) }
          app.injectAndroid(service)
          members.forEach { (widgetMember, vmMember) ->
            assertSame(field(a, vmMember), field(service, widgetMember))
            assertSame(field(a, vmMember), field(b, vmMember))
          }
          if ("settingsRepository" in service.javaClass.declaredFields.map { it.name }) {
            assertSame(app.settingsRepository, field(service, "settingsRepository"))
          }
        } finally {
          (service as? CoroutineScope)?.cancel()
        }
      }
      val historyA = resolve(first, "com.michaldrabik.ui_progress.history.HistoryViewModel").also { instances += it }
      val historyB = resolve(first, "com.michaldrabik.ui_progress.history.HistoryViewModel").also { instances += it }
      assertNotSame(field(historyA, "getHistoryItemsCase"), field(historyB, "getHistoryItemsCase"))
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun allFiveOriginalProgressTargetsInjectDuringFrameworkAttachment() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val activity = instrumentation.startActivitySync(
      Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    ) as MainActivity
    try {
      instrumentation.runOnMainSync {
        val manager = activity.supportFragmentManager
        listOf(
          "com.michaldrabik.ui_progress.calendar.CalendarFragment",
          "com.michaldrabik.ui_progress.history.HistoryFragment",
          "com.michaldrabik.ui_progress.progress.ProgressFragment",
          "com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment",
          "com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment",
        ).forEach { name ->
          val target = Class.forName(name).getDeclaredConstructor().newInstance() as Fragment
          assertNull(target.javaClass.getDeclaredField("settings").apply { isAccessible = true }.get(target))
          manager.beginTransaction().add(target, name).setMaxLifecycle(target, Lifecycle.State.CREATED).commitNow()
          try {
            assertSame(app.settingsRepository.viewMode, field(target, "settings"))
          } finally {
            manager.beginTransaction().remove(target).commitNow()
          }
        }
      }
    } finally {
      instrumentation.runOnMainSync { activity.finish() }
    }
  }

  private fun resolve(graph: ViewModelComponent, name: String): ViewModel =
    graph.viewModels().getValue(Class.forName(name).kotlin).invoke()

  private fun field(instance: Any, name: String): Any =
    instance.javaClass.getDeclaredField(name).apply { isAccessible = true }.get(instance)!!

  private fun onMain(action: () -> Unit) =
    InstrumentationRegistry.getInstrumentation().runOnMainSync(action)
}

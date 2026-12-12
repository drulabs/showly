package com.michaldrabik.showly2.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.testing.TestListenableWorkerBuilder
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainViewModel
import com.michaldrabik.ui_backup.features.export.workers.BackupExportScheduleWorker
import com.michaldrabik.ui_base.sync.ShowsMoviesSyncWorker
import com.michaldrabik.ui_base.trakt.TraktSyncWorker
import com.michaldrabik.ui_base.trakt.quicksync.QuickSyncWorker
import com.michaldrabik.ui_search.SearchFragment
import com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment
import com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class AppGraphTest {

  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun androidMembersShareApplicationScopedInstances() = onMain {
    val search = SearchFragment()
    val seasons = ShowDetailsSeasonsFragment()
    val widget = CalendarWidgetProvider()
    app.injectAndroid(search)
    app.injectAndroid(seasons)
    app.injectAndroid(widget)
    assertSame(search.settings, seasons.settings)
    assertSame(app.settingsRepository, widget.settingsRepository)
  }

  @Test
  fun viewModelChildrenShareCasesLocallyAndIsolateDifferentChildren() = onMain {
    val factory = app.appComponent.viewModelComponentFactory()
    val firstGraph = factory.create(SavedStateHandle())
    val secondGraph = factory.create(SavedStateHandle())
    val first = firstGraph.viewModels().getValue(MainViewModel::class.java).get() as MainViewModel
    val sameGraph = firstGraph.viewModels().getValue(MainViewModel::class.java).get() as MainViewModel
    val otherGraph = secondGraph.viewModels().getValue(MainViewModel::class.java).get() as MainViewModel
    try {
      // Inspect the existing private dependency without adding production test-only graph accessors.
      val tips = MainViewModel::class.java.getDeclaredField("tipsCase").apply { isAccessible = true }
      assertSame(tips.get(first), tips.get(sameGraph))
      assertNotSame(tips.get(first), tips.get(otherGraph))
    } finally {
      first.viewModelScope.cancel()
      sameGraph.viewModelScope.cancel()
      otherGraph.viewModelScope.cancel()
    }
  }

  @Test
  fun persistedWorkerClassesUseFreshAssistedConstruction() {
    val factory = app.appComponent.workerFactory()
    val shows = TestListenableWorkerBuilder<ShowsMoviesSyncWorker>(app).setWorkerFactory(factory)
    assertNotSame(shows.build(), shows.build())
    assertTrue(TestListenableWorkerBuilder<TraktSyncWorker>(app).setWorkerFactory(factory).build() is TraktSyncWorker)
    assertTrue(TestListenableWorkerBuilder<QuickSyncWorker>(app).setWorkerFactory(factory).build() is QuickSyncWorker)
    assertTrue(
      TestListenableWorkerBuilder<BackupExportScheduleWorker>(app).setWorkerFactory(factory).build()
        is BackupExportScheduleWorker,
    )
    // Work is constructed only: doWork is never called and no request is enqueued.
  }

  @Test
  fun workerConfigurationIsAvailableBeforeApplicationOnCreate() {
    // This fixture is attached to a Context, but onCreate has deliberately not been called.
    // It is separate from the running application's production graph.
    val earlyApp = android.app.Instrumentation.newApplication(
      App::class.java,
      InstrumentationRegistry.getInstrumentation().targetContext,
    ) as App
    try {
      val factory = earlyApp.workManagerConfiguration.workerFactory
      val builder = TestListenableWorkerBuilder<ShowsMoviesSyncWorker>(earlyApp).setWorkerFactory(factory)
      assertNotSame(builder.build(), builder.build())
    } finally {
      earlyApp.appScope.cancel()
    }
  }

  @Test
  fun unknownWorkerDelegatesToDefaultConstruction() {
    val worker = TestListenableWorkerBuilder<FallbackWorker>(app)
      .setWorkerFactory(app.appComponent.workerFactory())
      .build()
    assertTrue(worker is FallbackWorker)
  }

  private fun onMain(action: () -> Unit) =
    InstrumentationRegistry.getInstrumentation().runOnMainSync(action)

  class FallbackWorker(context: Context, parameters: WorkerParameters) : Worker(context, parameters) {
    override fun doWork() = Result.success()
  }
}

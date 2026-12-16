package com.michaldrabik.showly2.di

import androidx.lifecycle.SavedStateHandle
import androidx.test.platform.app.InstrumentationRegistry
import androidx.work.testing.TestListenableWorkerBuilder
import com.michaldrabik.common.di.AppScope
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.showly2.App
import com.michaldrabik.ui_base.sync.ShowsMoviesSyncWorker
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.createDynamicGraphFactory
import dev.zacsweers.metro.createGraphFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test

/** Continues the Phase 1 identity/demand contract after removing its temporary graph boundary. */
class CommonGraphPilotTest {

  @Test
  fun nativeDispatcherIdentityIsGraphLocalAndKeepsDispatcherValues() {
    val firstApp = fixture()
    val secondApp = fixture()
    try {
      val first = createGraphFactory<AppComponent.Factory>().create(firstApp)
      val second = createGraphFactory<AppComponent.Factory>().create(secondApp)
      first.inject(firstApp)
      val firstRepository = firstApp.settingsRepository
      first.inject(firstApp)
      assertSame(firstRepository, firstApp.settingsRepository)
      second.inject(secondApp)
      val dispatchers = repositoryDispatchers(firstRepository)
      assertNotSame(dispatchers, repositoryDispatchers(secondApp.settingsRepository))
      assertSame(Dispatchers.Main, dispatchers.Main)
      assertSame(Dispatchers.IO, dispatchers.IO)
      assertSame(Dispatchers.Default, dispatchers.Default)
      assertSame(Dispatchers.Unconfined, dispatchers.Unconfined)
      assertWorkerDispatchers(firstApp, first, dispatchers)
    } finally {
      firstApp.appScope.cancel()
      secondApp.appScope.cancel()
    }
  }

  @Test
  fun nativeRootDefersBindingsAndSharesThemAcrossRealConsumers() {
    val app = fixture()
    try {
      val bindings = CountingDispatchers()
      // Scoped fake in an isolated graph; does not replace the running application's graph.
      val graph = createDynamicGraphFactory<AppComponent.Factory>(bindings).create(app)
      assertEquals(0, bindings.creations)
      graph.workerFactory()
      graph.androidInjectors()
      graph.viewModelComponentFactory().create(SavedStateHandle()).viewModels()
      assertEquals(0, bindings.creations)

      graph.inject(app)
      assertEquals(1, bindings.creations)
      val expected = repositoryDispatchers(app.settingsRepository)
      graph.inject(app)
      assertWorkerDispatchers(app, graph, expected)
      assertEquals(1, bindings.creations)
    } finally {
      app.appScope.cancel()
    }
  }

  private fun assertWorkerDispatchers(app: App, graph: AppComponent, expected: CoroutineDispatchers) {
    val builder = TestListenableWorkerBuilder<ShowsMoviesSyncWorker>(app).setWorkerFactory(graph.workerFactory())
    val first = builder.build()
    val second = builder.build()
    val field = ShowsMoviesSyncWorker::class.java.getDeclaredField("dispatchers").apply { isAccessible = true }
    assertNotSame(first, second)
    assertSame(expected, field.get(first))
    assertSame(expected, field.get(second))
    // Construction only: never enqueue work or invoke doWork.
  }

  private fun repositoryDispatchers(repository: SettingsRepository): CoroutineDispatchers =
    SettingsRepository::class.java.getDeclaredField("dispatchers").apply { isAccessible = true }
      .get(repository) as CoroutineDispatchers

  private fun fixture(): App =
    android.app.Instrumentation.newApplication(
      App::class.java,
      InstrumentationRegistry.getInstrumentation().targetContext,
    ) as App

  @BindingContainer
  class CountingDispatchers {
    var creations = 0
      private set

    @Provides
    @SingleIn(AppScope::class)
    fun provideDispatchers(): CoroutineDispatchers {
      creations++
      return object : CoroutineDispatchers {
        override val Main = Dispatchers.Main
        override val IO = Dispatchers.IO
        override val Default = Dispatchers.Default
        override val Unconfined = Dispatchers.Unconfined
      }
    }
  }
}

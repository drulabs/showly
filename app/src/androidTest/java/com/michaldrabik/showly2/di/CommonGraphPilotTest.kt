package com.michaldrabik.showly2.di

import androidx.test.platform.app.InstrumentationRegistry
import androidx.work.testing.TestListenableWorkerBuilder
import com.michaldrabik.common.di.CommonGraph
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.showly2.App
import com.michaldrabik.ui_base.sync.ShowsMoviesSyncWorker
import dev.zacsweers.metro.createGraph
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class CommonGraphPilotTest {

  @Test
  fun nativeDispatcherIdentityIsGraphLocalAndKeepsDispatcherValues() {
    val first = createGraph<CommonGraph>()
    val second = createGraph<CommonGraph>()
    val dispatchers = first.coroutineDispatchers()

    assertSame(dispatchers, first.coroutineDispatchers())
    assertNotSame(dispatchers, second.coroutineDispatchers())
    assertSame(Dispatchers.Main, dispatchers.Main)
    assertSame(Dispatchers.IO, dispatchers.IO)
    assertSame(Dispatchers.Default, dispatchers.Default)
    assertSame(Dispatchers.Unconfined, dispatchers.Unconfined)
  }

  @Test
  fun daggerDefersTheNativeAccessorAndSharesItAcrossRealConsumers() {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    // An isolated attached fixture; never replaces the running application's graph.
    val fixture = android.app.Instrumentation.newApplication(App::class.java, context) as App
    try {
      val nativeGraph = createGraph<CommonGraph>()
      var requests = 0
      val dependency = object : CommonGraph {
        override fun coroutineDispatchers(): CoroutineDispatchers {
          requests++
          return nativeGraph.coroutineDispatchers()
        }
      }
      val graph = DaggerAppComponent.factory().create(fixture, dependency)
      assertEquals(0, requests)
      val workerFactory = graph.workerFactory()
      assertEquals(0, requests)

      graph.inject(fixture)
      assertTrue(requests > 0)
      val expected = nativeGraph.coroutineDispatchers()
      val repositoryDispatcher = SettingsRepository::class.java.getDeclaredField("dispatchers").apply {
        isAccessible = true
      }
      assertSame(expected, repositoryDispatcher.get(fixture.settingsRepository))

      val builder = TestListenableWorkerBuilder<ShowsMoviesSyncWorker>(fixture).setWorkerFactory(workerFactory)
      val first = builder.build()
      val second = builder.build()
      val workerDispatcher = ShowsMoviesSyncWorker::class.java.getDeclaredField("dispatchers").apply {
        isAccessible = true
      }
      assertNotSame(first, second)
      assertSame(expected, workerDispatcher.get(first))
      assertSame(expected, workerDispatcher.get(second))
      // Construction only: no work is enqueued and doWork is never called.
    } finally {
      fixture.appScope.cancel()
    }
  }
}

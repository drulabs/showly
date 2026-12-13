package com.michaldrabik.showly2.di

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import androidx.work.testing.TestListenableWorkerBuilder
import com.michaldrabik.data_local.LocalDataSource
import com.michaldrabik.repository.mappers.Mappers
import com.michaldrabik.showly2.App
import com.michaldrabik.ui_base.trakt.TraktSyncWorker
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test

/** Exercises actual native core bindings through the production root and a still-legacy worker. */
class Phase3CoreGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun nativeCoreSharesRootDependenciesAndKeepsUnscopedMapperInstancesDistinct() {
    val settings = app.settingsRepository
    val user = field(worker(), "userManager")
    val local = field(settings, "localSource") as LocalDataSource
    assertSame(local.user, field(user, "userLocalSource"))
    assertSame(field(settings, "transactions"), field(user, "transactions"))

    val mappers = field(settings, "mappers") as Mappers
    assertNotSame(mappers.ids, field(mappers.movie, "idsMapper"))
    app.appComponent.inject(app)
    assertSame(settings, app.settingsRepository)
    assertSame(mappers, field(app.settingsRepository, "mappers"))
  }

  @Test
  fun nativeAndLegacyConsumersShareTheCorrectNamedPreferenceBindings() {
    val worker = worker()
    val settings = app.settingsRepository
    val misc = field(worker, "miscPreferences")
    val sync = field(worker, "syncPreferences")
    assertSame(field(settings, "preferences"), misc)
    assertSame(field(settings.sync, "preferences"), sync)
    assertNotSame(misc, sync)
    assertSame(app.getSharedPreferences("PREFERENCES_MISC", Context.MODE_PRIVATE), misc)
    assertSame(app.getSharedPreferences("PREFERENCES_SYNC", Context.MODE_PRIVATE), sync)

    val user = field(worker, "userManager")
    val network = field(field(user, "pkceProvider"), "sharedPreferences")
    assertSame(network, field(field(user, "tokenProvider"), "sharedPreferences"))
    assertSame(app.getSharedPreferences("PREFERENCES_NETWORK", Context.MODE_PRIVATE), network)
    assertNotSame(misc, network)
  }

  private fun worker(): TraktSyncWorker =
    TestListenableWorkerBuilder<TraktSyncWorker>(app)
      .setWorkerFactory(app.appComponent.workerFactory())
      .build()
    // Construction only: never enqueue or invoke doWork.

  private fun field(instance: Any, name: String): Any =
    instance.javaClass.getDeclaredField(name).apply { isAccessible = true }.get(instance)!!
}

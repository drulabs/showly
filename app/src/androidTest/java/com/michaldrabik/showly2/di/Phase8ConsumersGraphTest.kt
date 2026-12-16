package com.michaldrabik.showly2.di

import android.content.Context
import android.content.Intent
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import androidx.work.Data
import androidx.work.testing.TestListenableWorkerBuilder
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainActivity
import com.michaldrabik.ui_backup.features.export.workers.BackupExportScheduleWorker
import com.michaldrabik.ui_base.sync.ShowsMoviesSyncWorker
import com.michaldrabik.ui_base.trakt.TraktSyncWorker
import com.michaldrabik.ui_base.trakt.quicksync.QuickSyncWorker
import kotlinx.coroutines.cancel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test
import java.util.UUID

class Phase8ConsumersGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun allFourNativeWorkersPreserveFreshInputsAlsoBeforeApplicationOnCreate() {
    val earlyApp = android.app.Instrumentation.newApplication(
      App::class.java,
      InstrumentationRegistry.getInstrumentation().targetContext,
    ) as App
    try {
      assertNull(App::class.java.getDeclaredField("settingsRepository").get(earlyApp))
      listOf(app, earlyApp).forEach { owner ->
        val factory = owner.workManagerConfiguration.workerFactory
        val builders = listOf(
          TestListenableWorkerBuilder<BackupExportScheduleWorker>(owner),
          TestListenableWorkerBuilder<ShowsMoviesSyncWorker>(owner),
          TestListenableWorkerBuilder<TraktSyncWorker>(owner),
          TestListenableWorkerBuilder<QuickSyncWorker>(owner),
        )
        builders.forEach { builder ->
          val firstId = UUID.randomUUID()
          val secondId = UUID.randomUUID()
          val first = builder.setWorkerFactory(factory).setId(firstId)
            .setInputData(Data.Builder().putString("DI_PROBE", "first").build()).build()
          val second = builder.setId(secondId)
            .setInputData(Data.Builder().putString("DI_PROBE", "second").build()).build()
          assertNotSame(first, second)
          assertEquals(first.javaClass, second.javaClass)
          assertEquals(firstId, first.id)
          assertEquals(secondId, second.id)
          assertEquals("first", first.inputData.getString("DI_PROBE"))
          assertEquals("second", second.inputData.getString("DI_PROBE"))
          // ListenableWorker returns the Context passed to its constructor, including this early-App fixture.
          assertSame(owner, first.applicationContext)
          assertSame(owner, second.applicationContext)
          if (first is ShowsMoviesSyncWorker) assertSame(owner, first.context)
          if (first is BackupExportScheduleWorker || first is TraktSyncWorker) {
            val expected = owner.getSharedPreferences("PREFERENCES_MISC", Context.MODE_PRIVATE)
            assertSame(expected, field(first, "miscPreferences"))
            assertSame(field(first, "miscPreferences"), field(second, "miscPreferences"))
          }
          if (first is TraktSyncWorker || first is QuickSyncWorker) {
            assertSame(owner.getSharedPreferences("PREFERENCES_SYNC", Context.MODE_PRIVATE), field(first, "syncPreferences"))
          }
          if (first is BackupExportScheduleWorker) {
            assertSame(
              field(field(first, "createBackupJsonUseCase"), "backupExportWorker"),
              field(field(second, "createBackupJsonUseCase"), "backupExportWorker"),
            )
          }
          // Construction only: no doWork/startWork, enqueue, restore or backend operation.
        }
      }
      assertNull(App::class.java.getDeclaredField("settingsRepository").get(earlyApp))
    } finally {
      earlyApp.appScope.cancel()
    }
  }

  @Test
  fun allSixteenNativeMainAndSettingsCasesPreserveChildOwnership() = onMain {
    val first = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val other = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    try {
      mapOf(
        "com.michaldrabik.showly2.ui.main.MainViewModel" to listOf("initCase", "tipsCase", "traktCase", "backupCase", "clearingCase", "announcementsCase", "modesCase", "linksCase"),
        "com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel" to listOf("mainCase", "streamingsCase"),
        "com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel" to listOf("userCase", "cacheCase"),
        "com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel" to listOf("mainCase"),
        "com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel" to listOf("mainCase", "traktCase"),
        "com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel" to listOf("mainCase"),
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
  fun nativeShellAndBackupMembersAreReadyThroughFrameworkHooks() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val activity = instrumentation.startActivitySync(
      Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    ) as MainActivity
    try {
      instrumentation.runOnMainSync {
        listOf("workManager", "eventsManager", "deepLinkResolver", "settingsRepository", "networkStatusProvider")
          .forEach { assertNotNull(field(activity, it)) }
        assertSame(app.settingsRepository, field(activity, "settingsRepository"))
        val manager = activity.supportFragmentManager
        val targets = mapOf(
          "com.michaldrabik.ui_backup.features.export.BackupExportFragment" to listOf("writeBackupJsonToFileUseCase", "readBackupJsonFromFileUseCase"),
          "com.michaldrabik.ui_backup.features.import_.BackupImportFragment" to listOf("readBackupJsonFromFileUseCase"),
          "com.michaldrabik.ui_settings.sections.trakt.SettingsTraktFragment" to listOf("pkceProvider"),
          "com.michaldrabik.ui_trakt_sync.TraktSyncFragment" to listOf("pkceProvider"),
        )
        targets.forEach { (name, members) ->
          val target = Class.forName(name).getDeclaredConstructor().newInstance() as Fragment
          members.forEach { assertNull(target.javaClass.getDeclaredField(it).get(target)) }
          manager.beginTransaction().add(target, name).setMaxLifecycle(target, Lifecycle.State.CREATED).commitNow()
          try {
            members.forEach { assertNotNull(field(target, it)) }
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

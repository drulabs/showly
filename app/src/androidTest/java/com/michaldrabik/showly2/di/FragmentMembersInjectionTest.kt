package com.michaldrabik.showly2.di

import android.content.Intent
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.ui.main.MainActivity
import org.junit.Assert.assertNotNull
import org.junit.Test

class FragmentMembersInjectionTest {

  @Test
  fun multilineInjectedFieldsAreReadyAfterFragmentManagerAttachment() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val activity = instrumentation.startActivitySync(
      Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    ) as MainActivity
    try {
      instrumentation.runOnMainSync {
        val targets = mapOf(
          "com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksBottomSheet" to
            listOf("getNetworkIconProvider"),
          "com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet" to
            listOf("getNetworkIconProvider"),
          "com.michaldrabik.ui_backup.features.export.BackupExportFragment" to
            listOf("getWriteBackupJsonToFileUseCase", "getReadBackupJsonFromFileUseCase"),
          "com.michaldrabik.ui_backup.features.import_.BackupImportFragment" to
            listOf("getReadBackupJsonFromFileUseCase"),
        )
        val manager = activity.supportFragmentManager
        targets.forEach { (className, getters) ->
          // Reflection preserves feature-internal visibility in production.
          val fragment = Class.forName(className).getDeclaredConstructor().newInstance() as Fragment
          manager.beginTransaction()
            .add(fragment, className)
            // Exercise real onAttach/onCreate without rendering views or starting backup operations.
            .setMaxLifecycle(fragment, Lifecycle.State.CREATED)
            .commitNow()
          try {
            getters.forEach { getter ->
              assertNotNull("$className.$getter", fragment.javaClass.getMethod(getter).invoke(fragment))
            }
          } finally {
            manager.beginTransaction().remove(fragment).commitNow()
          }
        }
      }
    } finally {
      instrumentation.runOnMainSync { activity.finish() }
    }
  }
}

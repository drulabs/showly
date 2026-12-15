package com.michaldrabik.showly2.di

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.net.Uri
import android.os.IBinder
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import com.michaldrabik.ui_widgets.BaseWidgetProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

class Phase9WidgetsGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  private val services = mapOf(
    "calendar.CalendarWidgetService" to listOf("calendarFutureCase", "calendarRecentsCase", "settingsRepository"),
    "calendar_movies.CalendarMoviesWidgetService" to listOf("calendarFutureCase", "calendarRecentsCase", "settingsRepository"),
    "progress.ProgressWidgetEpisodeCheckService" to listOf("episodesManager", "quickSyncManager"),
    "progress.ProgressWidgetService" to listOf("progressItemsCase", "settingsRepository"),
    "progress_movies.ProgressMoviesWidgetCheckService" to listOf("progressMoviesCase"),
    "progress_movies.ProgressMoviesWidgetService" to listOf("progressLoadItemsCase", "settingsRepository"),
  )

  @Test
  fun fourReceiveHooksInjectInheritedNativeFieldBeforeLayoutFirstUse() {
    InstrumentationRegistry.getInstrumentation().runOnMainSync {
      val inherited = BaseWidgetProvider::class.java.getDeclaredField("settingsRepository")
      listOf(
        "calendar.CalendarWidgetProvider",
        "calendar_movies.CalendarMoviesWidgetProvider",
        "progress.ProgressWidgetProvider",
        "progress_movies.ProgressMoviesWidgetProvider",
      ).forEach { name ->
        val provider = Class.forName("com.michaldrabik.ui_widgets.$name").getDeclaredConstructor().newInstance() as BaseWidgetProvider
        assertNull(inherited.get(provider))
        // Production receive hook; no pre-injection or update/user data mutation.
        provider.onReceive(app, Intent("com.michaldrabik.showly2.DI_PHASE9_PROBE"))
        assertSame(app.settingsRepository, inherited.get(provider))
        assertTrue(provider.getLayoutResId() > 0)
      }
    }
  }

  @Test
  fun allSixNativeAdaptersRetainEveryOriginalServiceMember() {
    InstrumentationRegistry.getInstrumentation().runOnMainSync {
      services.forEach { (name, members) ->
        val service = Class.forName("com.michaldrabik.ui_widgets.$name").getDeclaredConstructor().newInstance()
        try {
          members.forEach { assertNull(service.javaClass.getDeclaredField(it).get(service)) }
          // Explicit completeness/identity probe, separate from the framework binding test.
          app.injectAndroid(service)
          members.forEach { member ->
            val value = service.javaClass.getDeclaredField(member).get(service)
            assertNotNull(value)
            if (member == "settingsRepository") assertSame(app.settingsRepository, value)
          }
        } finally {
          (service as? CoroutineScope)?.cancel()
        }
      }
    }
  }

  @Test
  fun frameworkBindsAllSixServicesWithoutActivityOrManualInjection() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    services.keys.forEach { name ->
      val ready = CountDownLatch(1)
      val binder = AtomicReference<IBinder?>()
      val failure = AtomicReference<String?>()
      val connection = object : ServiceConnection {
        override fun onServiceConnected(component: ComponentName, service: IBinder) {
          binder.set(service)
          ready.countDown()
        }

        override fun onNullBinding(component: ComponentName) {
          failure.set("Null binding: $component")
          ready.countDown()
        }

        override fun onBindingDied(component: ComponentName) {
          failure.set("Binding died: $component")
          ready.countDown()
        }

        override fun onServiceDisconnected(component: ComponentName) = Unit
      }
      val intent = Intent().setClassName(app, "com.michaldrabik.ui_widgets.$name")
        .setData(Uri.parse("showly-di-probe://phase9/$name"))
      val bound = app.bindService(intent, connection, Context.BIND_AUTO_CREATE)
      try {
        assertTrue("Framework rejected $name", bound)
        assertTrue("Timed out binding $name", ready.await(10, TimeUnit.SECONDS))
        assertNull(failure.get())
        assertNotNull("No binder from $name", binder.get())
        // RemoteViewsService.onBind creates the real factory, reading injected fields.
        // JobIntentService only binds its job engine: no work is enqueued/handled.
      } finally {
        if (bound) app.unbindService(connection)
        instrumentation.waitForIdleSync()
      }
    }
  }
}

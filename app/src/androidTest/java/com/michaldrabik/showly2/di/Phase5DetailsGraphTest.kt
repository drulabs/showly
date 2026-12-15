package com.michaldrabik.showly2.di

import android.content.Intent
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainActivity
import com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsFragment
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

class Phase5DetailsGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun nativeDetailsShareCasesOnlyWithinTheirChildAndKeepSeasonsCacheApplicationOwned() = onMain {
    val factory = app.appComponent.viewModelComponentFactory()
    val first = factory.create(SavedStateHandle())
    val second = factory.create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    fun resolve(graph: ViewModelComponent, name: String): ViewModel =
      graph.viewModels().getValue(Class.forName(name).kotlin).invoke().also { instances += it }

    try {
      val show = resolve(first, "com.michaldrabik.ui_show.ShowDetailsViewModel")
      val sameShow = resolve(first, "com.michaldrabik.ui_show.ShowDetailsViewModel")
      val otherShow = resolve(second, "com.michaldrabik.ui_show.ShowDetailsViewModel")
      val showRatings = resolve(first, "com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel")
      val seasons = resolve(first, "com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel")
      assertNotSame(show, sameShow)
      assertSame(field(show, "ratingsCase"), field(sameShow, "ratingsCase"))
      assertSame(field(show, "ratingsCase"), field(showRatings, "ratingsCase"))
      assertNotSame(field(show, "ratingsCase"), field(otherShow, "ratingsCase"))
      assertSame(field(show, "seasonsCache"), field(otherShow, "seasonsCache"))
      assertSame(field(show, "seasonsCache"), field(seasons, "seasonsCache"))
      assertSame(app.settingsRepository, field(show, "settingsRepository"))

      val movie = resolve(first, "com.michaldrabik.ui_movie.MovieDetailsViewModel")
      val ratings = resolve(first, "com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel")
      val otherMovie = resolve(second, "com.michaldrabik.ui_movie.MovieDetailsViewModel")
      assertSame(field(movie, "ratingsCase"), field(ratings, "ratingsCase"))
      assertNotSame(field(movie, "ratingsCase"), field(otherMovie, "ratingsCase"))
      assertSame(field(show, "settingsRepository"), field(movie, "settingsRepository"))
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun missingRequiredEpisodeArgumentsFailOnSelectedCreatorDemandOnly() = onMain {
    val child = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val providers = child.viewModels()
    val episodes = providers.getValue(Class.forName("com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel").kotlin)
    val unrelated = providers.getValue(Class.forName("com.michaldrabik.ui_movie.MovieDetailsViewModel").kotlin).invoke()
    try {
      // Registry/child creation and another native creator must not eagerly request this argument-dependent VM.
      assertThrows(NullPointerException::class.java) { episodes() }
    } finally {
      unrelated.viewModelScope.cancel()
    }
  }

  @Test
  fun seasonsFrameworkAttachmentInjectsNativeFieldBeforeFirstUseWithoutManualSetup() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val activity = instrumentation.startActivitySync(
      Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    ) as MainActivity
    try {
      instrumentation.runOnMainSync {
        val fragment = ShowDetailsSeasonsFragment()
        val settings = fragment.javaClass.getDeclaredField("settings").apply { isAccessible = true }
        assertNull(settings.get(fragment))
        val manager = activity.supportFragmentManager
        manager.beginTransaction()
          .add(fragment, "phase5-native-seasons")
          .setMaxLifecycle(fragment, Lifecycle.State.CREATED)
          .commitNow()
        try {
          assertSame(app.settingsRepository.viewMode, fragment.settings)
        } finally {
          manager.beginTransaction().remove(fragment).commitNow()
        }
      }
    } finally {
      instrumentation.runOnMainSync { activity.finish() }
    }
  }

  private fun field(instance: Any, name: String): Any =
    instance.javaClass.getDeclaredField(name).apply { isAccessible = true }.get(instance)!!

  private fun onMain(action: () -> Unit) =
    InstrumentationRegistry.getInstrumentation().runOnMainSync(action)
}

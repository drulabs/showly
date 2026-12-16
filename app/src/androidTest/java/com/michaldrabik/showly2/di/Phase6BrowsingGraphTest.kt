package com.michaldrabik.showly2.di

import android.content.Context
import android.content.Intent
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainActivity
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class Phase6BrowsingGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun nativeBrowsingCasesCacheWithinOneChildAndIsolateOtherChildren() = onMain {
    val first = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val other = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    try {
      listOf(
        "com.michaldrabik.ui_search.SearchViewModel" to "recentSearchesCase",
        "com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel" to "sortingCase",
        "com.michaldrabik.ui_my_movies.mymovies.MyMoviesViewModel" to "sortingCase",
        "com.michaldrabik.ui_lists.details.ListDetailsViewModel" to "tipsCase",
      ).forEach { (name, dependency) ->
        val a = resolve(first, name).also { instances += it }
        val b = resolve(first, name).also { instances += it }
        val c = resolve(other, name).also { instances += it }
        assertNotSame(a, b)
        assertSame(field(a, dependency), field(b, dependency))
        assertNotSame(field(a, dependency), field(c, dependency))
      }
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun nativeHelpersPreserveScopedVersusFreshOwnershipAndLegacyPreferenceIdentity() = onMain {
    val first = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val other = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    fun get(graph: ViewModelComponent, name: String) = resolve(graph, name).also { instances += it }
    try {
      val shows = get(first, "com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel")
      val otherShows = get(other, "com.michaldrabik.ui_my_shows.myshows.MyShowsViewModel")
      assertSame(field(field(shows, "loadShowsCase"), "sorter"), field(field(otherShows, "loadShowsCase"), "sorter"))
      assertSame(app.settingsRepository, field(shows, "settingsRepository"))

      val hidden = get(first, "com.michaldrabik.ui_my_movies.hidden.HiddenViewModel")
      val otherHidden = get(other, "com.michaldrabik.ui_my_movies.hidden.HiddenViewModel")
      assertNotSame(field(field(hidden, "loadMoviesCase"), "sorter"), field(field(otherHidden, "loadMoviesCase"), "sorter"))

      val details = get(first, "com.michaldrabik.ui_lists.details.ListDetailsViewModel")
      val legacy = get(first, "com.michaldrabik.showly2.ui.main.MainViewModel")
      val nativePreferences = field(field(details, "tipsCase"), "sharedPreferences")
      assertSame(nativePreferences, field(field(legacy, "tipsCase"), "sharedPreferences"))
      assertSame(app.getSharedPreferences("PREFERENCES_TUTORIALS", Context.MODE_PRIVATE), nativePreferences)
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun allElevenOriginalBrowsingTargetsInjectMembersDuringFrameworkAttachment() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val activity = instrumentation.startActivitySync(
      Intent(instrumentation.targetContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    ) as MainActivity
    try {
      instrumentation.runOnMainSync {
        // Frozen original member responsibilities, independent of the current contribution map.
        val targets = mapOf(
          "com.michaldrabik.ui_search.SearchFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkBottomSheet" to listOf("networkIconProvider"),
          "com.michaldrabik.ui_my_shows.hidden.HiddenFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_shows.myshows.MyShowsFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_shows.watchlist.WatchlistFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_movies.hidden.HiddenFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_movies.mymovies.MyMoviesFragment" to listOf("settings"),
          "com.michaldrabik.ui_my_movies.watchlist.WatchlistFragment" to listOf("settings"),
          "com.michaldrabik.ui_lists.details.ListDetailsFragment" to listOf("settings"),
          "com.michaldrabik.ui_lists.lists.ListsFragment" to listOf("eventsManager", "settings"),
          "com.michaldrabik.ui_lists.manage.ManageListsBottomSheet" to listOf("eventsManager"),
        )
        var events: Any? = null
        val manager = activity.supportFragmentManager
        targets.forEach { (name, members) ->
          val target = Class.forName(name).getDeclaredConstructor().newInstance() as Fragment
          members.forEach { member -> assertNull(target.javaClass.getDeclaredField(member).apply { isAccessible = true }.get(target)) }
          manager.beginTransaction().add(target, name).setMaxLifecycle(target, Lifecycle.State.CREATED).commitNow()
          try {
            members.forEach { member ->
              val value = field(target, member)
              assertNotNull(value)
              if (member == "settings") assertSame(app.settingsRepository.viewMode, value)
              if (member == "eventsManager") {
                events?.let { assertSame(it, value) }
                events = value
              }
            }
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

package com.michaldrabik.showly2.di

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.showly2.App
import com.michaldrabik.showly2.ui.main.MainViewModel
import com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel
import com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel
import kotlinx.coroutines.cancel
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test

/** Real mixed production children; no alternate graph, manual injection or data mutation. */
class Phase4MixedGraphTest {
  private val app
    get() = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as App

  @Test
  fun nativeAndLegacyCasesShareTheirOwnChildAndRemainIsolatedAcrossChildren() = onMain {
    val factory = app.appComponent.viewModelComponentFactory()
    val first = factory.create(SavedStateHandle())
    val second = factory.create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    fun <T : ViewModel> resolve(graph: ViewModelComponent, type: Class<T>): T =
      type.cast(graph.viewModels().getValue(type.kotlin).invoke())!!.also { instances += it }

    try {
      val native = resolve(first, MovieContextMenuViewModel::class.java)
      val repeated = resolve(first, MovieContextMenuViewModel::class.java)
      val separate = resolve(second, MovieContextMenuViewModel::class.java)
      assertNotSame(native, repeated)
      assertSame(field(native, "pinnedCase"), field(repeated, "pinnedCase"))
      assertNotSame(field(native, "pinnedCase"), field(separate, "pinnedCase"))

      val ratings = resolve(first, RatingsSheetViewModel::class.java)
      val sameRatings = resolve(first, RatingsSheetViewModel::class.java)
      val otherRatings = resolve(second, RatingsSheetViewModel::class.java)
      assertSame(field(ratings, "showRatingsCase"), field(sameRatings, "showRatingsCase"))
      assertNotSame(field(ratings, "showRatingsCase"), field(otherRatings, "showRatingsCase"))

      val legacy = resolve(first, MainViewModel::class.java)
      val sameLegacy = resolve(first, MainViewModel::class.java)
      val otherLegacy = resolve(second, MainViewModel::class.java)
      assertSame(field(legacy, "tipsCase"), field(sameLegacy, "tipsCase"))
      assertNotSame(field(legacy, "tipsCase"), field(otherLegacy, "tipsCase"))
      assertSame(app.settingsRepository, field(native, "settingsRepository"))
      assertSame(field(native, "settingsRepository"), field(legacy, "settingsRepository"))
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  @Test
  fun nativeDiscoverAndLegacyCollectionCreatorsKeepClassProviderLookupAndParentIdentity() = onMain {
    val child = app.appComponent.viewModelComponentFactory().create(SavedStateHandle())
    val instances = mutableListOf<ViewModel>()
    fun resolve(name: String): ViewModel =
      child.viewModels().getValue(Class.forName(name).kotlin).invoke().also { instances += it }

    try {
      val native = resolve("com.michaldrabik.ui_discover.filters.networks.DiscoverFiltersNetworksViewModel")
      val legacy = resolve("com.michaldrabik.ui_my_shows.common.filters.network.CollectionFiltersNetworkViewModel")
      assertSame(app.settingsRepository, field(native, "settingsRepository"))
      assertSame(field(native, "settingsRepository"), field(legacy, "settingsRepository"))
    } finally {
      instances.forEach { it.viewModelScope.cancel() }
    }
  }

  private fun field(instance: Any, name: String): Any =
    instance.javaClass.getDeclaredField(name).apply { isAccessible = true }.get(instance)!!

  private fun onMain(action: () -> Unit) =
    InstrumentationRegistry.getInstrumentation().runOnMainSync(action)
}

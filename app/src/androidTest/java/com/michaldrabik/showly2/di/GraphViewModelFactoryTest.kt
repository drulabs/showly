package com.michaldrabik.showly2.di

import android.os.Bundle
import androidx.lifecycle.HasDefaultViewModelProviderFactory
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.SAVED_STATE_REGISTRY_OWNER_KEY
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.VIEW_MODEL_STORE_OWNER_KEY
import androidx.lifecycle.DEFAULT_ARGS_KEY
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.enableSavedStateHandles
import androidx.lifecycle.viewmodel.MutableCreationExtras
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.test.platform.app.InstrumentationRegistry
import com.michaldrabik.ui_base.di.GraphViewModelFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test
import javax.inject.Provider

class GraphViewModelFactoryTest {

  @Test
  fun storeAndKeyControlReuseAndChildCreation() = onMain {
    var childCount = 0
    val factory = GraphViewModelFactory { handle ->
      childCount++
      mapOf(TestViewModel::class.java to Provider<ViewModel> { TestViewModel(handle) })
    }
    val owner = Owner()
    val otherOwner = Owner()
    try {
      val provider = ViewModelProvider(owner, factory)
      val first = provider["first", TestViewModel::class.java]
      assertSame(first, provider["first", TestViewModel::class.java])
      val second = provider["second", TestViewModel::class.java]
      val separate = ViewModelProvider(otherOwner, factory)["first", TestViewModel::class.java]
      assertNotSame(first, second)
      assertNotSame(first, separate)
      assertNotSame(first.handle, second.handle)
      assertNotSame(first.handle, separate.handle)
      assertEquals(3, childCount)
    } finally {
      owner.viewModelStore.clear()
      otherOwner.viewModelStore.clear()
    }
  }

  @Test
  fun originalArgumentsAndSavedStateSurviveOwnerRecreation() = onMain {
    val factory = GraphViewModelFactory { handle ->
      mapOf(TestViewModel::class.java to Provider<ViewModel> { TestViewModel(handle) })
    }
    val original = Owner(arguments = Bundle().apply { putString("item", "show-42") })
    val saved = Bundle()
    val first = ViewModelProvider(original, factory)["detail", TestViewModel::class.java]
    assertEquals("show-42", first.handle.get<String>("item"))
    first.handle["position"] = 17
    original.controller.performSave(saved)
    original.viewModelStore.clear()

    val recreated = Owner(savedState = saved)
    try {
      val restored = ViewModelProvider(recreated, factory)["detail", TestViewModel::class.java]
      assertNotSame(first, restored)
      assertEquals("show-42", restored.handle.get<String>("item"))
      assertEquals(17, restored.handle.get<Int>("position"))
    } finally {
      recreated.viewModelStore.clear()
    }
  }

  @Test
  fun missingBindingFailsExplicitly() = onMain {
    val owner = Owner()
    try {
      val provider = ViewModelProvider(owner, GraphViewModelFactory { emptyMap() })
      assertThrows(IllegalStateException::class.java) {
        provider[TestViewModel::class.java]
      }
    } finally {
      owner.viewModelStore.clear()
    }
  }

  private fun onMain(action: () -> Unit) =
    InstrumentationRegistry.getInstrumentation().runOnMainSync(action)

  class TestViewModel(val handle: SavedStateHandle) : ViewModel()

  private class Owner(
    savedState: Bundle? = null,
    private val arguments: Bundle? = null,
  ) : SavedStateRegistryOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory {

    private val registry = LifecycleRegistry(this)
    val controller = SavedStateRegistryController.create(this)
    override val lifecycle: Lifecycle get() = registry
    override val savedStateRegistry get() = controller.savedStateRegistry
    override val viewModelStore = ViewModelStore()
    override val defaultViewModelProviderFactory: ViewModelProvider.Factory
      get() = error("Tests pass their factory explicitly")
    override val defaultViewModelCreationExtras
      get() = MutableCreationExtras().apply {
        this[SAVED_STATE_REGISTRY_OWNER_KEY] = this@Owner
        this[VIEW_MODEL_STORE_OWNER_KEY] = this@Owner
        arguments?.let { this[DEFAULT_ARGS_KEY] = it }
      }

    init {
      controller.performAttach()
      enableSavedStateHandles()
      controller.performRestore(savedState)
      registry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)
    }
  }
}

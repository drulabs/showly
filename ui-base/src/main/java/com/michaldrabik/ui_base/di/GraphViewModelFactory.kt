package com.michaldrabik.ui_base.di

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import kotlin.reflect.KClass

/**
 * Creates a child graph only when AndroidX requests a new ViewModel.
 * The owner's store, key, arguments and saved-state registry remain authoritative.
 */
class GraphViewModelFactory(
  private val createGraph: (SavedStateHandle) -> Map<KClass<*>, () -> ViewModel>,
) : ViewModelProvider.Factory {

  override fun <T : ViewModel> create(
    modelClass: Class<T>,
    extras: CreationExtras,
  ): T {
    val models = createGraph(extras.createSavedStateHandle())
    val provider = checkNotNull(models[modelClass.kotlin]) {
      "No ViewModel binding for ${modelClass.name}"
    }
    return modelClass.cast(provider())!!
  }
}

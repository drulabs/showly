package com.michaldrabik.ui_search.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiSearchViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_search.SearchViewModel::class)
  internal abstract val com.michaldrabik.ui_search.SearchViewModel.bind0: ViewModel
}

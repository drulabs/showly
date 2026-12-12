package com.michaldrabik.ui_search.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiSearchViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_search.SearchViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_search.SearchViewModel,
  ): ViewModel
}

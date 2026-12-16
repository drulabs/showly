package com.michaldrabik.showly2.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class AppViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.showly2.ui.main.MainViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.showly2.ui.main.MainViewModel,
  ): ViewModel
}

package com.michaldrabik.showly2.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class AppViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.showly2.ui.main.MainViewModel::class)
  internal abstract val com.michaldrabik.showly2.ui.main.MainViewModel.bind0: ViewModel
}

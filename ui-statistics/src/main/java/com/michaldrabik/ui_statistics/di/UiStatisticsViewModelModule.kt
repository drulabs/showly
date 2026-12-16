package com.michaldrabik.ui_statistics.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiStatisticsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_statistics.StatisticsViewModel::class)
  internal abstract val com.michaldrabik.ui_statistics.StatisticsViewModel.bind0: ViewModel
}

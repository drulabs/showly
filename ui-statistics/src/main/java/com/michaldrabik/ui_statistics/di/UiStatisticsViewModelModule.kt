package com.michaldrabik.ui_statistics.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiStatisticsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_statistics.StatisticsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_statistics.StatisticsViewModel,
  ): ViewModel
}

package com.michaldrabik.ui_progress.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiProgressViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.calendar.CalendarViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_progress.calendar.CalendarViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.history.HistoryViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_progress.history.HistoryViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.main.ProgressMainViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_progress.main.ProgressMainViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.progress.ProgressViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_progress.progress.ProgressViewModel,
  ): ViewModel
}

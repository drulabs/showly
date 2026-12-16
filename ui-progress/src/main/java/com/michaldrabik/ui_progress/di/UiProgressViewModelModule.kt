package com.michaldrabik.ui_progress.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiProgressViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.calendar.CalendarViewModel::class)
  internal abstract val com.michaldrabik.ui_progress.calendar.CalendarViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.history.HistoryViewModel::class)
  internal abstract val com.michaldrabik.ui_progress.history.HistoryViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.main.ProgressMainViewModel::class)
  internal abstract val com.michaldrabik.ui_progress.main.ProgressMainViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress.progress.ProgressViewModel::class)
  internal abstract val com.michaldrabik.ui_progress.progress.ProgressViewModel.bind3: ViewModel
}

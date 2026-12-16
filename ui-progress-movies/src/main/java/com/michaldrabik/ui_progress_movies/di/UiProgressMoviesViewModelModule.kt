package com.michaldrabik.ui_progress_movies.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiProgressMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel::class)
  internal abstract val com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel.bind2: ViewModel
}

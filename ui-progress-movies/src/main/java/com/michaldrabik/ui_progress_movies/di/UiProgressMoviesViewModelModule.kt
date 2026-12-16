package com.michaldrabik.ui_progress_movies.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiProgressMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_progress_movies.main.ProgressMoviesMainViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_progress_movies.progress.ProgressMoviesViewModel,
  ): ViewModel
}

package com.michaldrabik.ui_statistics_movies.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiStatisticsMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel.bind0: ViewModel
}

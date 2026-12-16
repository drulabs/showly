package com.michaldrabik.ui_statistics_movies.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiStatisticsMoviesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_statistics_movies.StatisticsMoviesViewModel,
  ): ViewModel
}

package com.michaldrabik.ui_episodes.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiEpisodesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel,
  ): ViewModel
}

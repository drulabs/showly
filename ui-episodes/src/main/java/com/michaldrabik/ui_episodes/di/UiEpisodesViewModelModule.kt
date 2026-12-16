package com.michaldrabik.ui_episodes.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiEpisodesViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel::class)
  internal abstract val com.michaldrabik.ui_episodes.details.EpisodeDetailsViewModel.bind0: ViewModel
}

package com.michaldrabik.ui_show.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiShowViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.ShowDetailsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_show.ShowDetailsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel::class)
  internal abstract fun bind5(
    viewModel: com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel::class)
  internal abstract fun bind6(
    viewModel: com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel::class)
  internal abstract fun bind7(
    viewModel: com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel,
  ): ViewModel
}

package com.michaldrabik.ui_show.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiShowViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.ShowDetailsViewModel::class)
  internal abstract val com.michaldrabik.ui_show.ShowDetailsViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel::class)
  internal abstract val com.michaldrabik.ui_show.episodes.ShowDetailsEpisodesViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.nextepisode.ShowDetailsNextEpisodeViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.people.ShowDetailsPeopleViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.ratings.ShowDetailsRatingsViewModel.bind4: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.related.ShowDetailsRelatedViewModel.bind5: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.seasons.ShowDetailsSeasonsViewModel.bind6: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel::class)
  internal abstract val com.michaldrabik.ui_show.sections.streamings.ShowDetailsStreamingsViewModel.bind7: ViewModel
}

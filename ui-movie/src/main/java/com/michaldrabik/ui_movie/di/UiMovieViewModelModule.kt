package com.michaldrabik.ui_movie.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiMovieViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.MovieDetailsViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.MovieDetailsViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel.bind4: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel.bind5: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel::class)
  internal abstract val com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel.bind6: ViewModel
}

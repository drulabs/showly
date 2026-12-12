package com.michaldrabik.ui_movie.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiMovieViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.MovieDetailsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_movie.MovieDetailsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_movie.sections.collections.details.MovieDetailsCollectionViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_movie.sections.collections.list.MovieDetailsCollectionsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_movie.sections.people.MovieDetailsPeopleViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_movie.sections.ratings.MovieDetailsRatingsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel::class)
  internal abstract fun bind5(
    viewModel: com.michaldrabik.ui_movie.sections.related.MovieDetailsRelatedViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel::class)
  internal abstract fun bind6(
    viewModel: com.michaldrabik.ui_movie.sections.streamings.MovieDetailsStreamingsViewModel,
  ): ViewModel
}

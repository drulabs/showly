package com.michaldrabik.ui_people.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiPeopleViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.details.PersonDetailsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_people.details.PersonDetailsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.gallery.PersonGalleryViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_people.gallery.PersonGalleryViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.list.PeopleListViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_people.list.PeopleListViewModel,
  ): ViewModel
}

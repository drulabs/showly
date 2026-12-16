package com.michaldrabik.ui_people.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiPeopleViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.details.PersonDetailsViewModel::class)
  internal abstract val com.michaldrabik.ui_people.details.PersonDetailsViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.gallery.PersonGalleryViewModel::class)
  internal abstract val com.michaldrabik.ui_people.gallery.PersonGalleryViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_people.list.PeopleListViewModel::class)
  internal abstract val com.michaldrabik.ui_people.list.PeopleListViewModel.bind2: ViewModel
}

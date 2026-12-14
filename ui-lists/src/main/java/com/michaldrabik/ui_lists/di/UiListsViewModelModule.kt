package com.michaldrabik.ui_lists.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiListsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.create.CreateListViewModel::class)
  internal abstract val com.michaldrabik.ui_lists.create.CreateListViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.details.ListDetailsViewModel::class)
  internal abstract val com.michaldrabik.ui_lists.details.ListDetailsViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.lists.ListsViewModel::class)
  internal abstract val com.michaldrabik.ui_lists.lists.ListsViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.manage.ManageListsViewModel::class)
  internal abstract val com.michaldrabik.ui_lists.manage.ManageListsViewModel.bind3: ViewModel
}

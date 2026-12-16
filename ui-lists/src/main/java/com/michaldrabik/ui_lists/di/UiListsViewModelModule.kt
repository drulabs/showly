package com.michaldrabik.ui_lists.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiListsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.create.CreateListViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_lists.create.CreateListViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.details.ListDetailsViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_lists.details.ListDetailsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.lists.ListsViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_lists.lists.ListsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_lists.manage.ManageListsViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_lists.manage.ManageListsViewModel,
  ): ViewModel
}

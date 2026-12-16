package com.michaldrabik.ui_trakt_sync.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiTraktSyncViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_trakt_sync.TraktSyncViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_trakt_sync.TraktSyncViewModel,
  ): ViewModel
}

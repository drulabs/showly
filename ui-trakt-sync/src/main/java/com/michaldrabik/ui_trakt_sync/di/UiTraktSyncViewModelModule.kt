package com.michaldrabik.ui_trakt_sync.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiTraktSyncViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_trakt_sync.TraktSyncViewModel::class)
  internal abstract val com.michaldrabik.ui_trakt_sync.TraktSyncViewModel.bind0: ViewModel
}

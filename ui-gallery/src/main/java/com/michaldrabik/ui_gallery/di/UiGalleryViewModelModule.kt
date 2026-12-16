package com.michaldrabik.ui_gallery.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiGalleryViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel::class)
  internal abstract val com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel.bind0: ViewModel
}

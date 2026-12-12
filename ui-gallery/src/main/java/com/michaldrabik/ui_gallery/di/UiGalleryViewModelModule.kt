package com.michaldrabik.ui_gallery.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiGalleryViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_gallery.fanart.ArtGalleryViewModel,
  ): ViewModel
}

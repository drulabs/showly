package com.michaldrabik.showly2.ui.main.cases

import com.michaldrabik.repository.images.MovieImagesProvider
import com.michaldrabik.repository.images.ShowImagesProvider
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MainClearingCase @Inject constructor(
  private val showImagesProvider: ShowImagesProvider,
  private val movieImagesProvider: MovieImagesProvider,
) {

  fun clear() {
    showImagesProvider.clear()
    movieImagesProvider.clear()
    Timber.d("Clearing...")
  }
}

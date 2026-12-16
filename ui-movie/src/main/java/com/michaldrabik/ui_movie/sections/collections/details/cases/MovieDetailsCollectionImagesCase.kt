package com.michaldrabik.ui_movie.sections.collections.details.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.images.MovieImagesProvider
import com.michaldrabik.ui_model.Image
import com.michaldrabik.ui_movie.sections.collections.details.recycler.MovieDetailsCollectionItem.MovieItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsCollectionImagesCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val movieImagesProvider: MovieImagesProvider,
) {

  suspend fun loadMissingImage(
    item: MovieItem,
    force: Boolean,
  ): MovieItem =
    withContext(dispatchers.IO) {
      try {
        val image = movieImagesProvider.loadRemoteImage(item.movie, item.image.type, force)
        return@withContext item.copy(image = image)
      } catch (error: Throwable) {
        Timber.w(error)
        return@withContext item.copy(image = Image.createUnavailable(item.image.type))
      }
    }
}

package com.michaldrabik.ui_movie.sections.collections.details.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.TranslationsRepository
import com.michaldrabik.ui_model.Translation
import com.michaldrabik.ui_movie.sections.collections.details.recycler.MovieDetailsCollectionItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsCollectionTranslationsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val translationsRepository: TranslationsRepository,
) {

  suspend fun loadMissingTranslation(
    item: MovieDetailsCollectionItem.MovieItem,
    language: String,
  ) = withContext(dispatchers.IO) {
    try {
      val translation = translationsRepository.loadTranslation(item.movie, language) ?: Translation.EMPTY
      return@withContext item.copy(translation = translation)
    } catch (error: Throwable) {
      Timber.w(error)
      return@withContext item.copy(translation = Translation.EMPTY)
    }
  }
}

package com.michaldrabik.ui_lists.details.cases

import com.michaldrabik.common.Config
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.TranslationsRepository
import com.michaldrabik.ui_lists.details.recycler.ListDetailsItem
import com.michaldrabik.ui_model.Translation
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ListDetailsTranslationsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val translationsRepository: TranslationsRepository,
) {

  fun getLanguage() = translationsRepository.getLanguage()

  suspend fun loadTranslation(
    item: ListDetailsItem,
    onlyLocal: Boolean,
  ): Translation? =
    withContext(dispatchers.IO) {
      val language = getLanguage()
      if (language == Config.DEFAULT_LANGUAGE) {
        return@withContext Translation.EMPTY
      }
      when {
        item.isShow() -> {
          translationsRepository.loadTranslation(
            show = item.requireShow(),
            language = language,
            onlyLocal = onlyLocal,
          )
        }
        item.isMovie() -> {
          translationsRepository.loadTranslation(
            movie = item.requireMovie(),
            language = language,
            onlyLocal = onlyLocal,
          )
        }
        else -> {
          throw IllegalStateException()
        }
      }
    }
}

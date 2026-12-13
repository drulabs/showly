package com.michaldrabik.ui_people.details.cases

import com.michaldrabik.repository.TranslationsRepository
import com.michaldrabik.ui_model.Translation
import com.michaldrabik.ui_people.details.recycler.PersonDetailsItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class PersonDetailsTranslationsCase @Inject constructor(
  private val translationsRepository: TranslationsRepository,
) {

  suspend fun loadMissingTranslation(
    item: PersonDetailsItem.CreditsShowItem,
    language: String,
  ) = try {
    val translation = translationsRepository.loadTranslation(item.show, language) ?: Translation.EMPTY
    item.copy(isLoading = false, translation = translation)
  } catch (error: Throwable) {
    Timber.w(error)
    item.copy(isLoading = false, translation = Translation.EMPTY)
  }

  suspend fun loadMissingTranslation(
    item: PersonDetailsItem.CreditsMovieItem,
    language: String,
  ) = try {
    val translation = translationsRepository.loadTranslation(item.movie, language) ?: Translation.EMPTY
    item.copy(isLoading = false, translation = translation)
  } catch (error: Throwable) {
    Timber.w(error)
    item.copy(isLoading = false, translation = Translation.EMPTY)
  }
}

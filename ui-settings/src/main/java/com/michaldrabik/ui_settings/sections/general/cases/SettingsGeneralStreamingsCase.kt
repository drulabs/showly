package com.michaldrabik.ui_settings.sections.general.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MovieStreamingsRepository
import com.michaldrabik.repository.shows.ShowStreamingsRepository
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class SettingsGeneralStreamingsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val showStreamingsRepository: ShowStreamingsRepository,
  private val movieStreamingsRepository: MovieStreamingsRepository,
) {

  suspend fun deleteCache() =
    withContext(dispatchers.IO) {
      showStreamingsRepository.deleteCache()
      movieStreamingsRepository.deleteCache()
    }
}

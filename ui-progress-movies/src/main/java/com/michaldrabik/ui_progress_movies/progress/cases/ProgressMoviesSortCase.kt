package com.michaldrabik.ui_progress_movies.progress.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.common.di.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class ProgressMoviesSortCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun setSortOrder(
    sortOrder: SortOrder,
    sortType: SortType,
  ) {
    settingsRepository.sorting.progressMoviesSortOrder = sortOrder
    settingsRepository.sorting.progressMoviesSortType = sortType
  }
}

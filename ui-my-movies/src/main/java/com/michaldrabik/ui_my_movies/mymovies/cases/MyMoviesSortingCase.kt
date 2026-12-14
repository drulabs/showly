package com.michaldrabik.ui_my_movies.mymovies.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MyMoviesSortingCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun loadSortOrder() =
    Pair(
      settingsRepository.sorting.myMoviesAllSortOrder,
      settingsRepository.sorting.myMoviesAllSortType,
    )

  fun setSortOrder(
    sortOrder: SortOrder,
    sortType: SortType,
  ) {
    settingsRepository.sorting.myMoviesAllSortOrder = sortOrder
    settingsRepository.sorting.myMoviesAllSortType = sortType
  }
}

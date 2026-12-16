package com.michaldrabik.ui_my_movies.watchlist.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class WatchlistSortOrderCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun setSortOrder(
    sortOrder: SortOrder,
    sortType: SortType,
  ) {
    settingsRepository.sorting.watchlistMoviesSortOrder = sortOrder
    settingsRepository.sorting.watchlistMoviesSortType = sortType
  }
}

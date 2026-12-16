package com.michaldrabik.ui_my_shows.myshows.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_model.MyShowsSection
import com.michaldrabik.ui_model.MyShowsSection.ALL
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MyShowsSortingCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun loadSectionSortOrder(section: MyShowsSection) =
    when (section) {
      ALL -> Pair(
        settingsRepository.sorting.myShowsAllSortOrder,
        settingsRepository.sorting.myShowsAllSortType,
      )
      else -> error("Should not be used here.")
    }

  fun setSectionSortOrder(
    section: MyShowsSection,
    sortOrder: SortOrder,
    sortType: SortType,
  ) = when (section) {
    ALL -> {
      settingsRepository.sorting.myShowsAllSortOrder = sortOrder
      settingsRepository.sorting.myShowsAllSortType = sortType
    }
    else -> {
      error("Should not be used here.")
    }
  }
}

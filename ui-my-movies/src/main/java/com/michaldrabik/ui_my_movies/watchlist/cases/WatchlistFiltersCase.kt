package com.michaldrabik.ui_my_movies.watchlist.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.ui_model.UpcomingFilter
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class WatchlistFiltersCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun toggleUpcomingFilter() {
    val current = settingsRepository.filters.watchlistMoviesUpcoming
    settingsRepository.filters.watchlistMoviesUpcoming = when (current) {
      UpcomingFilter.OFF -> UpcomingFilter.UPCOMING
      UpcomingFilter.UPCOMING -> UpcomingFilter.RELEASED
      UpcomingFilter.RELEASED -> UpcomingFilter.OFF
    }
  }
}

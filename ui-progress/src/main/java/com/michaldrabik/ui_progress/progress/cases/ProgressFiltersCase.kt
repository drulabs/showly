package com.michaldrabik.ui_progress.progress.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ProgressFiltersCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun setUpcomingFilter(isEnabled: Boolean) {
    settingsRepository.filters.progressShowsUpcoming = isEnabled
    if (isEnabled) {
      settingsRepository.filters.progressShowsOnHold = false
    }
  }

  fun setOnHoldFilter(isEnabled: Boolean) {
    settingsRepository.filters.progressShowsOnHold = isEnabled
    if (isEnabled) {
      settingsRepository.filters.progressShowsUpcoming = false
    }
  }
}

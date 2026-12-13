package com.michaldrabik.ui_discover.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class DiscoverTwitterCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun cancelTwitterAd() {
    settingsRepository.isTwitterAdEnabled = false
  }
}

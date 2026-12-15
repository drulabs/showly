package com.michaldrabik.ui_settings.sections.misc.cases

import com.michaldrabik.repository.settings.SettingsRepository
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class SettingsMiscUserCase @Inject constructor(
  private val settingsRepository: SettingsRepository,
) {

  fun getUserId() = settingsRepository.userId
}

package com.michaldrabik.showly2.ui.main.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.ui_base.notifications.AnnouncementManager
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MainAnnouncementsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val announcementManager: AnnouncementManager,
) {

  suspend fun refreshAnnouncements() {
    withContext(dispatchers.IO) {
      announcementManager.refreshShowsAnnouncements()
      announcementManager.refreshMoviesAnnouncements()
    }
  }
}

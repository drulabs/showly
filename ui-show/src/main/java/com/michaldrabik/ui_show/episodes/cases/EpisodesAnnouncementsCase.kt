package com.michaldrabik.ui_show.episodes.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.shows.ShowsRepository
import com.michaldrabik.ui_base.notifications.AnnouncementManager
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class EpisodesAnnouncementsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val showsRepository: ShowsRepository,
  private val announcementManager: AnnouncementManager,
) {

  suspend fun refreshAnnouncements(idTrakt: IdTrakt) =
    withContext(dispatchers.IO) {
      val isMyShow = showsRepository.myShows.exists(idTrakt)
      if (isMyShow) {
        announcementManager.refreshShowsAnnouncements()
      }
    }
}

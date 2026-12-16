package com.michaldrabik.ui_show.sections.nextepisode.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.data_local.sources.EpisodesLocalDataSource
import com.michaldrabik.ui_model.Episode
import com.michaldrabik.ui_model.Show
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ShowDetailsWatchedCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val episodesLocalDataSource: EpisodesLocalDataSource,
) {

  suspend fun isWatched(
    show: Show,
    episode: Episode,
  ): Boolean =
    withContext(dispatchers.IO) {
      return@withContext episodesLocalDataSource.isEpisodeWatched(
        showTraktId = show.traktId,
        episodeTraktId = episode.ids.trakt.id,
      )
    }
}

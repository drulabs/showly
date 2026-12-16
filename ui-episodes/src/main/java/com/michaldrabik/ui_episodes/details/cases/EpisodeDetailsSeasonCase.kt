package com.michaldrabik.ui_episodes.details.cases

import com.michaldrabik.data_local.sources.EpisodesLocalDataSource
import com.michaldrabik.data_local.sources.MyShowsLocalDataSource
import com.michaldrabik.repository.mappers.Mappers
import com.michaldrabik.ui_model.Episode
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class EpisodeDetailsSeasonCase @Inject constructor(
  private val myShowsDataSource: MyShowsLocalDataSource,
  private val episodesDataSource: EpisodesLocalDataSource,
  private val mappers: Mappers,
) {

  suspend fun loadSeason(
    showId: IdTrakt,
    episode: Episode,
    seasonEpisodes: IntArray?,
  ): List<Episode> {
    val isMyShow = myShowsDataSource.checkExists(showId.id)
    if (!isMyShow) {
      return seasonEpisodes?.map {
        Episode.EMPTY.copy(season = episode.season, number = it)
      } ?: emptyList()
    }

    val episodes = episodesDataSource
      .getAllByShowId(showId.id, episode.season)
      .map { mappers.episode.fromDatabase(it) }
      .sortedBy { it.number }

    if (episodes.isNotEmpty()) return episodes
    return seasonEpisodes?.map {
      Episode.EMPTY.copy(season = episode.season, number = it)
    } ?: emptyList()
  }
}

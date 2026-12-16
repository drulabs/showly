package com.michaldrabik.ui_show.sections.related.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.shows.ShowsRepository
import com.michaldrabik.ui_model.Show
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ShowDetailsRelatedCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val showsRepository: ShowsRepository,
) {

  suspend fun loadRelatedShows(show: Show): List<Show> =
    withContext(dispatchers.IO) {
      val archivedShowsIds = showsRepository.hiddenShows.loadAllIds()
      showsRepository.relatedShows
        .loadAll(show, archivedShowsIds.size)
        .filter { it.traktId !in archivedShowsIds }
        .sortedWith(compareBy({ it.votes }, { it.rating }))
        .reversed()
    }
}

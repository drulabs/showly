package com.michaldrabik.ui_show.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.shows.ShowsRepository
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ShowDetailsMainCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val showsRepository: ShowsRepository,
) {

  suspend fun loadDetails(idTrakt: IdTrakt) =
    withContext(dispatchers.IO) {
      showsRepository.detailsShow.load(idTrakt)
    }

  suspend fun removeMalformedShow(idTrakt: IdTrakt) =
    withContext(dispatchers.IO) {
      with(showsRepository) {
        myShows.delete(idTrakt)
        watchlistShows.delete(idTrakt)
        hiddenShows.delete(idTrakt)
        detailsShow.delete(idTrakt)
      }
      Timber.d("Removing malformed show...")
    }
}

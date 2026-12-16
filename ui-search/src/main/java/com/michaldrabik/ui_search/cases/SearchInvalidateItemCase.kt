package com.michaldrabik.ui_search.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MoviesRepository
import com.michaldrabik.repository.shows.ShowsRepository
import com.michaldrabik.ui_search.recycler.SearchListItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class SearchInvalidateItemCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val showsRepository: ShowsRepository,
  private val moviesRepository: MoviesRepository,
) {

  suspend fun checkFollowedState(item: SearchListItem) =
    withContext(dispatchers.IO) {
      when {
        item.isShow -> {
          val (isMy, isWatchlist) = awaitAll(
            async { showsRepository.myShows.exists(item.show.ids.trakt) },
            async { showsRepository.watchlistShows.exists(item.show.ids.trakt) },
          )
          Pair(isMy, isWatchlist)
        }
        item.isMovie -> {
          val (isMy, isWatchlist) = awaitAll(
            async { moviesRepository.myMovies.exists(item.movie.ids.trakt) },
            async { moviesRepository.watchlistMovies.exists(item.movie.ids.trakt) },
          )
          Pair(isMy, isWatchlist)
        }
        else -> {
          throw IllegalStateException()
        }
      }
    }
}

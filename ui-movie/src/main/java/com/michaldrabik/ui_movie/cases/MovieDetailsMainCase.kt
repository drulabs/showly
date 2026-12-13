package com.michaldrabik.ui_movie.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MoviesRepository
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import timber.log.Timber
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsMainCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val moviesRepository: MoviesRepository,
) {

  suspend fun loadDetails(idTrakt: IdTrakt) =
    withContext(dispatchers.IO) {
      moviesRepository.movieDetails.load(idTrakt)
    }

  suspend fun removeMalformedMovie(idTrakt: IdTrakt) {
    withContext(dispatchers.IO) {
      with(moviesRepository) {
        myMovies.delete(idTrakt)
        watchlistMovies.delete(idTrakt)
        movieDetails.delete(idTrakt)
      }
    }
    Timber.d("Removing malformed movie...")
  }
}

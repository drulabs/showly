package com.michaldrabik.ui_movie.sections.related.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MoviesRepository
import com.michaldrabik.ui_model.Movie
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsRelatedCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val moviesRepository: MoviesRepository,
) {

  // TODO Add Hidden items
  suspend fun loadRelatedMovies(movie: Movie): List<Movie> =
    withContext(dispatchers.IO) {
      moviesRepository.relatedMovies
        .loadAll(movie)
        .sortedWith(compareBy({ it.votes }, { it.rating }))
        .reversed()
    }
}

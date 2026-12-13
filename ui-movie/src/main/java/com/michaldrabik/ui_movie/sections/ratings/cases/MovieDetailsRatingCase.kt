package com.michaldrabik.ui_movie.sections.ratings.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.RatingsRepository
import com.michaldrabik.ui_model.Movie
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsRatingCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val ratingsRepository: RatingsRepository,
) {

  suspend fun loadRating(movie: Movie) =
    withContext(dispatchers.IO) {
      ratingsRepository.movies.loadRatings(listOf(movie)).firstOrNull()
    }

  suspend fun loadExternalRatings(movie: Movie) =
    withContext(dispatchers.IO) {
      ratingsRepository.movies.external.loadRatings(movie)
    }
}

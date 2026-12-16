package com.michaldrabik.ui_movie.sections.collections.list.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MovieCollectionsRepository
import com.michaldrabik.repository.movies.MovieCollectionsRepository.Source
import com.michaldrabik.ui_model.Movie
import com.michaldrabik.ui_model.MovieCollection
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsCollectionsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val repository: MovieCollectionsRepository,
) {

  suspend fun loadMovieCollections(movie: Movie): Pair<List<MovieCollection>, Source> =
    withContext(dispatchers.IO) {
      try {
        val (collections, source) = repository.loadCollections(movie.ids.trakt)
        return@withContext Pair(
          collections.filter { it.itemCount != -1 },
          source,
        )
      } catch (error: Throwable) {
        return@withContext Pair(
          emptyList(),
          Source.LOCAL,
        )
      }
    }
}

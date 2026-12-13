package com.michaldrabik.ui_movie.sections.ratings.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.settings.SettingsSpoilersRepository
import com.michaldrabik.ui_model.Movie
import com.michaldrabik.ui_model.Ratings
import com.michaldrabik.ui_movie.MovieDetailsUiState.FollowedState
import com.michaldrabik.ui_movie.cases.MovieDetailsHiddenCase
import com.michaldrabik.ui_movie.cases.MovieDetailsMyMoviesCase
import com.michaldrabik.ui_movie.cases.MovieDetailsWatchlistCase
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsRatingSpoilersCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val myMoviesCase: MovieDetailsMyMoviesCase,
  private val watchlistCase: MovieDetailsWatchlistCase,
  private val hiddenCase: MovieDetailsHiddenCase,
  private val settingsSpoilersRepository: SettingsSpoilersRepository,
) {

  suspend fun hideSpoilerRatings(
    movie: Movie,
    ratings: Ratings,
  ): Ratings =
    withContext(dispatchers.IO) {
      val spoilers = settingsSpoilersRepository.getAll()

      val isMy = async { myMoviesCase.getMyMovie(movie) }
      val isWatchlist = async { watchlistCase.isWatchlist(movie) }
      val isHidden = async { hiddenCase.isHidden(movie) }

      val state = FollowedState(
        isMyMovie = isMy.await() != null,
        isWatchlist = isWatchlist.await(),
        isHidden = isHidden.await(),
        withAnimation = false,
      )

      val isMyHidden = spoilers.isMyMoviesRatingsHidden && state.isMyMovie
      val isWatchlistHidden = spoilers.isWatchlistMoviesRatingsHidden && state.isWatchlist
      val isHiddenHidden = spoilers.isHiddenMoviesRatingsHidden && state.isHidden
      val isNotCollectedHidden = spoilers.isNotCollectedMoviesRatingsHidden && !state.isInCollection()

      return@withContext ratings.copy(
        isHidden = isMyHidden || isWatchlistHidden || isHiddenHidden || isNotCollectedHidden,
      )
    }
}

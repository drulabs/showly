package com.michaldrabik.repository

import com.michaldrabik.repository.movies.ratings.MoviesRatingsRepository
import com.michaldrabik.repository.shows.ratings.ShowsRatingsRepository
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class RatingsRepository @Inject constructor(
  val shows: ShowsRatingsRepository,
  val movies: MoviesRatingsRepository,
)

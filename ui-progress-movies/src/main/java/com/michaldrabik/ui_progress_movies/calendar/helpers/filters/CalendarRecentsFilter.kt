package com.michaldrabik.ui_progress_movies.calendar.helpers.filters

import com.michaldrabik.ui_model.Movie
import java.time.ZonedDateTime
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class CalendarRecentsFilter @Inject constructor() : CalendarFilter {

  override fun filter(
    now: ZonedDateTime,
    movie: Movie,
  ) = movie.released?.isBefore(now.toLocalDate()) == true
}

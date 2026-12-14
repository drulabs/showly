package com.michaldrabik.ui_progress_movies.calendar.helpers.sorter

import com.michaldrabik.ui_model.Movie
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class CalendarFutureSorter @Inject constructor() : CalendarSorter {
  override fun sort() = compareBy<Movie> { it.released }.thenBy { it.year }
}

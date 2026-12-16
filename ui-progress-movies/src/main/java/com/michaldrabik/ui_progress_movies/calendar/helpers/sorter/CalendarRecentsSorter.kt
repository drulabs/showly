package com.michaldrabik.ui_progress_movies.calendar.helpers.sorter

import com.michaldrabik.ui_model.Movie
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class CalendarRecentsSorter @Inject constructor() : CalendarSorter {
  override fun sort() = compareByDescending<Movie> { it.released }.thenByDescending { it.year }
}

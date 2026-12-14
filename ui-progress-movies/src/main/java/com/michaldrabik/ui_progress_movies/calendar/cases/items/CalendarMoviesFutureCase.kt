package com.michaldrabik.ui_progress_movies.calendar.cases.items

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.TranslationsRepository
import com.michaldrabik.repository.images.MovieImagesProvider
import com.michaldrabik.repository.movies.MoviesRepository
import com.michaldrabik.repository.settings.SettingsSpoilersRepository
import com.michaldrabik.ui_base.dates.DateFormatProvider
import com.michaldrabik.ui_progress_movies.calendar.helpers.filters.CalendarFutureFilter
import com.michaldrabik.ui_progress_movies.calendar.helpers.groupers.CalendarFutureGrouper
import com.michaldrabik.ui_progress_movies.calendar.helpers.sorter.CalendarFutureSorter
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class CalendarMoviesFutureCase @Inject constructor(
  dispatchers: CoroutineDispatchers,
  moviesRepository: MoviesRepository,
  translationsRepository: TranslationsRepository,
  settingsSpoilersRepository: SettingsSpoilersRepository,
  imagesProvider: MovieImagesProvider,
  dateFormatProvider: DateFormatProvider,
  override val filter: CalendarFutureFilter,
  override val grouper: CalendarFutureGrouper,
  override val sorter: CalendarFutureSorter,
) : CalendarMoviesItemsCase(
    dispatchers,
    moviesRepository,
    translationsRepository,
    settingsSpoilersRepository,
    imagesProvider,
    dateFormatProvider,
  )

package com.michaldrabik.ui_progress_movies.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object UiProgressMoviesAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_progress_movies.calendar.CalendarMoviesFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_progress_movies.progress.ProgressMoviesFragment) }
}

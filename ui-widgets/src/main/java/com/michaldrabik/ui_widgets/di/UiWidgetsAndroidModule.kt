package com.michaldrabik.ui_widgets.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiWidgetsAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.calendar.CalendarWidgetProvider) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.calendar.CalendarWidgetService::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_widgets.calendar.CalendarWidgetService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.calendar.CalendarWidgetService) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider::class)
  internal fun provide2(
    injector: MembersInjector<com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetProvider) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService::class)
  internal fun provide3(
    injector: MembersInjector<com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.calendar_movies.CalendarMoviesWidgetService) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService::class)
  internal fun provide4(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress.ProgressWidgetEpisodeCheckService) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider::class)
  internal fun provide5(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress.ProgressWidgetProvider) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress.ProgressWidgetService::class)
  internal fun provide6(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress.ProgressWidgetService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress.ProgressWidgetService) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService::class)
  internal fun provide7(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetCheckService) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider::class)
  internal fun provide8(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetProvider) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService::class)
  internal fun provide9(
    injector: MembersInjector<com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_widgets.progress_movies.ProgressMoviesWidgetService) }
}

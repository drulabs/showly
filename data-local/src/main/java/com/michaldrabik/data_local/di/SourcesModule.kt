package com.michaldrabik.data_local.di

import com.michaldrabik.data_local.database.AppDatabase
import com.michaldrabik.data_local.sources.ArchiveMoviesLocalDataSource
import com.michaldrabik.data_local.sources.ArchiveShowsLocalDataSource
import com.michaldrabik.data_local.sources.CustomListsItemsLocalDataSource
import com.michaldrabik.data_local.sources.CustomListsLocalDataSource
import com.michaldrabik.data_local.sources.DiscoverMoviesLocalDataSource
import com.michaldrabik.data_local.sources.DiscoverShowsLocalDataSource
import com.michaldrabik.data_local.sources.EpisodeTranslationsLocalDataSource
import com.michaldrabik.data_local.sources.EpisodesLocalDataSource
import com.michaldrabik.data_local.sources.EpisodesSyncLogLocalDataSource
import com.michaldrabik.data_local.sources.MovieCollectionsItemsLocalDataSource
import com.michaldrabik.data_local.sources.MovieCollectionsLocalDataSource
import com.michaldrabik.data_local.sources.MovieImagesLocalDataSource
import com.michaldrabik.data_local.sources.MovieRatingsLocalDataSource
import com.michaldrabik.data_local.sources.MovieStreamingsLocalDataSource
import com.michaldrabik.data_local.sources.MovieTranslationsLocalDataSource
import com.michaldrabik.data_local.sources.MoviesLocalDataSource
import com.michaldrabik.data_local.sources.MoviesSyncLogLocalDataSource
import com.michaldrabik.data_local.sources.MyMoviesLocalDataSource
import com.michaldrabik.data_local.sources.MyShowsLocalDataSource
import com.michaldrabik.data_local.sources.PeopleCreditsLocalDataSource
import com.michaldrabik.data_local.sources.PeopleImagesLocalDataSource
import com.michaldrabik.data_local.sources.PeopleLocalDataSource
import com.michaldrabik.data_local.sources.PeopleShowsMoviesLocalDataSource
import com.michaldrabik.data_local.sources.RatingsLocalDataSource
import com.michaldrabik.data_local.sources.RecentSearchLocalDataSource
import com.michaldrabik.data_local.sources.RelatedMoviesLocalDataSource
import com.michaldrabik.data_local.sources.RelatedShowsLocalDataSource
import com.michaldrabik.data_local.sources.SeasonsLocalDataSource
import com.michaldrabik.data_local.sources.SettingsLocalDataSource
import com.michaldrabik.data_local.sources.ShowImagesLocalDataSource
import com.michaldrabik.data_local.sources.ShowRatingsLocalDataSource
import com.michaldrabik.data_local.sources.ShowStreamingsLocalDataSource
import com.michaldrabik.data_local.sources.ShowTranslationsLocalDataSource
import com.michaldrabik.data_local.sources.ShowsLocalDataSource
import com.michaldrabik.data_local.sources.TraktSyncLogLocalDataSource
import com.michaldrabik.data_local.sources.TraktSyncQueueLocalDataSource
import com.michaldrabik.data_local.sources.TranslationsMoviesSyncLogLocalDataSource
import com.michaldrabik.data_local.sources.TranslationsShowsSyncLogLocalDataSource
import com.michaldrabik.data_local.sources.UserLocalDataSource
import com.michaldrabik.data_local.sources.WatchlistMoviesLocalDataSource
import com.michaldrabik.data_local.sources.WatchlistShowsLocalDataSource
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
class SourcesModule {

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesShows(database: AppDatabase): ShowsLocalDataSource = database.showsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovies(database: AppDatabase): MoviesLocalDataSource = database.moviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesArchivesShows(database: AppDatabase): ArchiveShowsLocalDataSource = database.archiveShowsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesArchivesMovies(database: AppDatabase): ArchiveMoviesLocalDataSource = database.archiveMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesCustomListsItems(database: AppDatabase): CustomListsItemsLocalDataSource =
    database.customListsItemsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesCustomLists(database: AppDatabase): CustomListsLocalDataSource = database.customListsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesDiscoverShows(database: AppDatabase): DiscoverShowsLocalDataSource = database.discoverShowsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesDiscoverMovies(database: AppDatabase): DiscoverMoviesLocalDataSource =
    database.discoverMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesEpisodes(database: AppDatabase): EpisodesLocalDataSource = database.episodesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesEpisodesSyncLog(database: AppDatabase): EpisodesSyncLogLocalDataSource =
    database.episodesSyncLogDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesEpisodesTranslations(database: AppDatabase): EpisodeTranslationsLocalDataSource =
    database.episodeTranslationsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieImages(database: AppDatabase): MovieImagesLocalDataSource = database.movieImagesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieRatings(database: AppDatabase): MovieRatingsLocalDataSource = database.movieRatingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieSyncLog(database: AppDatabase): MoviesSyncLogLocalDataSource = database.moviesSyncLogDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieStreaming(database: AppDatabase): MovieStreamingsLocalDataSource =
    database.movieStreamingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieCollections(database: AppDatabase): MovieCollectionsLocalDataSource =
    database.movieCollectionsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieCollectionsItems(database: AppDatabase): MovieCollectionsItemsLocalDataSource =
    database.movieCollectionsItemsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMovieTranslation(database: AppDatabase): MovieTranslationsLocalDataSource =
    database.movieTranslationsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMyMovies(database: AppDatabase): MyMoviesLocalDataSource = database.myMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMyShows(database: AppDatabase): MyShowsLocalDataSource = database.myShowsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesPeopleCredits(database: AppDatabase): PeopleCreditsLocalDataSource = database.peopleCreditsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesPeople(database: AppDatabase): PeopleLocalDataSource = database.peopleDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesPeopleImages(database: AppDatabase): PeopleImagesLocalDataSource = database.peopleImagesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesPeopleShowsMovies(database: AppDatabase): PeopleShowsMoviesLocalDataSource =
    database.peopleShowsMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesRatings(database: AppDatabase): RatingsLocalDataSource = database.ratingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesRecentSearch(database: AppDatabase): RecentSearchLocalDataSource = database.recentSearchDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesSeasons(database: AppDatabase): SeasonsLocalDataSource = database.seasonsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesSettings(database: AppDatabase): SettingsLocalDataSource = database.settingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesShowImages(database: AppDatabase): ShowImagesLocalDataSource = database.showImagesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesShowRatings(database: AppDatabase): ShowRatingsLocalDataSource = database.showRatingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesShowStreamings(database: AppDatabase): ShowStreamingsLocalDataSource =
    database.showStreamingsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesShowTranslations(database: AppDatabase): ShowTranslationsLocalDataSource =
    database.showTranslationsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesTraktSyncLog(database: AppDatabase): TraktSyncLogLocalDataSource = database.traktSyncLogDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesTraktSyncQueue(database: AppDatabase): TraktSyncQueueLocalDataSource =
    database.traktSyncQueueDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesTranslationsMovies(database: AppDatabase): TranslationsMoviesSyncLogLocalDataSource =
    database.translationsMoviesSyncLogDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesTranslationsShows(database: AppDatabase): TranslationsShowsSyncLogLocalDataSource =
    database.translationsSyncLogDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesUser(database: AppDatabase): UserLocalDataSource = database.userDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesWatchlistMovies(database: AppDatabase): WatchlistMoviesLocalDataSource =
    database.watchlistMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesWatchlistShows(database: AppDatabase): WatchlistShowsLocalDataSource =
    database.watchlistShowsDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesRelatedMovies(database: AppDatabase): RelatedMoviesLocalDataSource = database.relatedMoviesDao()

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesRelatedShows(database: AppDatabase): RelatedShowsLocalDataSource = database.relatedShowsDao()
}

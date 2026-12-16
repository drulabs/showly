package com.michaldrabik.data_remote.di.module

import android.content.SharedPreferences
import com.michaldrabik.data_remote.token.TokenProvider
import com.michaldrabik.data_remote.token.TraktTokenProvider
import com.michaldrabik.data_remote.trakt.AuthorizedTraktRemoteDataSource
import com.michaldrabik.data_remote.trakt.TraktRemoteDataSource
import com.michaldrabik.data_remote.trakt.api.AuthorizedTraktApi
import com.michaldrabik.data_remote.trakt.api.TraktApi
import com.michaldrabik.data_remote.trakt.api.service.TraktAuthService
import com.michaldrabik.data_remote.trakt.api.service.TraktCommentsService
import com.michaldrabik.data_remote.trakt.api.service.TraktMoviesService
import com.michaldrabik.data_remote.trakt.api.service.TraktPeopleService
import com.michaldrabik.data_remote.trakt.api.service.TraktSearchService
import com.michaldrabik.data_remote.trakt.api.service.TraktShowsService
import com.michaldrabik.data_remote.trakt.api.service.TraktSyncService
import com.michaldrabik.data_remote.trakt.api.service.TraktUsersService
import com.squareup.moshi.Moshi
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object TraktModule {

  @Provides
  @SingleIn(AppScope::class)
  fun providesTraktApi(
    @Named("retrofitTrakt") retrofit: Retrofit,
  ): TraktRemoteDataSource =
    TraktApi(
      showsService = retrofit.create(TraktShowsService::class.java),
      moviesService = retrofit.create(TraktMoviesService::class.java),
      authService = retrofit.create(TraktAuthService::class.java),
      commentsService = retrofit.create(TraktCommentsService::class.java),
      searchService = retrofit.create(TraktSearchService::class.java),
      peopleService = retrofit.create(TraktPeopleService::class.java),
    )

  @Provides
  @SingleIn(AppScope::class)
  fun providesAuthorizedTraktApi(
    @Named("retrofitAuthorizedTrakt") retrofit: Retrofit,
  ): AuthorizedTraktRemoteDataSource =
    AuthorizedTraktApi(
      usersService = retrofit.create(TraktUsersService::class.java),
      syncService = retrofit.create(TraktSyncService::class.java),
      commentsService = retrofit.create(TraktCommentsService::class.java),
    )

  @Provides
  @SingleIn(AppScope::class)
  fun providesTraktTokenProvider(
    @Named("networkPreferences") sharedPreferences: SharedPreferences,
    @Named("okHttpBase") okHttpClient: OkHttpClient,
    moshi: Moshi,
  ): TokenProvider =
    TraktTokenProvider(
      sharedPreferences = sharedPreferences,
      moshi = moshi,
      okHttpClient = okHttpClient,
    )
}

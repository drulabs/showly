package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.BuildConfig
import com.michaldrabik.data_remote.tmdb.TmdbInterceptor
import com.michaldrabik.data_remote.trakt.interceptors.TraktAuthenticator
import com.michaldrabik.data_remote.trakt.interceptors.TraktAuthorizationInterceptor
import com.michaldrabik.data_remote.trakt.interceptors.TraktHeadersInterceptor
import com.michaldrabik.data_remote.trakt.interceptors.TraktRefreshTokenInterceptor
import com.michaldrabik.data_remote.trakt.interceptors.TraktRetryInterceptor
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.time.Duration
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object OkHttpModule {

  private val TIMEOUT_DURATION = Duration.ofSeconds(60)

  @Provides
  @SingleIn(AppScope::class)
  @Named("okHttpBase")
  fun providesBaseOkHttp(): OkHttpClient = createBaseOkHttpClient().build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("okHttpTrakt")
  fun providesTraktOkHttp(
    httpLoggingInterceptor: HttpLoggingInterceptor,
    traktHeadersInterceptor: TraktHeadersInterceptor,
    traktRetryInterceptor: TraktRetryInterceptor,
  ): OkHttpClient =
    createBaseOkHttpClient()
      .addInterceptor(traktHeadersInterceptor)
      .addInterceptor(traktRetryInterceptor)
      .addInterceptor(httpLoggingInterceptor)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("okHttpAuthorizedTrakt")
  fun providesAuthorizedTraktOkHttp(
    httpLoggingInterceptor: HttpLoggingInterceptor,
    traktAuthorizationInterceptor: TraktAuthorizationInterceptor,
    traktHeadersInterceptor: TraktHeadersInterceptor,
    traktRefreshTokenInterceptor: TraktRefreshTokenInterceptor,
    traktRetryInterceptor: TraktRetryInterceptor,
    traktAuthenticator: TraktAuthenticator,
  ): OkHttpClient =
    createBaseOkHttpClient()
      .addInterceptor(traktHeadersInterceptor)
      .addInterceptor(traktRefreshTokenInterceptor)
      .addInterceptor(traktAuthorizationInterceptor)
      .addInterceptor(traktRetryInterceptor)
      .addInterceptor(httpLoggingInterceptor)
      .authenticator(traktAuthenticator)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("okHttpTmdb")
  fun providesTmdbOkHttp(
    httpLoggingInterceptor: HttpLoggingInterceptor,
    tmdbInterceptor: TmdbInterceptor,
  ): OkHttpClient = createBaseOkHttpClient()
    .addInterceptor(tmdbInterceptor)
    .addInterceptor(httpLoggingInterceptor)
    .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("okHttpAws")
  fun providesAwsOkHttp(httpLoggingInterceptor: HttpLoggingInterceptor): OkHttpClient =
    createBaseOkHttpClient()
      .addInterceptor(httpLoggingInterceptor)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  fun providesHttpLoggingInterceptor(): HttpLoggingInterceptor =
    HttpLoggingInterceptor().apply {
      level = when {
        BuildConfig.DEBUG -> HttpLoggingInterceptor.Level.BODY
        else -> HttpLoggingInterceptor.Level.NONE
      }
    }

  private fun createBaseOkHttpClient() =
    OkHttpClient
      .Builder()
      .writeTimeout(TIMEOUT_DURATION)
      .readTimeout(TIMEOUT_DURATION)
      .callTimeout(TIMEOUT_DURATION)
}

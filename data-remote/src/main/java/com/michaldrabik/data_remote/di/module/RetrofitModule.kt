package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.Config.AWS_BASE_URL
import com.michaldrabik.data_remote.Config.TMDB_BASE_URL
import com.michaldrabik.data_remote.Config.TRAKT_BASE_URL
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object RetrofitModule {

  @Provides
  @SingleIn(AppScope::class)
  @Named("retrofitTrakt")
  fun providesTraktRetrofit(
    @Named("okHttpTrakt") okHttpClient: OkHttpClient,
    moshi: Moshi,
  ): Retrofit =
    Retrofit
      .Builder()
      .client(okHttpClient)
      .addConverterFactory(MoshiConverterFactory.create(moshi))
      .baseUrl(TRAKT_BASE_URL)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("retrofitAuthorizedTrakt")
  fun providesAuthorizedTraktRetrofit(
    @Named("okHttpAuthorizedTrakt") okHttpClient: OkHttpClient,
    moshi: Moshi,
  ): Retrofit =
    Retrofit
      .Builder()
      .client(okHttpClient)
      .addConverterFactory(MoshiConverterFactory.create(moshi))
      .baseUrl(TRAKT_BASE_URL)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("retrofitTmdb")
  fun providesTmdbRetrofit(
    @Named("okHttpTmdb") okHttpClient: OkHttpClient,
    moshi: Moshi,
  ): Retrofit =
    Retrofit
      .Builder()
      .client(okHttpClient)
      .addConverterFactory(MoshiConverterFactory.create(moshi))
      .baseUrl(TMDB_BASE_URL)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  @Named("retrofitAws")
  fun providesAwsRetrofit(
    @Named("okHttpAws") okHttpClient: OkHttpClient,
    moshi: Moshi,
  ): Retrofit =
    Retrofit
      .Builder()
      .client(okHttpClient)
      .addConverterFactory(MoshiConverterFactory.create(moshi))
      .baseUrl(AWS_BASE_URL)
      .build()

  @Provides
  @SingleIn(AppScope::class)
  fun providesMoshiFactory(moshi: Moshi): MoshiConverterFactory =
    MoshiConverterFactory
      .create(moshi)

  @Provides
  @SingleIn(AppScope::class)
  fun providesMoshi(): Moshi =
    Moshi
      .Builder()
      .addLast(KotlinJsonAdapterFactory())
      .build()
}

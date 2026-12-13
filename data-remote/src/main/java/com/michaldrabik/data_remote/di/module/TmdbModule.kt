package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.tmdb.TmdbInterceptor
import com.michaldrabik.data_remote.tmdb.TmdbRemoteDataSource
import com.michaldrabik.data_remote.tmdb.api.TmdbApi
import com.michaldrabik.data_remote.tmdb.api.TmdbService
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import retrofit2.Retrofit
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object TmdbModule {

  @Provides
  @SingleIn(AppScope::class)
  fun providesTmdbApi(
    @Named("retrofitTmdb") retrofit: Retrofit,
  ): TmdbRemoteDataSource = TmdbApi(retrofit.create(TmdbService::class.java))

  @Provides
  @SingleIn(AppScope::class)
  fun providesTmdbInterceptor(): TmdbInterceptor = TmdbInterceptor()
}

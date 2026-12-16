package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.aws.AwsRemoteDataSource
import com.michaldrabik.data_remote.aws.api.AwsApi
import com.michaldrabik.data_remote.aws.api.AwsService
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import retrofit2.Retrofit
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
object AwsModule {

  @Provides
  @SingleIn(AppScope::class)
  fun providesAwsApi(
    @Named("retrofitAws") retrofit: Retrofit,
  ): AwsRemoteDataSource = AwsApi(retrofit.create(AwsService::class.java))
}

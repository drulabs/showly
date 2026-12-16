package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.MainRemoteDataSource
import com.michaldrabik.data_remote.RemoteDataSource
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
abstract class RemoteDataModule {

  @Binds
  @Singleton
  internal abstract fun providesRemoteDataSource(source: MainRemoteDataSource): RemoteDataSource
}

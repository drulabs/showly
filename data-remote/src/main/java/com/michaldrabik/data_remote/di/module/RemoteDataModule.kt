package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.MainRemoteDataSource
import com.michaldrabik.data_remote.RemoteDataSource
import dagger.Binds
import dagger.Module

@Module
abstract class RemoteDataModule {

  // MainRemoteDataSource owns the singleton lifetime; the alias inherits it.
  @Binds
  internal abstract fun providesRemoteDataSource(source: MainRemoteDataSource): RemoteDataSource
}

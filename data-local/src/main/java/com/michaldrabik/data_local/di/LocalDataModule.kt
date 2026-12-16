package com.michaldrabik.data_local.di

import com.michaldrabik.data_local.LocalDataSource
import com.michaldrabik.data_local.MainLocalDataSource
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
abstract class LocalDataModule {

  @Binds
  @Singleton
  internal abstract fun providesLocalDataSource(source: MainLocalDataSource): LocalDataSource
}

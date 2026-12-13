package com.michaldrabik.data_local.di

import com.michaldrabik.data_local.LocalDataSource
import com.michaldrabik.data_local.MainLocalDataSource
import dagger.Binds
import dagger.Module

@Module
abstract class LocalDataModule {

  // MainLocalDataSource already owns the singleton lifetime; Metro aliases inherit it.
  @Binds
  internal abstract fun providesLocalDataSource(source: MainLocalDataSource): LocalDataSource
}

package com.michaldrabik.data_local.di

import android.content.Context
import androidx.room.Room
import com.michaldrabik.data_local.database.AppDatabase
import com.michaldrabik.data_local.database.migrations.DATABASE_NAME
import com.michaldrabik.data_local.database.migrations.Migrations
import com.michaldrabik.data_local.utilities.TransactionsProvider
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext
import timber.log.Timber
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@BindingContainer
class StorageModule {

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesDatabase(
    @ApplicationContext context: Context,
    migrations: Migrations,
  ): AppDatabase {
    Timber.d("Creating database...")
    return Room
      .databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java,
        DATABASE_NAME,
      ).apply {
        migrations.getAll().forEach { addMigrations(it) }
      }.build()
  }

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesMigrations(
    @ApplicationContext context: Context,
  ): Migrations = Migrations(context)

  @Provides
  @SingleIn(AppScope::class)
  internal fun providesTransactions(database: AppDatabase): TransactionsProvider = TransactionsProvider(database)
}

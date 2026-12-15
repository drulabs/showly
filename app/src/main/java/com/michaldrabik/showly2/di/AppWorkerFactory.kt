package com.michaldrabik.showly2.di

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import com.michaldrabik.ui_backup.features.export.workers.BackupExportScheduleWorker
import com.michaldrabik.ui_base.sync.ShowsMoviesSyncWorker
import com.michaldrabik.ui_base.trakt.TraktSyncWorker
import com.michaldrabik.ui_base.trakt.quicksync.QuickSyncWorker
import dev.zacsweers.metro.Inject
import javax.inject.Provider

class AppWorkerFactory @Inject constructor(
  private val worker0: Provider<BackupExportScheduleWorker.Factory>,
  private val worker1: Provider<ShowsMoviesSyncWorker.Factory>,
  private val worker2: Provider<TraktSyncWorker.Factory>,
  private val worker3: Provider<QuickSyncWorker.Factory>,
) : WorkerFactory() {

  override fun createWorker(
    appContext: Context,
    workerClassName: String,
    workerParameters: WorkerParameters,
  ): ListenableWorker? =
    when (workerClassName) {
      BackupExportScheduleWorker::class.java.name -> worker0.get().create(appContext, workerParameters)
      ShowsMoviesSyncWorker::class.java.name -> worker1.get().create(appContext, workerParameters)
      TraktSyncWorker::class.java.name -> worker2.get().create(appContext, workerParameters)
      QuickSyncWorker::class.java.name -> worker3.get().create(appContext, workerParameters)
      else -> null
    }
}

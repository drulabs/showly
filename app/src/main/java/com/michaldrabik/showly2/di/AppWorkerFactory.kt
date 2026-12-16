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

class AppWorkerFactory @Inject constructor(
  private val worker0: () -> BackupExportScheduleWorker.Factory,
  private val worker1: () -> ShowsMoviesSyncWorker.Factory,
  private val worker2: () -> TraktSyncWorker.Factory,
  private val worker3: () -> QuickSyncWorker.Factory,
) : WorkerFactory() {

  override fun createWorker(
    appContext: Context,
    workerClassName: String,
    workerParameters: WorkerParameters,
  ): ListenableWorker? =
    when (workerClassName) {
      BackupExportScheduleWorker::class.java.name -> worker0().create(appContext, workerParameters)
      ShowsMoviesSyncWorker::class.java.name -> worker1().create(appContext, workerParameters)
      TraktSyncWorker::class.java.name -> worker2().create(appContext, workerParameters)
      QuickSyncWorker::class.java.name -> worker3().create(appContext, workerParameters)
      else -> null
    }
}

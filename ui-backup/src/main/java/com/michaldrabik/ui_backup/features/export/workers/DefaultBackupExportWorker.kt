package com.michaldrabik.ui_backup.features.export.workers

import com.michaldrabik.common.extensions.dateIsoStringFromMillis
import com.michaldrabik.common.extensions.nowUtcMillis
import com.michaldrabik.ui_backup.BackupConfig.SCHEME_PLATFORM
import com.michaldrabik.ui_backup.BackupConfig.SCHEME_VERSION
import com.michaldrabik.ui_backup.features.export.runners.BackupExportListsRunner
import com.michaldrabik.ui_backup.features.export.runners.BackupExportMoviesRunner
import com.michaldrabik.ui_backup.features.export.runners.BackupExportShowsRunner
import com.michaldrabik.ui_backup.model.BackupScheme
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
internal class DefaultBackupExportWorker @Inject constructor(
  private val exportShowsRunner: BackupExportShowsRunner,
  private val exportMoviesRunner: BackupExportMoviesRunner,
  private val exportListsRunner: BackupExportListsRunner,
) : BackupExportWorker {

  override suspend fun run(): BackupScheme {
    val exportShows = exportShowsRunner.run()
    val exportMovies = exportMoviesRunner.run()
    val exportLists = exportListsRunner.run()

    return BackupScheme(
      version = SCHEME_VERSION,
      platform = SCHEME_PLATFORM,
      createdAt = dateIsoStringFromMillis(nowUtcMillis()),
      shows = exportShows,
      movies = exportMovies,
      lists = exportLists,
    )
  }
}

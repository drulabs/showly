package com.michaldrabik.ui_backup.di

import com.michaldrabik.ui_backup.features.export.workers.BackupExportWorker
import com.michaldrabik.ui_backup.features.export.workers.DefaultBackupExportWorker
import com.michaldrabik.ui_backup.features.import_.workers.BackupImportWorker
import com.michaldrabik.ui_backup.features.import_.workers.DefaultBackupImportWorker
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer

@BindingContainer
internal abstract class BackupBindingModule {

  @Binds
  abstract val DefaultBackupExportWorker.bindExportWorker: BackupExportWorker

  @Binds
  abstract val DefaultBackupImportWorker.bindImportWorker: BackupImportWorker
}

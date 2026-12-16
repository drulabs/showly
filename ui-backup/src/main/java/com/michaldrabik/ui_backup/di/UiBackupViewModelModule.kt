package com.michaldrabik.ui_backup.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiBackupViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.export.BackupExportViewModel::class)
  internal abstract val com.michaldrabik.ui_backup.features.export.BackupExportViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.import_.BackupImportViewModel::class)
  internal abstract val com.michaldrabik.ui_backup.features.import_.BackupImportViewModel.bind1: ViewModel
}

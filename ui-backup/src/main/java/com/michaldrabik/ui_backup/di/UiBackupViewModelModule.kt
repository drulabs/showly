package com.michaldrabik.ui_backup.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiBackupViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.export.BackupExportViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_backup.features.export.BackupExportViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.import_.BackupImportViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_backup.features.import_.BackupImportViewModel,
  ): ViewModel
}

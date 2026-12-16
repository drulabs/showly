package com.michaldrabik.ui_backup.di

import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.MembersInjector
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
object UiBackupAndroidModule {

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.export.BackupExportFragment::class)
  internal fun provide0(
    injector: MembersInjector<com.michaldrabik.ui_backup.features.export.BackupExportFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_backup.features.export.BackupExportFragment) }

  @Provides
  @IntoMap
  @ClassKey(com.michaldrabik.ui_backup.features.import_.BackupImportFragment::class)
  internal fun provide1(
    injector: MembersInjector<com.michaldrabik.ui_backup.features.import_.BackupImportFragment>,
  ): AndroidMembersInjector =
    AndroidMembersInjector { target -> injector.injectMembers(target as com.michaldrabik.ui_backup.features.import_.BackupImportFragment) }
}

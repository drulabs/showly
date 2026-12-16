package com.michaldrabik.ui_settings.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiSettingsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.SettingsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_settings.SettingsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel::class)
  internal abstract fun bind5(
    viewModel: com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel::class)
  internal abstract fun bind6(
    viewModel: com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel::class)
  internal abstract fun bind7(
    viewModel: com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel::class)
  internal abstract fun bind8(
    viewModel: com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel::class)
  internal abstract fun bind9(
    viewModel: com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel::class)
  internal abstract fun bind10(
    viewModel: com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel,
  ): ViewModel
}

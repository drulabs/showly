package com.michaldrabik.ui_settings.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiSettingsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.SettingsViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.SettingsViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.backup.SettingsBackupViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.general.SettingsGeneralViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.misc.SettingsMiscViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.notifications.SettingsNotificationsViewModel.bind4: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.spoilers.SettingsSpoilersViewModel.bind5: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.spoilers.episodes.SpoilersEpisodesViewModel.bind6: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.spoilers.movies.SpoilersMoviesViewModel.bind7: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.spoilers.shows.SpoilersShowsViewModel.bind8: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.trakt.SettingsTraktViewModel.bind9: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel::class)
  internal abstract val com.michaldrabik.ui_settings.sections.widgets.SettingsWidgetsViewModel.bind10: ViewModel
}

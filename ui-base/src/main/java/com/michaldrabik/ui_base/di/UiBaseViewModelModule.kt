package com.michaldrabik.ui_base.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiBaseViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel.bind1: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel.bind2: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.links.LinksViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.links.LinksViewModel.bind3: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel.bind4: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel.bind5: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel.bind6: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel::class)
  internal abstract val com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel.bind7: ViewModel
}

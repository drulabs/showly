package com.michaldrabik.ui_base.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiBaseViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_base.common.sheets.context_menu.movie.MovieContextMenuViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_base.common.sheets.context_menu.show.ShowContextMenuViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel::class)
  internal abstract fun bind2(
    viewModel: com.michaldrabik.ui_base.common.sheets.date_selection.DateSelectionViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.links.LinksViewModel::class)
  internal abstract fun bind3(
    viewModel: com.michaldrabik.ui_base.common.sheets.links.LinksViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel::class)
  internal abstract fun bind4(
    viewModel: com.michaldrabik.ui_base.common.sheets.ratings.RatingsSheetViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel::class)
  internal abstract fun bind5(
    viewModel: com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.RemoveTraktHiddenViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel::class)
  internal abstract fun bind6(
    viewModel: com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_progress.RemoveTraktProgressViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel::class)
  internal abstract fun bind7(
    viewModel: com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.RemoveTraktWatchlistViewModel,
  ): ViewModel
}

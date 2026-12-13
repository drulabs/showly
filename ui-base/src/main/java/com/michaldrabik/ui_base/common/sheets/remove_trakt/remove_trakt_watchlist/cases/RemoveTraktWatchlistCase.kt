package com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_watchlist.cases

import com.michaldrabik.data_remote.trakt.AuthorizedTraktRemoteDataSource
import com.michaldrabik.data_remote.trakt.model.SyncExportItem
import com.michaldrabik.data_remote.trakt.model.SyncExportRequest
import com.michaldrabik.repository.UserTraktManager
import com.michaldrabik.ui_base.common.sheets.remove_trakt.RemoveTraktBottomSheet.Mode
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class RemoveTraktWatchlistCase @Inject constructor(
  private val remoteSource: AuthorizedTraktRemoteDataSource,
  private val userManager: UserTraktManager,
) {

  suspend fun removeTraktWatchlist(
    traktIds: List<IdTrakt>,
    mode: Mode,
  ) {
    userManager.checkAuthorization()
    val items = traktIds.map { SyncExportItem.create(it.id) }

    val request = when (mode) {
      Mode.SHOW -> SyncExportRequest(shows = items)
      Mode.MOVIE -> SyncExportRequest(movies = items)
      else -> throw IllegalStateException()
    }

    remoteSource.postDeleteWatchlist(request)
  }
}

package com.michaldrabik.ui_base.common.sheets.remove_trakt.remove_trakt_hidden.cases

import com.michaldrabik.data_remote.trakt.AuthorizedTraktRemoteDataSource
import com.michaldrabik.data_remote.trakt.model.SyncExportItem
import com.michaldrabik.data_remote.trakt.model.SyncExportRequest
import com.michaldrabik.repository.UserTraktManager
import com.michaldrabik.ui_base.common.sheets.remove_trakt.RemoveTraktBottomSheet.Mode
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.delay
import dev.zacsweers.metro.Inject

private const val TRAKT_DELAY = 1500L

@SingleIn(ViewModelScope::class)
class RemoveTraktHiddenCase @Inject constructor(
  private val remoteSource: AuthorizedTraktRemoteDataSource,
  private val userManager: UserTraktManager,
) {

  suspend fun removeTraktHidden(
    traktIds: List<IdTrakt>,
    mode: Mode,
  ) {
    userManager.checkAuthorization()
    val items = traktIds.map { SyncExportItem.create(it.id) }

    when (mode) {
      Mode.SHOW -> {
        val request = SyncExportRequest(shows = items)
        remoteSource.deleteHiddenShow(request)
        delay(TRAKT_DELAY)
        remoteSource.deleteDroppedShow(request)
      }
      Mode.MOVIE -> {
        val request = SyncExportRequest(movies = items)
        remoteSource.deleteHiddenMovie(request)
      }
      else -> {
        throw IllegalStateException()
      }
    }
  }
}

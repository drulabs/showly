package com.michaldrabik.ui_base.common.sheets.context_menu.show.cases

import com.michaldrabik.repository.OnHoldItemsRepository
import com.michaldrabik.repository.PinnedItemsRepository
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.ui_model.Ids
import com.michaldrabik.ui_model.Show
import com.michaldrabik.common.di.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class ShowContextMenuPinnedCase @Inject constructor(
  private val pinnedItemsRepository: PinnedItemsRepository,
  private val onHoldItemsRepository: OnHoldItemsRepository,
) {

  fun addToTopPinned(traktId: IdTrakt) {
    val show = Show.EMPTY.copy(ids = Ids.EMPTY.copy(traktId))
    onHoldItemsRepository.removeItem(show)
    pinnedItemsRepository.addPinnedItem(show)
  }

  fun removeFromTopPinned(traktId: IdTrakt) {
    val show = Show.EMPTY.copy(ids = Ids.EMPTY.copy(traktId))
    pinnedItemsRepository.removePinnedItem(show)
  }
}

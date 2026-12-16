package com.michaldrabik.ui_progress_movies.progress.cases

import com.michaldrabik.repository.PinnedItemsRepository
import com.michaldrabik.ui_model.Movie
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ProgressMoviesPinnedCase @Inject constructor(
  private val pinnedItemsRepository: PinnedItemsRepository,
) {

  fun addPinnedItem(item: Movie) = pinnedItemsRepository.addPinnedItem(item)

  fun removePinnedItem(item: Movie) = pinnedItemsRepository.removePinnedItem(item)
}

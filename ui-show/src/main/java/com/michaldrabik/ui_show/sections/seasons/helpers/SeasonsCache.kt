package com.michaldrabik.ui_show.sections.seasons.helpers

import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.ui_show.sections.seasons.recycler.SeasonListItem
import java.util.Collections
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

/**
 * Helper memory cache of seasons for a current show details.
 */
@SingleIn(AppScope::class)
class SeasonsCache @Inject constructor() {

  private val seasonsCache = Collections.synchronizedMap(mutableMapOf<IdTrakt, SeasonsBundle?>())

  fun setSeasons(
    showId: IdTrakt,
    seasons: List<SeasonListItem>,
    areSeasonsLocal: Boolean,
  ) {
    seasonsCache[showId] = SeasonsBundle(seasons.toList(), areSeasonsLocal)
  }

  fun loadSeasons(showId: IdTrakt): List<SeasonListItem>? = seasonsCache[showId]?.seasons

  fun hasSeasons(showId: IdTrakt): Boolean = seasonsCache[showId]?.seasons != null

  fun areSeasonsLocal(showId: IdTrakt): Boolean = seasonsCache[showId]?.isLocal ?: false

  fun clear(showId: IdTrakt) {
    seasonsCache.remove(showId)
  }
}

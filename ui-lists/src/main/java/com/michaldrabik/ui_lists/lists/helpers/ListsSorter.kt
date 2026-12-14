package com.michaldrabik.ui_lists.lists.helpers

import com.michaldrabik.ui_model.CustomList
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortOrder.DATE_UPDATED
import com.michaldrabik.ui_model.SortOrder.NAME
import com.michaldrabik.ui_model.SortOrder.NEWEST
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.ui_model.SortType.ASCENDING
import com.michaldrabik.ui_model.SortType.DESCENDING
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class ListsSorter @Inject constructor() {

  fun sort(
    sortOrder: SortOrder,
    sortType: SortType,
  ) = when (sortType) {
    ASCENDING -> sortAscending(sortOrder)
    DESCENDING -> sortDescending(sortOrder)
  }

  private fun sortAscending(sortOrder: SortOrder): Comparator<CustomList> =
    when (sortOrder) {
      NAME -> compareBy { it.name }
      NEWEST -> compareBy { it.createdAt }
      DATE_UPDATED -> compareBy { it.updatedAt }
      else -> throw IllegalStateException("Invalid sort order")
    }

  private fun sortDescending(sortOrder: SortOrder): Comparator<CustomList> =
    when (sortOrder) {
      NAME -> compareByDescending { it.name }
      NEWEST -> compareByDescending { it.createdAt }
      DATE_UPDATED -> compareByDescending { it.updatedAt }
      else -> throw IllegalStateException("Invalid sort order")
    }
}

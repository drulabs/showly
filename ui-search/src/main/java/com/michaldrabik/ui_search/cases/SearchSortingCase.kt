package com.michaldrabik.ui_search.cases

import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.ui_search.recycler.SearchListItem
import com.michaldrabik.ui_search.utilities.SearchOptions
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import java.util.Locale
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class SearchSortingCase @Inject constructor() {

  fun sort(searchOptions: SearchOptions) =
    when (searchOptions.sortType) {
      SortType.ASCENDING -> sortAscending(searchOptions.sortOrder)
      SortType.DESCENDING -> sortDescending(searchOptions.sortOrder)
    }

  private fun sortAscending(sortOrder: SortOrder) =
    when (sortOrder) {
      SortOrder.RANK -> compareBy<SearchListItem> { it.order }
      SortOrder.NAME -> compareBy { getTitle(it) }
      SortOrder.NEWEST -> compareBy { it.year }
      else -> throw IllegalStateException("Invalid sort order")
    }

  private fun sortDescending(sortOrder: SortOrder) =
    when (sortOrder) {
      SortOrder.RANK -> compareByDescending<SearchListItem> { it.order }
      SortOrder.NAME -> compareByDescending { getTitle(it) }
      SortOrder.NEWEST -> compareByDescending { it.year }
      else -> throw IllegalStateException("Invalid sort order")
    }

  private fun getTitle(item: SearchListItem): String {
    val translatedTitle =
      if (item.translation?.hasTitle == true) {
        item.translation.title
      } else {
        item.title
      }
    return translatedTitle.uppercase(Locale.ROOT)
  }
}

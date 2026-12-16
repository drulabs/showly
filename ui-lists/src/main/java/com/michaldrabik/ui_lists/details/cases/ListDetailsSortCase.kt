package com.michaldrabik.ui_lists.details.cases

import com.michaldrabik.common.Mode
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.common.extensions.nowUtcMillis
import com.michaldrabik.data_local.LocalDataSource
import com.michaldrabik.repository.mappers.Mappers
import com.michaldrabik.ui_model.CustomList
import com.michaldrabik.ui_model.SortOrder
import com.michaldrabik.ui_model.SortType
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class ListDetailsSortCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val localSource: LocalDataSource,
  private val mappers: Mappers,
) {

  suspend fun setSortOrder(
    listId: Long,
    sortOrder: SortOrder,
    sortType: SortType,
  ): CustomList =
    withContext(dispatchers.IO) {
      localSource.customLists.updateSortByLocal(
        listId,
        sortOrder.slug,
        sortType.slug,
        nowUtcMillis(),
      )
      val list = localSource.customLists.getById(listId)!!
      mappers.customList.fromDatabase(list)
    }

  suspend fun setFilterTypes(
    listId: Long,
    types: List<Mode>,
  ): CustomList =
    withContext(dispatchers.IO) {
      localSource.customLists.updateFilterTypeLocal(
        listId,
        types.joinToString(",") { it.type },
        nowUtcMillis(),
      )
      val list = localSource.customLists.getById(listId)!!
      mappers.customList.fromDatabase(list)
    }
}

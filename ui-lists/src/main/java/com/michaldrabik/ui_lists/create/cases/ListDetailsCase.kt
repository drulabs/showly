package com.michaldrabik.ui_lists.create.cases

import com.michaldrabik.repository.ListsRepository
import com.michaldrabik.common.di.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class ListDetailsCase @Inject constructor(
  private val listsRepository: ListsRepository,
) {

  suspend fun loadDetails(id: Long) = listsRepository.loadById(id)
}

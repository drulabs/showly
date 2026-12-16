package com.michaldrabik.ui_movie.sections.collections.details.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.movies.MovieCollectionsRepository
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.ui_movie.sections.collections.details.recycler.MovieDetailsCollectionItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class MovieDetailsCollectionDetailsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val collectionsRepository: MovieCollectionsRepository,
) {

  suspend fun loadCollection(collectionId: IdTrakt): MovieDetailsCollectionItem.HeaderItem =
    withContext(dispatchers.IO) {
      val collection = collectionsRepository.loadCollection(collectionId)
        ?: throw Error("Requested collection must be available at this point")

      return@withContext MovieDetailsCollectionItem.HeaderItem(
        title = collection.name,
        description = collection.description,
      )
    }
}

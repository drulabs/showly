package com.michaldrabik.ui_people.gallery.cases

import com.michaldrabik.repository.images.PeopleImagesProvider
import com.michaldrabik.ui_model.IdTmdb
import com.michaldrabik.ui_model.Image
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class PersonGalleryImagesCase @Inject constructor(
  private val imagesProvider: PeopleImagesProvider,
) {

  suspend fun loadImages(id: IdTmdb): List<Image> {
    val initial = imagesProvider.loadCachedImage(id)
    val images = imagesProvider.loadImages(id).filter { it.fileUrl != initial?.fileUrl }
    return (listOf(initial) + images).filterNotNull()
  }
}

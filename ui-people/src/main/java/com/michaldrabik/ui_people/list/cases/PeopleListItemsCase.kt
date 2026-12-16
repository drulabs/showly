package com.michaldrabik.ui_people.list.cases

import com.michaldrabik.common.Mode
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.PeopleRepository
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.ui_model.Ids
import com.michaldrabik.ui_model.Person
import com.michaldrabik.ui_people.list.recycler.PeopleListItem
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class PeopleListItemsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val peopleRepository: PeopleRepository,
) {

  suspend fun loadPeople(
    idTrakt: IdTrakt,
    mode: Mode,
    department: Person.Department,
  ): List<PeopleListItem.PersonItem> =
    withContext(dispatchers.IO) {
      val ids = Ids.EMPTY.copy(trakt = idTrakt)
      val people: Map<Person.Department, List<Person>> = when (mode) {
        Mode.SHOWS -> peopleRepository.loadAllForShow(ids)
        Mode.MOVIES -> peopleRepository.loadAllForMovie(ids)
      }
      people.getOrDefault(department, emptyList()).map {
        PeopleListItem.PersonItem(it)
      }
    }
}

package com.michaldrabik.ui_people.details.cases

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.PeopleRepository
import com.michaldrabik.ui_base.dates.DateFormatProvider
import com.michaldrabik.ui_model.Person
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class PersonDetailsLoadCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val peopleRepository: PeopleRepository,
  private val dateFormatProvider: DateFormatProvider,
) {

  suspend fun loadDetails(person: Person) =
    withContext(dispatchers.IO) {
      peopleRepository
        .loadDetails(person)
        .copy(characters = person.characters)
    }

  fun loadDateFormat() = dateFormatProvider.loadShortDayFormat()
}

package com.michaldrabik.ui_base.events

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import timber.log.Timber
import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class EventsManager @Inject constructor() {

  private val _events = MutableSharedFlow<Event>(extraBufferCapacity = 10)
  val events = _events.asSharedFlow()

  suspend fun sendEvent(event: Event) {
    _events.emit(event)
    Timber.d("Event emitted: $event")
  }
}

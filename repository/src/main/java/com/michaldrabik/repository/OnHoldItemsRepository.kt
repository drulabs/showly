package com.michaldrabik.repository

import android.content.SharedPreferences
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.ui_model.Show
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class OnHoldItemsRepository @Inject constructor(
  @param:Named("progressOnHoldPreferences") private val sharedPreferences: SharedPreferences,
) {

  fun getAll(): List<IdTrakt> = sharedPreferences.all.keys.map { IdTrakt(it.toLong()) }

  fun addItem(show: Show) = addItem(IdTrakt(show.traktId))

  fun addItem(showId: IdTrakt) = sharedPreferences.edit().putLong(showId.id.toString(), showId.id).apply()

  fun removeItem(show: Show) = sharedPreferences.edit().remove(show.traktId.toString()).apply()

  fun isOnHold(show: Show) = sharedPreferences.contains(show.traktId.toString())
}

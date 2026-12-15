package com.michaldrabik.repository.settings

import android.content.SharedPreferences
import com.michaldrabik.repository.utilities.StringPreference
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Named
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class SettingsSyncRepository @Inject constructor(
  @param:Named("syncPreferences") private var preferences: SharedPreferences,
) {

  companion object Key {
    private const val ACTIVITY_SHOWS_HIDDEN_AT = "ACTIVITY_SHOWS_HIDDEN_AT"
    private const val ACTIVITY_SHOWS_WATCHLISTED_AT = "ACTIVITY_SHOWS_WATCHLISTED_AT"
    private const val ACTIVITY_MOVIES_WATCHED_AT = "ACTIVITY_MOVIES_WATCHED_AT"
    private const val ACTIVITY_MOVIES_HIDDEN_AT = "ACTIVITY_MOVIES_HIDDEN_AT"
    private const val ACTIVITY_MOVIES_WATCHLISTED_AT = "ACTIVITY_MOVIES_WATCHLISTED_AT"
    private const val ACTIVITY_LISTS_UPDATED_AT = "ACTIVITY_LISTS_UPDATED_AT"
    private const val ACTIVITY_EPISODES_WATCHED_AT = "ACTIVITY_EPISODES_WATCHED_AT"
  }

  var activityShowsHiddenAt: String by StringPreference(preferences, ACTIVITY_SHOWS_HIDDEN_AT, "")
  var activityShowsWatchlistedAt: String by StringPreference(preferences, ACTIVITY_SHOWS_WATCHLISTED_AT, "")

  var activityMoviesWatchedAt by StringPreference(preferences, ACTIVITY_MOVIES_WATCHED_AT, "")
  var activityMoviesHiddenAt by StringPreference(preferences, ACTIVITY_MOVIES_HIDDEN_AT, "")
  var activityMoviesWatchlistedAt by StringPreference(preferences, ACTIVITY_MOVIES_WATCHLISTED_AT, "")

  var activityEpisodesWatchedAt by StringPreference(preferences, ACTIVITY_EPISODES_WATCHED_AT, "")
  var activityListsUpdatedAt by StringPreference(preferences, ACTIVITY_LISTS_UPDATED_AT, "")
}

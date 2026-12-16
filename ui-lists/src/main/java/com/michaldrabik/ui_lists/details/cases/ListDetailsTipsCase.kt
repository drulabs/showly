package com.michaldrabik.ui_lists.details.cases

import android.content.SharedPreferences
import com.michaldrabik.ui_model.Tip
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Named

@SingleIn(ViewModelScope::class)
class ListDetailsTipsCase @Inject constructor(
  @param:Named("tipsPreferences") private val sharedPreferences: SharedPreferences,
) {

  fun isTipShown(tip: Tip) = sharedPreferences.getBoolean(tip.name, false)

  fun setTipShown(tip: Tip) {
    sharedPreferences.edit().putBoolean(tip.name, true).apply()
  }
}

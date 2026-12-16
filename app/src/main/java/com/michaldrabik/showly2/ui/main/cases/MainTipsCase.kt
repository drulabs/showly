package com.michaldrabik.showly2.ui.main.cases

import android.content.SharedPreferences
import com.michaldrabik.common.Config
import com.michaldrabik.showly2.BuildConfig
import com.michaldrabik.ui_model.Tip
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Named

@SingleIn(ViewModelScope::class)
class MainTipsCase @Inject constructor(
  @param:Named("tipsPreferences") private val sharedPreferences: SharedPreferences,
) {

  fun isTipShown(tip: Tip) =
    when {
      BuildConfig.DEBUG -> !Config.SHOW_TIPS || sharedPreferences.getBoolean(tip.name, false)
      else -> sharedPreferences.getBoolean(tip.name, false)
    }

  fun setTipShown(tip: Tip) {
    sharedPreferences.edit().putBoolean(tip.name, true).apply()
  }
}

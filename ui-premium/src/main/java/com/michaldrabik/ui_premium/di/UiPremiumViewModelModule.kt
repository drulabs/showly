package com.michaldrabik.ui_premium.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiPremiumViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_premium.PremiumViewModel::class)
  internal abstract val com.michaldrabik.ui_premium.PremiumViewModel.bind0: ViewModel
}

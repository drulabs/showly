package com.michaldrabik.ui_premium.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiPremiumViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_premium.PremiumViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_premium.PremiumViewModel,
  ): ViewModel
}

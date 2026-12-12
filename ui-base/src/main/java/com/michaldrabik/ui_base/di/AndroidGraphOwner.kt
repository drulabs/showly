package com.michaldrabik.ui_base.di

import androidx.lifecycle.ViewModelProvider

/** Application graph access for Android-created objects. */
interface AndroidGraphOwner {
  val viewModelFactory: ViewModelProvider.Factory

  fun injectAndroid(target: Any)
}

/** A typed Dagger members injector adapted at a module boundary. */
fun interface AndroidMembersInjector {
  fun inject(target: Any)
}

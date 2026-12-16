package com.michaldrabik.ui_discover_movies.di

import android.content.Context
import com.michaldrabik.ui_base.utilities.extensions.isTablet
import com.michaldrabik.ui_discover_movies.helpers.itemtype.ImageTypeProvider
import com.michaldrabik.ui_discover_movies.helpers.itemtype.PhoneImageTypeProvider
import com.michaldrabik.ui_discover_movies.helpers.itemtype.TabletImageTypeProvider
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import com.michaldrabik.common.di.ApplicationContext

@BindingContainer
class DiscoverMoviesModule {

  @Provides
  internal fun providesItemTypeProvider(
    @ApplicationContext context: Context,
  ): ImageTypeProvider =
    if (context.isTablet()) {
      TabletImageTypeProvider()
    } else {
      PhoneImageTypeProvider()
    }
}

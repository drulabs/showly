package com.michaldrabik.ui_discover_movies.di

import android.content.Context
import com.michaldrabik.ui_base.utilities.extensions.isTablet
import com.michaldrabik.ui_discover_movies.helpers.itemtype.ImageTypeProvider
import com.michaldrabik.ui_discover_movies.helpers.itemtype.PhoneImageTypeProvider
import com.michaldrabik.ui_discover_movies.helpers.itemtype.TabletImageTypeProvider
import dagger.Module
import dagger.Provides
import com.michaldrabik.common.di.ApplicationContext

@Module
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

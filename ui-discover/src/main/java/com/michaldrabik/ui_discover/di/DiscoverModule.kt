package com.michaldrabik.ui_discover.di

import android.content.Context
import com.michaldrabik.ui_base.utilities.extensions.isTablet
import com.michaldrabik.ui_discover.helpers.itemtype.ImageTypeProvider
import com.michaldrabik.ui_discover.helpers.itemtype.PhoneImageTypeProvider
import com.michaldrabik.ui_discover.helpers.itemtype.TabletImageTypeProvider
import dagger.Module
import dagger.Provides
import com.michaldrabik.common.di.ApplicationContext

@Module
class DiscoverModule {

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

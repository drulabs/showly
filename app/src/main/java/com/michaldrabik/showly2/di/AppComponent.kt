package com.michaldrabik.showly2.di

import android.content.Context
import com.michaldrabik.common.di.ApplicationContext
import com.michaldrabik.showly2.App
import com.michaldrabik.ui_base.di.AndroidMembersInjector
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import javax.inject.Provider
import javax.inject.Singleton

@Singleton
@DependencyGraph(
  scope = com.michaldrabik.common.di.AppScope::class,
  bindingContainers = [
    com.michaldrabik.common.di.CommonModule::class,
    com.michaldrabik.showly2.di.module.PreferencesModule::class,
    com.michaldrabik.showly2.di.module.ServicesModule::class,
    com.michaldrabik.showly2.di.module.WorkModule::class,
    com.michaldrabik.data_local.di.LocalDataModule::class,
    com.michaldrabik.data_local.di.SourcesModule::class,
    com.michaldrabik.data_local.di.StorageModule::class,
    com.michaldrabik.data_remote.di.module.AwsModule::class,
    com.michaldrabik.data_remote.di.module.OkHttpModule::class,
    com.michaldrabik.data_remote.di.module.PreferencesModule::class,
    com.michaldrabik.data_remote.di.module.RemoteDataModule::class,
    com.michaldrabik.data_remote.di.module.RetrofitModule::class,
    com.michaldrabik.data_remote.di.module.TmdbModule::class,
    com.michaldrabik.data_remote.di.module.TraktModule::class,
    com.michaldrabik.ui_backup.di.BackupModule::class,
    com.michaldrabik.ui_discover_movies.di.DiscoverMoviesModule::class,
    com.michaldrabik.ui_discover.di.DiscoverModule::class,
    com.michaldrabik.showly2.di.AppAndroidModule::class,
    com.michaldrabik.ui_discover.di.UiDiscoverAndroidModule::class,
    com.michaldrabik.ui_backup.di.UiBackupAndroidModule::class,
    com.michaldrabik.ui_lists.di.UiListsAndroidModule::class,
    com.michaldrabik.ui_my_movies.di.UiMyMoviesAndroidModule::class,
    com.michaldrabik.ui_my_shows.di.UiMyShowsAndroidModule::class,
    com.michaldrabik.ui_progress_movies.di.UiProgressMoviesAndroidModule::class,
    com.michaldrabik.ui_progress.di.UiProgressAndroidModule::class,
    com.michaldrabik.ui_search.di.UiSearchAndroidModule::class,
    com.michaldrabik.ui_settings.di.UiSettingsAndroidModule::class,
    com.michaldrabik.ui_show.di.UiShowAndroidModule::class,
    com.michaldrabik.ui_trakt_sync.di.UiTraktSyncAndroidModule::class,
    com.michaldrabik.ui_widgets.di.UiWidgetsAndroidModule::class,
  ],
)
interface AppComponent {

  fun inject(app: App)

  fun workerFactory(): AppWorkerFactory

  fun viewModelComponentFactory(): ViewModelComponent.Factory

  fun androidInjectors(): Map<Class<*>, @JvmSuppressWildcards Provider<AndroidMembersInjector>>

  @DependencyGraph.Factory
  interface Factory {
    fun create(
      @Provides @ApplicationContext context: Context,
    ): AppComponent
  }
}

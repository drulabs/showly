# Discovery record: Showly

Status: complete for handwritten indexed Kotlin/build scope; implementation pending. Snapshot: clean starting commit 26a32b54ca75600fb242ac98e0c1b0a754d093e5 plus documentation only.

## Counting and scope

336 unique handwritten Kotlin files contain 364 Hilt import occurrences. File-category counts overlap: 79 HiltViewModel, 93 AndroidEntryPoint (1 Activity, 82 Fragment/sheet, 4 widget receivers, 6 services), 4 HiltWorker, 139 ViewModelScoped files, 17 InstallIn modules, 13 ApplicationContext files, 1 application. These are source inventory counts, not executed tests/coverage. Original locations/import occurrences are preserved in baseline-hilt-imports.txt. Every file below lists its relevant sites and replacement responsibility; IDs remain stable after conversion.

No indexed custom components, retained/activity/fragment/service/view scopes, entry-point accessor APIs, ActivityContext, Hilt test rules/replacements or Hilt shrinker configuration found. Local tests and DAO instrumentation tests exist, with ordinary runner and manually constructed dependencies. No Hilt test graph to replace. No lock/dependency guard files identified. Search exclusions proved unreliable; generated/build trees and .modernization history are classified separately. Indexed searches cannot establish inaccessible/ignored external files; no such runtime source has been identified. No module flavors or included builds observed; debug/release types in Android modules.

## Owners and lifetime proposal

| Owner | Existing responsibility | Replacement and creation/disposal |
| --- | --- | --- |
| Application/process | Singleton modules, repositories, storage/network/work services | One lazy AppComponent owned by App; synchronized construction after attach, available before onCreate if Configuration.Provider requested; process lifetime |
| ViewModel | 139 scoped case files; 79 ViewModels; two SavedStateHandle consumers | New ViewModelComponent for each factory create, with handle derived from original CreationExtras; case sharing inside that child; AndroidX retains ViewModel by existing store/key; child dependencies released with ViewModel references |
| Activity | MainActivity fields and default VM factory | Inject before super.onCreate; factory delegates to application graph without retaining Activity |
| Fragment/sheet | 82 Hilt hosts; some fields; parent-fragment stores | BaseFragment/BaseBottomSheetFragment default factory; members injected before super.onAttach only where needed; leave all owner lambdas, keys and arguments unchanged |
| Widget receiver | 4 subclasses inherit settings field | BaseWidgetProvider inject before super.onReceive dispatch; same application singleton settings |
| Service | 4 RemoteViews services, 2 JobIntentServices | Inject before super.onCreate; retain existing callbacks and coroutine disposal |
| Worker | 4 AssistedInject constructors | Fresh assisted workers by exact original class name; unknown name returns null; lazy factory providers; schedules, input, unique work and persisted identity unchanged |

Saved-state consumers: CommentsViewModel (ARG_OPTIONS) and ShowDetailsEpisodesViewModel (ARG_OPTIONS). No additional retained owner is needed by observed bindings. AppScopeProvider/WidgetsProvider remain App contracts. WorkManagerInitializer is already removed selectively in app manifest; keep manifest and on-demand configuration. Avoid app-component creation → WorkManager resolution → configuration recursion by constructing the graph lazily and resolving worker factory without requesting WorkManager.

## Module matrix

One primary assignment per included module (31 total). Foundations add only common qualifier/scope; common module assembly/build cleanup is necessary cross-batch integration in the atomic integration batch. Combining shared services/features/root avoids duplicate singleton roots and temporary scope adapters across 139 case files. No intermediate mixed-root binary will be built or presented as runnable.

| Module | Dependencies | Observed Hilt files | Risk Hilt/connectivity/variation/state | Primary batch |
| --- | --- | ---: | --- | --- |
| app | :common, :data-remote, :data-local, :repository, :ui-base, :ui-backup, :ui-model, :ui-navigation, :ui-trakt-sync, :ui-discover, :ui-discover-movies, :ui-episodes, :ui-comments, :ui-lists, :ui-show, :ui-movie, :ui-gallery, :ui-my-shows, :ui-my-movies, :ui-search, :ui-statistics, :ui-statistics-movies, :ui-settings, :ui-progress, :ui-progress-movies, :ui-premium, :ui-widgets | 14 | 2/2/0/2 | Atomic integration |
| common | none | 1 | 1/2/0/1 | Foundation + integration edits |
| common-test | :common | 0 | 0/1/0/0 | Verification only |
| data-local | none | 3 | 1/2/0/1 | Atomic integration |
| data-remote | none | 7 | 1/2/0/1 | Atomic integration |
| repository | :common, :data-remote, :data-local, :ui-model | 0 | 0/2/0/0 | Atomic integration |
| ui-backup | :common, :data-local, :data-remote, :repository, :ui-base, :ui-model | 6 | 2/1/0/2 | Atomic integration |
| ui-base | :common, :data-remote, :data-local, :ui-model, :ui-navigation, :repository | 41 | 2/2/0/2 | Atomic integration |
| ui-comments | :common, :data-remote, :ui-base, :ui-model, :repository, :ui-navigation | 7 | 2/1/0/2 | Atomic integration |
| ui-discover | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 12 | 2/1/0/2 | Atomic integration |
| ui-discover-movies | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 9 | 2/1/0/2 | Atomic integration |
| ui-episodes | :common, :data-local, :data-remote, :ui-base, :ui-navigation, :repository, :ui-model, :ui-comments | 5 | 2/1/0/2 | Atomic integration |
| ui-gallery | :common, :ui-base, :repository, :ui-model, :ui-navigation | 3 | 2/1/0/2 | Atomic integration |
| ui-lists | :common, :data-local, :data-remote, :ui-base, :repository, :ui-model, :ui-navigation | 18 | 2/1/0/2 | Atomic integration |
| ui-model | :common | 0 | 0/1/0/0 | Verification only |
| ui-movie | :common, :data-local, :data-remote, :repository, :ui-base, :ui-model, :ui-people, :ui-navigation, :ui-comments, :ui-streamings | 30 | 2/1/0/2 | Atomic integration |
| ui-my-movies | :common, :ui-base, :repository, :ui-model, :ui-navigation | 20 | 2/1/0/2 | Atomic integration |
| ui-my-shows | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 27 | 2/1/0/2 | Atomic integration |
| ui-navigation | none | 0 | 0/1/0/0 | Verification only |
| ui-people | :common, :data-local, :data-remote, :ui-base, :ui-navigation, :ui-model, :repository | 13 | 2/1/0/2 | Atomic integration |
| ui-premium | :common, :data-local, :data-remote, :ui-base, :ui-model, :ui-navigation, :repository | 2 | 2/1/0/2 | Atomic integration |
| ui-progress | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation, :ui-episodes | 13 | 2/1/0/2 | Atomic integration |
| ui-progress-movies | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 8 | 2/1/0/2 | Atomic integration |
| ui-search | :common, :data-remote, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 9 | 2/1/0/2 | Atomic integration |
| ui-settings | :common, :data-local, :data-remote, :repository, :ui-base, :ui-backup, :ui-model, :ui-navigation | 30 | 2/1/0/2 | Atomic integration |
| ui-show | :common, :data-local, :data-remote, :repository, :ui-base, :ui-model, :ui-navigation, :ui-episodes, :ui-comments, :ui-streamings, :ui-people | 40 | 2/1/0/2 | Atomic integration |
| ui-statistics | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 3 | 2/1/0/2 | Atomic integration |
| ui-statistics-movies | :common, :data-local, :ui-base, :repository, :ui-model, :ui-navigation | 3 | 2/1/0/2 | Atomic integration |
| ui-streamings | :common, :ui-base, :ui-model | 0 | 0/1/0/0 | Atomic integration |
| ui-trakt-sync | :common, :data-remote, :ui-base, :repository, :ui-model | 2 | 2/1/0/2 | Atomic integration |
| ui-widgets | :common, :ui-base, :repository, :ui-model, :ui-episodes, :ui-progress, :ui-progress-movies | 10 | 2/1/0/2 | Atomic integration |

Environment variation is scored 0 for no flavor/test graph alternatives, while debug/release compilation remains required. Shared test helpers are verification only. Runtime-state score reflects scoped services/VM/worker integration rather than source size. Detailed Gradle dependencies were read from all 32 build scripts (root plus 31 modules).

## Dependency audit and safe removal

| Declaration | Direct consumers | Replacement / removal condition |
| --- | --- | --- |
| com.google.dagger:hilt-android:2.60.1 | 28 module implementation declarations | dagger:2.60.1 once all Hilt APIs replaced |
| com.google.dagger:hilt-compiler:2.60.1 | same 28 ksp declarations | dagger-compiler:2.60.1 for Inject/modules/assisted/component generation |
| com.google.dagger.hilt.android plugin | root apply-false and 27 applied modules | remove when no generated Android integration required |
| androidx.hilt:hilt-work:1.4.0 | app, ui-base, ui-backup | custom WorkerFactory + assisted factories |
| androidx.hilt:hilt-compiler:1.4.0 | app, ui-base, ui-backup ksp | ordinary Dagger handles assisted generation |
| catalog hilt version | Hilt runtime/compiler/plugin only before change | rename to dagger and retain 2.60.1; do not delete shared replacement version |
| hilt-compiler/hiltWork version keys | AndroidX Hilt only | remove after 3 consumer declarations removed |
| KSP plugin | root-wide and per-module; Room in data-local | retain plugin and Room processor; no processing-backend migration |

Resolved runtime/compile/test/processor classpaths will be audited after actual cleanup; declaration absence is not resolved-dependency evidence. Production/test source sets use the same graph modules; no fake graph replacements were discovered.

## Baseline and verification

`./gradlew :app:assembleDebug testDebugUnitTest --console=plain` passed in 1m26s: 941 actionable tasks, 801 executed, 140 up-to-date. This is invocation/task evidence, not an executed test count. Baseline command/result summary is preserved in [report.md](report.md); the verbose raw build log was removed at the user's request. Prior prerequisite runtime evidence is recorded in the parent prerequisite report; no new baseline device smoke check yet.

Next checks: same debug build/test invocation, release compilation, focused lifecycle factory/scoping/worker tests, test APK compilation, source/configuration audit and resolved app debug/release runtime, debug compile/test and KSP processor classpaths. Concrete journeys: relaunch existing data; Discover/Search → show/movie details → related/season/comments → Back; settings change/restart; owner recreation; widgets; sync/backup scheduling. No data clearing or external backend mutations just for validation.

## Retention ledger

No bridges introduced. Existing Hilt dependencies remain until the atomic integration batch replaces their last consumers. Foundation types are additive and unused until cutover. No open graph-ownership decision blocks implementation; runtime/manual evidence remains pending.

## Stable source inventory

### H001: app/src/main/java/com/michaldrabik/showly2/App.kt

Replacement: Lazy application-owned component; inject before first settings access; factory available for early WorkManager configuration; Nested assisted factory and application WorkerFactory; preserve persisted class and routing.

- 7: import androidx.hilt.work.HiltWorkerFactory
- 19: import dagger.hilt.android.HiltAndroidApp
- 27: @HiltAndroidApp

### H002: app/src/main/java/com/michaldrabik/showly2/di/module/PreferencesModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.android.qualifiers.ApplicationContext
- 9: import dagger.hilt.components.SingletonComponent
- 14: @InstallIn(SingletonComponent::class)
- 21: @ApplicationContext context: Context,
- 32: @ApplicationContext context: Context,
- 43: @ApplicationContext context: Context,
- 54: @ApplicationContext context: Context,
- 65: @ApplicationContext context: Context,
- 76: @ApplicationContext context: Context,
- 87: @ApplicationContext context: Context,

### H003: app/src/main/java/com/michaldrabik/showly2/di/module/ServicesModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.android.qualifiers.ApplicationContext
- 9: import dagger.hilt.components.SingletonComponent
- 13: @InstallIn(SingletonComponent::class)
- 19: @ApplicationContext context: Context,

### H004: app/src/main/java/com/michaldrabik/showly2/di/module/WorkModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.android.qualifiers.ApplicationContext
- 9: import dagger.hilt.components.SingletonComponent
- 13: @InstallIn(SingletonComponent::class)
- 19: @ApplicationContext context: Context,

### H005: app/src/main/java/com/michaldrabik/showly2/ui/main/MainActivity.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 63: import dagger.hilt.android.AndroidEntryPoint
- 71: @AndroidEntryPoint

### H006: app/src/main/java/com/michaldrabik/showly2/ui/main/MainViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 28: import dagger.hilt.android.lifecycle.HiltViewModel
- 37: @HiltViewModel

### H007: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainAnnouncementsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H008: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainBackupCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H009: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainClearingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H010: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainInitialsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child; Project-owned qualifier bound to application context.

- 17: import dagger.hilt.android.qualifiers.ApplicationContext
- 18: import dagger.hilt.android.scopes.ViewModelScoped
- 24: @ViewModelScoped
- 26: @ApplicationContext private val context: Context,

### H011: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainModesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H012: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTipsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H013: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/MainTraktCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H014: app/src/main/java/com/michaldrabik/showly2/ui/main/cases/deeplink/MainDeepLinksCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H015: common/src/main/java/com/michaldrabik/common/di/CommonBindingModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.components.SingletonComponent
- 11: @InstallIn(SingletonComponent::class)

### H016: data-local/src/main/java/com/michaldrabik/data_local/di/LocalDataModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.components.SingletonComponent
- 12: @InstallIn(SingletonComponent::class)

### H017: data-local/src/main/java/com/michaldrabik/data_local/di/SourcesModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 47: import dagger.hilt.InstallIn
- 48: import dagger.hilt.components.SingletonComponent
- 52: @InstallIn(SingletonComponent::class)

### H018: data-local/src/main/java/com/michaldrabik/data_local/di/StorageModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 11: import dagger.hilt.InstallIn
- 12: import dagger.hilt.android.qualifiers.ApplicationContext
- 13: import dagger.hilt.components.SingletonComponent
- 18: @InstallIn(SingletonComponent::class)
- 24: @ApplicationContext context: Context,
- 41: @ApplicationContext context: Context,

### H019: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/AwsModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 8: import dagger.hilt.InstallIn
- 9: import dagger.hilt.components.SingletonComponent
- 15: @InstallIn(SingletonComponent::class)

### H020: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/OkHttpModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 12: import dagger.hilt.InstallIn
- 13: import dagger.hilt.components.SingletonComponent
- 21: @InstallIn(SingletonComponent::class)

### H021: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/PreferencesModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.android.qualifiers.ApplicationContext
- 9: import dagger.hilt.components.SingletonComponent
- 14: @InstallIn(SingletonComponent::class)
- 21: @ApplicationContext context: Context,

### H022: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RemoteDataModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 7: import dagger.hilt.InstallIn
- 8: import dagger.hilt.components.SingletonComponent
- 12: @InstallIn(SingletonComponent::class)

### H023: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/RetrofitModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 10: import dagger.hilt.InstallIn
- 11: import dagger.hilt.components.SingletonComponent
- 19: @InstallIn(SingletonComponent::class)

### H024: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TmdbModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 9: import dagger.hilt.InstallIn
- 10: import dagger.hilt.components.SingletonComponent
- 16: @InstallIn(SingletonComponent::class)

### H025: data-remote/src/main/java/com/michaldrabik/data_remote/di/module/TraktModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 21: import dagger.hilt.InstallIn
- 22: import dagger.hilt.components.SingletonComponent
- 29: @InstallIn(SingletonComponent::class)

### H026: ui-backup/src/main/java/com/michaldrabik/ui_backup/di/BackupBindingModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent.

- 9: import dagger.hilt.InstallIn
- 10: import dagger.hilt.components.SingletonComponent
- 13: @InstallIn(SingletonComponent::class)

### H027: ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 33: import dagger.hilt.android.AndroidEntryPoint
- 38: @AndroidEntryPoint

### H028: ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 20: import dagger.hilt.android.lifecycle.HiltViewModel
- 29: @HiltViewModel

### H029: ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/workers/BackupExportScheduleWorker.kt

Replacement: Nested assisted factory and application WorkerFactory; preserve persisted class and routing.

- 9: import androidx.hilt.work.HiltWorker
- 33: @HiltWorker

### H030: ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 28: import dagger.hilt.android.AndroidEntryPoint
- 33: @AndroidEntryPoint

### H031: ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 17: import dagger.hilt.android.lifecycle.HiltViewModel
- 29: @HiltViewModel

### H032: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 30: import dagger.hilt.android.AndroidEntryPoint
- 34: @AndroidEntryPoint

### H033: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/MovieContextMenuViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 25: import dagger.hilt.android.lifecycle.HiltViewModel
- 36: @HiltViewModel

### H034: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuHiddenCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 13: import dagger.hilt.android.scopes.ViewModelScoped
- 19: @ViewModelScoped

### H035: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuLoadItemCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 14: import dagger.hilt.android.scopes.ViewModelScoped
- 19: @ViewModelScoped

### H036: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuMyMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 19: @ViewModelScoped

### H037: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuPinnedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H038: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/movie/cases/MovieContextMenuWatchlistCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 18: @ViewModelScoped

### H039: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 25: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H040: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/ShowContextMenuViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 28: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H041: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuHiddenCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 17: import dagger.hilt.android.scopes.ViewModelScoped
- 23: @ViewModelScoped

### H042: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuLoadItemCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 14: import dagger.hilt.android.scopes.ViewModelScoped
- 19: @ViewModelScoped

### H043: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuMyShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 17: import dagger.hilt.android.scopes.ViewModelScoped
- 25: @ViewModelScoped

### H044: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuOnHoldCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 14: @ViewModelScoped

### H045: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuPinnedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H046: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/context_menu/show/cases/ShowContextMenuWatchlistCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 15: import dagger.hilt.android.scopes.ViewModelScoped
- 21: @ViewModelScoped

### H047: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 31: import dagger.hilt.android.AndroidEntryPoint
- 37: @AndroidEntryPoint

### H048: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/date_selection/DateSelectionViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 6: import dagger.hilt.android.lifecycle.HiltViewModel
- 13: @HiltViewModel

### H049: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 23: import dagger.hilt.android.AndroidEntryPoint
- 26: @AndroidEntryPoint

### H050: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/links/LinksViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 6: import dagger.hilt.android.lifecycle.HiltViewModel
- 9: @HiltViewModel

### H051: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 29: @AndroidEntryPoint

### H052: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/RatingsSheetViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 21: import dagger.hilt.android.lifecycle.HiltViewModel
- 29: @HiltViewModel

### H053: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsEpisodeCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H054: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsMovieCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H055: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsSeasonCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H056: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/ratings/cases/RatingsShowCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H057: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 21: import dagger.hilt.android.AndroidEntryPoint
- 23: @AndroidEntryPoint

### H058: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/RemoveTraktHiddenViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 13: import dagger.hilt.android.lifecycle.HiltViewModel
- 21: @HiltViewModel

### H059: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_hidden/cases/RemoveTraktHiddenCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H060: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 21: import dagger.hilt.android.AndroidEntryPoint
- 23: @AndroidEntryPoint

### H061: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/RemoveTraktProgressViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 13: import dagger.hilt.android.lifecycle.HiltViewModel
- 21: @HiltViewModel

### H062: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_progress/cases/RemoveTraktProgressCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H063: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 20: import dagger.hilt.android.AndroidEntryPoint
- 22: @AndroidEntryPoint

### H064: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/RemoveTraktWatchlistViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 13: import dagger.hilt.android.lifecycle.HiltViewModel
- 21: @HiltViewModel

### H065: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/remove_trakt/remove_trakt_watchlist/cases/RemoveTraktWatchlistCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H066: ui-base/src/main/java/com/michaldrabik/ui_base/common/sheets/sort_order/SortOrderBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 29: import dagger.hilt.android.AndroidEntryPoint
- 31: @AndroidEntryPoint

### H067: ui-base/src/main/java/com/michaldrabik/ui_base/notifications/AnnouncementManager.kt

Replacement: Project-owned qualifier bound to application context.

- 18: import dagger.hilt.android.qualifiers.ApplicationContext
- 27: @ApplicationContext private val context: Context,

### H068: ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/MovieAnnouncementScheduler.kt

Replacement: Project-owned qualifier bound to application context.

- 22: import dagger.hilt.android.qualifiers.ApplicationContext
- 30: @ApplicationContext private val context: Context,

### H069: ui-base/src/main/java/com/michaldrabik/ui_base/notifications/schedulers/ShowAnnouncementScheduler.kt

Replacement: Project-owned qualifier bound to application context.

- 22: import dagger.hilt.android.qualifiers.ApplicationContext
- 30: @ApplicationContext private val context: Context,

### H070: ui-base/src/main/java/com/michaldrabik/ui_base/sync/ShowsMoviesSyncWorker.kt

Replacement: Nested assisted factory and application WorkerFactory; preserve persisted class and routing.

- 4: import androidx.hilt.work.HiltWorker
- 24: @HiltWorker

### H071: ui-base/src/main/java/com/michaldrabik/ui_base/trakt/TraktSyncWorker.kt

Replacement: Nested assisted factory and application WorkerFactory; preserve persisted class and routing.

- 12: import androidx.hilt.work.HiltWorker
- 57: @HiltWorker

### H072: ui-base/src/main/java/com/michaldrabik/ui_base/trakt/quicksync/QuickSyncWorker.kt

Replacement: Nested assisted factory and application WorkerFactory; preserve persisted class and routing.

- 12: import androidx.hilt.work.HiltWorker
- 46: @HiltWorker

### H073: ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 52: import dagger.hilt.android.AndroidEntryPoint
- 56: @AndroidEntryPoint

### H074: ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 25: import dagger.hilt.android.lifecycle.HiltViewModel
- 36: @HiltViewModel

### H075: ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/DeleteCommentCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H076: ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadCommentsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H077: ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadRepliesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H078: ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 31: import dagger.hilt.android.AndroidEntryPoint
- 33: @AndroidEntryPoint

### H079: ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 25: import dagger.hilt.android.lifecycle.HiltViewModel
- 33: @HiltViewModel

### H080: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 39: import dagger.hilt.android.AndroidEntryPoint
- 42: @AndroidEntryPoint

### H081: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 27: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H082: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child; Project-owned qualifier bound to application context.

- 9: import dagger.hilt.android.qualifiers.ApplicationContext
- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped
- 17: @ApplicationContext private val context: Context,

### H083: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 16: import dagger.hilt.android.scopes.ViewModelScoped
- 23: @ViewModelScoped

### H084: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/DiscoverMoviesModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 10: import dagger.hilt.InstallIn
- 11: import dagger.hilt.android.qualifiers.ApplicationContext
- 12: import dagger.hilt.components.SingletonComponent
- 15: @InstallIn(SingletonComponent::class)
- 20: @ApplicationContext context: Context,

### H085: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H086: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H087: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H088: ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H089: ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 44: import dagger.hilt.android.AndroidEntryPoint
- 47: @AndroidEntryPoint

### H090: ui-discover/src/main/java/com/michaldrabik/ui_discover/DiscoverViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 27: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H091: ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child; Project-owned qualifier bound to application context.

- 9: import dagger.hilt.android.qualifiers.ApplicationContext
- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped
- 17: @ApplicationContext private val context: Context,

### H092: ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 21: import dagger.hilt.android.scopes.ViewModelScoped
- 28: @ViewModelScoped

### H093: ui-discover/src/main/java/com/michaldrabik/ui_discover/cases/DiscoverTwitterCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 4: import dagger.hilt.android.scopes.ViewModelScoped
- 7: @ViewModelScoped

### H094: ui-discover/src/main/java/com/michaldrabik/ui_discover/di/DiscoverModule.kt

Replacement: Explicit ordinary module inclusion in AppComponent; Project-owned qualifier bound to application context.

- 10: import dagger.hilt.InstallIn
- 11: import dagger.hilt.android.qualifiers.ApplicationContext
- 12: import dagger.hilt.components.SingletonComponent
- 15: @InstallIn(SingletonComponent::class)
- 20: @ApplicationContext context: Context,

### H095: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H096: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/feed/DiscoverFiltersFeedViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H097: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H098: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/genres/DiscoverFiltersGenresViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H099: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 27: import dagger.hilt.android.AndroidEntryPoint
- 30: @AndroidEntryPoint

### H100: ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H101: ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 67: import dagger.hilt.android.AndroidEntryPoint
- 74: @AndroidEntryPoint

### H102: ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 34: import dagger.hilt.android.lifecycle.HiltViewModel
- 46: @HiltViewModel

### H103: ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsSeasonCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H104: ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsWatchedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H105: ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/links/EpisodeLinksBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 20: import dagger.hilt.android.AndroidEntryPoint
- 23: @AndroidEntryPoint

### H106: ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 44: import dagger.hilt.android.AndroidEntryPoint
- 49: @AndroidEntryPoint

### H107: ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 14: import dagger.hilt.android.lifecycle.HiltViewModel
- 22: @HiltViewModel

### H108: ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/cases/ArtLoadImagesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 15: import dagger.hilt.android.scopes.ViewModelScoped
- 18: @ViewModelScoped

### H109: ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 25: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H110: ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H111: ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/CreateListCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 16: import dagger.hilt.android.scopes.ViewModelScoped
- 20: @ViewModelScoped

### H112: ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/ListDetailsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 4: import dagger.hilt.android.scopes.ViewModelScoped
- 7: @ViewModelScoped

### H113: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 72: import dagger.hilt.android.AndroidEntryPoint
- 75: @AndroidEntryPoint

### H114: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 31: import dagger.hilt.android.lifecycle.HiltViewModel
- 40: @HiltViewModel

### H115: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsItemsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 32: import dagger.hilt.android.scopes.ViewModelScoped
- 42: @ViewModelScoped

### H116: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 16: import dagger.hilt.android.scopes.ViewModelScoped
- 20: @ViewModelScoped

### H117: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsSortCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H118: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H119: ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H120: ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 65: import dagger.hilt.android.AndroidEntryPoint
- 68: @AndroidEntryPoint

### H121: ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 24: import dagger.hilt.android.lifecycle.HiltViewModel
- 34: @HiltViewModel

### H122: ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/MainListsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 20: import dagger.hilt.android.scopes.ViewModelScoped
- 26: @ViewModelScoped

### H123: ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/SortOrderListsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H124: ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 37: import dagger.hilt.android.AndroidEntryPoint
- 41: @AndroidEntryPoint

### H125: ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 10: import dagger.hilt.android.lifecycle.HiltViewModel
- 19: @HiltViewModel

### H126: ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/cases/ManageListsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 14: @ViewModelScoped

### H127: ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 90: import dagger.hilt.android.AndroidEntryPoint
- 97: @AndroidEntryPoint

### H128: ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 45: import dagger.hilt.android.lifecycle.HiltViewModel
- 57: @HiltViewModel

### H129: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsHiddenCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 14: @ViewModelScoped

### H130: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsListsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H131: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H132: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMyMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H133: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsTranslationCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H134: ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsWatchlistCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H135: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 42: import dagger.hilt.android.AndroidEntryPoint
- 44: @AndroidEntryPoint

### H136: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 20: import dagger.hilt.android.lifecycle.HiltViewModel
- 30: @HiltViewModel

### H137: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionDetailsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H138: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionImagesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H139: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 16: import dagger.hilt.android.scopes.ViewModelScoped
- 22: @ViewModelScoped

### H140: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H141: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 29: import dagger.hilt.android.AndroidEntryPoint
- 31: @AndroidEntryPoint

### H142: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 15: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H143: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/cases/MovieDetailsCollectionsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H144: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 36: import dagger.hilt.android.AndroidEntryPoint
- 38: @AndroidEntryPoint

### H145: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 25: @HiltViewModel

### H146: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/cases/MovieDetailsPeopleCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H147: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 18: import dagger.hilt.android.AndroidEntryPoint
- 20: @AndroidEntryPoint

### H148: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H149: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H150: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingSpoilersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H151: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H152: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 17: import dagger.hilt.android.lifecycle.HiltViewModel
- 26: @HiltViewModel

### H153: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/cases/MovieDetailsRelatedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H154: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H155: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 10: import dagger.hilt.android.lifecycle.HiltViewModel
- 18: @HiltViewModel

### H156: ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/cases/MovieDetailsStreamingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H157: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 28: import dagger.hilt.android.AndroidEntryPoint
- 30: @AndroidEntryPoint

### H158: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H159: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 49: import dagger.hilt.android.AndroidEntryPoint
- 52: @AndroidEntryPoint

### H160: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 26: import dagger.hilt.android.lifecycle.HiltViewModel
- 37: @HiltViewModel

### H161: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenLoadMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 22: import dagger.hilt.android.scopes.ViewModelScoped
- 30: @ViewModelScoped

### H162: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H163: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenSortOrderCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H164: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 42: import dagger.hilt.android.AndroidEntryPoint
- 44: @AndroidEntryPoint

### H165: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 19: @HiltViewModel

### H166: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 51: import dagger.hilt.android.AndroidEntryPoint
- 54: @AndroidEntryPoint

### H167: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 36: import dagger.hilt.android.lifecycle.HiltViewModel
- 51: @HiltViewModel

### H168: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesLoadCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 18: import dagger.hilt.android.scopes.ViewModelScoped
- 22: @ViewModelScoped

### H169: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H170: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesSortingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H171: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 50: import dagger.hilt.android.AndroidEntryPoint
- 53: @AndroidEntryPoint

### H172: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 28: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H173: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 8: @ViewModelScoped

### H174: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistLoadMoviesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 19: import dagger.hilt.android.scopes.ViewModelScoped
- 27: @ViewModelScoped

### H175: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H176: ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistSortOrderCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H177: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 28: import dagger.hilt.android.AndroidEntryPoint
- 30: @AndroidEntryPoint

### H178: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H179: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 29: import dagger.hilt.android.AndroidEntryPoint
- 32: @AndroidEntryPoint

### H180: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H181: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 53: import dagger.hilt.android.AndroidEntryPoint
- 56: @AndroidEntryPoint

### H182: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 27: import dagger.hilt.android.lifecycle.HiltViewModel
- 38: @HiltViewModel

### H183: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenLoadShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 21: import dagger.hilt.android.scopes.ViewModelScoped
- 29: @ViewModelScoped

### H184: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H185: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenSortOrderCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H186: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H187: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 42: import dagger.hilt.android.AndroidEntryPoint
- 44: @AndroidEntryPoint

### H188: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 19: @HiltViewModel

### H189: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 56: import dagger.hilt.android.AndroidEntryPoint
- 59: @AndroidEntryPoint

### H190: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 36: import dagger.hilt.android.lifecycle.HiltViewModel
- 50: @HiltViewModel

### H191: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsLoadShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 17: import dagger.hilt.android.scopes.ViewModelScoped
- 21: @ViewModelScoped

### H192: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H193: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsSortingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H194: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H195: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 28: import dagger.hilt.android.AndroidEntryPoint
- 30: @AndroidEntryPoint

### H196: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 12: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H197: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 54: import dagger.hilt.android.AndroidEntryPoint
- 57: @AndroidEntryPoint

### H198: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 28: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H199: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 8: @ViewModelScoped

### H200: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistLoadShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 19: import dagger.hilt.android.scopes.ViewModelScoped
- 27: @ViewModelScoped

### H201: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H202: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistSortOrderCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H203: ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H204: ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 46: import dagger.hilt.android.AndroidEntryPoint
- 48: @AndroidEntryPoint

### H205: ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 23: import dagger.hilt.android.lifecycle.HiltViewModel
- 34: @HiltViewModel

### H206: ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsCreditsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 21: import dagger.hilt.android.scopes.ViewModelScoped
- 27: @ViewModelScoped

### H207: ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsImagesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H208: ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsLoadCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H209: ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H210: ui-people/src/main/java/com/michaldrabik/ui_people/details/links/PersonLinksBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 20: import dagger.hilt.android.AndroidEntryPoint
- 23: @AndroidEntryPoint

### H211: ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 25: import dagger.hilt.android.AndroidEntryPoint
- 27: @AndroidEntryPoint

### H212: ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 9: import dagger.hilt.android.lifecycle.HiltViewModel
- 17: @HiltViewModel

### H213: ui-people/src/main/java/com/michaldrabik/ui_people/gallery/cases/PersonGalleryImagesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H214: ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 34: import dagger.hilt.android.AndroidEntryPoint
- 36: @AndroidEntryPoint

### H215: ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 19: @HiltViewModel

### H216: ui-people/src/main/java/com/michaldrabik/ui_people/list/cases/PeopleListItemsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 14: @ViewModelScoped

### H217: ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 14: import dagger.hilt.android.AndroidEntryPoint
- 16: @AndroidEntryPoint

### H218: ui-premium/src/main/java/com/michaldrabik/ui_premium/PremiumViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 6: import dagger.hilt.android.lifecycle.HiltViewModel
- 13: @HiltViewModel

### H219: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 33: import dagger.hilt.android.AndroidEntryPoint
- 37: @AndroidEntryPoint

### H220: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 26: @HiltViewModel

### H221: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 46: import dagger.hilt.android.AndroidEntryPoint
- 50: @AndroidEntryPoint

### H222: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 17: import dagger.hilt.android.lifecycle.HiltViewModel
- 26: @HiltViewModel

### H223: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 61: import dagger.hilt.android.AndroidEntryPoint
- 72: @AndroidEntryPoint

### H224: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 28: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H225: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesPinnedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 8: @ViewModelScoped

### H226: ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesSortCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H227: ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 37: import dagger.hilt.android.AndroidEntryPoint
- 41: @AndroidEntryPoint

### H228: ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 22: import dagger.hilt.android.lifecycle.HiltViewModel
- 33: @HiltViewModel

### H229: ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 39: import dagger.hilt.android.AndroidEntryPoint
- 43: @AndroidEntryPoint

### H230: ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 18: import dagger.hilt.android.lifecycle.HiltViewModel
- 30: @HiltViewModel

### H231: ui-progress/src/main/java/com/michaldrabik/ui_progress/history/filters/HistoryPeriodFilterBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H232: ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 55: import dagger.hilt.android.AndroidEntryPoint
- 58: @AndroidEntryPoint

### H233: ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 23: import dagger.hilt.android.lifecycle.HiltViewModel
- 33: @HiltViewModel

### H234: ui-progress/src/main/java/com/michaldrabik/ui_progress/main/cases/ProgressMainEpisodesCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H235: ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 63: import dagger.hilt.android.AndroidEntryPoint
- 74: @AndroidEntryPoint

### H236: ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 29: import dagger.hilt.android.lifecycle.HiltViewModel
- 40: @HiltViewModel

### H237: ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 4: import dagger.hilt.android.scopes.ViewModelScoped
- 7: @ViewModelScoped

### H238: ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressHeadersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 5: import dagger.hilt.android.scopes.ViewModelScoped
- 8: @ViewModelScoped

### H239: ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressSortOrderCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 9: @ViewModelScoped

### H240: ui-search/src/main/java/com/michaldrabik/ui_search/SearchFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 58: import dagger.hilt.android.AndroidEntryPoint
- 61: @AndroidEntryPoint

### H241: ui-search/src/main/java/com/michaldrabik/ui_search/SearchViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 30: import dagger.hilt.android.lifecycle.HiltViewModel
- 39: @HiltViewModel

### H242: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchFiltersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H243: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchInvalidateItemCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H244: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchQueryCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 19: import dagger.hilt.android.scopes.ViewModelScoped
- 26: @ViewModelScoped

### H245: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchRecentsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H246: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSortingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H247: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSuggestionsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 21: import dagger.hilt.android.scopes.ViewModelScoped
- 28: @ViewModelScoped

### H248: ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchTranslationsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H249: ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 27: import dagger.hilt.android.AndroidEntryPoint
- 29: @AndroidEntryPoint

### H250: ui-settings/src/main/java/com/michaldrabik/ui_settings/SettingsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 9: import dagger.hilt.android.lifecycle.HiltViewModel
- 16: @HiltViewModel

### H251: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 11: import dagger.hilt.android.AndroidEntryPoint
- 13: @AndroidEntryPoint

### H252: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/backup/SettingsBackupViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 4: import dagger.hilt.android.lifecycle.HiltViewModel
- 7: @HiltViewModel

### H253: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 34: import dagger.hilt.android.AndroidEntryPoint
- 36: @AndroidEntryPoint

### H254: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/SettingsGeneralViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 19: import dagger.hilt.android.lifecycle.HiltViewModel
- 27: @HiltViewModel

### H255: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 19: import dagger.hilt.android.scopes.ViewModelScoped
- 23: @ViewModelScoped

### H256: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/general/cases/SettingsGeneralStreamingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H257: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 20: import dagger.hilt.android.AndroidEntryPoint
- 22: @AndroidEntryPoint

### H258: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/SettingsMiscViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 14: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H259: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscCacheCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H260: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/misc/cases/SettingsMiscUserCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 4: import dagger.hilt.android.scopes.ViewModelScoped
- 7: @ViewModelScoped

### H261: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 25: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H262: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/SettingsNotificationsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 14: import dagger.hilt.android.lifecycle.HiltViewModel
- 22: @HiltViewModel

### H263: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/notifications/cases/SettingsNotificationsMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H264: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 14: import dagger.hilt.android.AndroidEntryPoint
- 16: @AndroidEntryPoint

### H265: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/SettingsSpoilersViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 8: import dagger.hilt.android.lifecycle.HiltViewModel
- 16: @HiltViewModel

### H266: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 16: import dagger.hilt.android.AndroidEntryPoint
- 18: @AndroidEntryPoint

### H267: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/episodes/SpoilersEpisodesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 7: import dagger.hilt.android.lifecycle.HiltViewModel
- 15: @HiltViewModel

### H268: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H269: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/movies/SpoilersMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 7: import dagger.hilt.android.lifecycle.HiltViewModel
- 15: @HiltViewModel

### H270: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsBottomSheet.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H271: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/spoilers/shows/SpoilersShowsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 7: import dagger.hilt.android.lifecycle.HiltViewModel
- 15: @HiltViewModel

### H272: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 34: import dagger.hilt.android.AndroidEntryPoint
- 37: @AndroidEntryPoint

### H273: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/SettingsTraktViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 24: import dagger.hilt.android.lifecycle.HiltViewModel
- 32: @HiltViewModel

### H274: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 13: import dagger.hilt.android.scopes.ViewModelScoped
- 17: @ViewModelScoped

### H275: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/trakt/cases/SettingsTraktMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H276: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 15: import dagger.hilt.android.AndroidEntryPoint
- 17: @AndroidEntryPoint

### H277: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/SettingsWidgetsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 19: @HiltViewModel

### H278: ui-settings/src/main/java/com/michaldrabik/ui_settings/sections/widgets/cases/SettingsWidgetsMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H279: ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 81: import dagger.hilt.android.AndroidEntryPoint
- 86: @AndroidEntryPoint

### H280: ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 41: import dagger.hilt.android.lifecycle.HiltViewModel
- 54: @HiltViewModel

### H281: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsHiddenCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 14: import dagger.hilt.android.scopes.ViewModelScoped
- 18: @ViewModelScoped

### H282: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsListsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H283: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMainCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H284: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMyShowsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 14: import dagger.hilt.android.scopes.ViewModelScoped
- 22: @ViewModelScoped

### H285: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsTranslationCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H286: ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsWatchlistCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H287: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 51: import dagger.hilt.android.AndroidEntryPoint
- 56: @AndroidEntryPoint

### H288: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 35: import dagger.hilt.android.lifecycle.HiltViewModel
- 50: @HiltViewModel

### H289: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesAnnouncementsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H290: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesLoadShowCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H291: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesMarkWatchedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H292: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesRatingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H293: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetEpisodeWatchedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 10: import dagger.hilt.android.scopes.ViewModelScoped
- 14: @ViewModelScoped

### H294: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetSeasonWatchedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H295: ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesTranslationCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H296: ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 23: import dagger.hilt.android.AndroidEntryPoint
- 26: @AndroidEntryPoint

### H297: ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 16: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H298: ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsNextEpisodeCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 12: @ViewModelScoped

### H299: ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsTranslationCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 9: import dagger.hilt.android.scopes.ViewModelScoped
- 13: @ViewModelScoped

### H300: ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsWatchedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H301: ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 36: import dagger.hilt.android.AndroidEntryPoint
- 38: @AndroidEntryPoint

### H302: ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 15: import dagger.hilt.android.lifecycle.HiltViewModel
- 24: @HiltViewModel

### H303: ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/cases/ShowDetailsPeopleCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 7: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H304: ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H305: ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H306: ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H307: ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingSpoilersCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 16: @ViewModelScoped

### H308: ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 28: @AndroidEntryPoint

### H309: ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 17: import dagger.hilt.android.lifecycle.HiltViewModel
- 26: @HiltViewModel

### H310: ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/cases/ShowDetailsRelatedCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 6: import dagger.hilt.android.scopes.ViewModelScoped
- 10: @ViewModelScoped

### H311: ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 47: import dagger.hilt.android.AndroidEntryPoint
- 51: @AndroidEntryPoint

### H312: ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 25: import dagger.hilt.android.lifecycle.HiltViewModel
- 34: @HiltViewModel

### H313: ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsLoadSeasonsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 21: import dagger.hilt.android.scopes.ViewModelScoped
- 28: @ViewModelScoped

### H314: ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsQuickProgressCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 12: import dagger.hilt.android.scopes.ViewModelScoped
- 18: @ViewModelScoped

### H315: ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsWatchedSeasonCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H316: ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 17: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H317: ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 10: import dagger.hilt.android.lifecycle.HiltViewModel
- 18: @HiltViewModel

### H318: ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/cases/ShowDetailsStreamingCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 11: import dagger.hilt.android.scopes.ViewModelScoped
- 15: @ViewModelScoped

### H319: ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 19: import dagger.hilt.android.AndroidEntryPoint
- 22: @AndroidEntryPoint

### H320: ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 11: import dagger.hilt.android.lifecycle.HiltViewModel
- 20: @HiltViewModel

### H321: ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/cases/StatisticsMoviesLoadRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H322: ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 19: import dagger.hilt.android.AndroidEntryPoint
- 22: @AndroidEntryPoint

### H323: ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 22: import dagger.hilt.android.lifecycle.HiltViewModel
- 31: @HiltViewModel

### H324: ui-statistics/src/main/java/com/michaldrabik/ui_statistics/cases/StatisticsLoadRatingsCase.kt

Replacement: Project-owned equal-lifetime scope on the ViewModel child.

- 8: import dagger.hilt.android.scopes.ViewModelScoped
- 11: @ViewModelScoped

### H325: ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncFragment.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 36: import dagger.hilt.android.AndroidEntryPoint
- 39: @AndroidEntryPoint

### H326: ui-trakt-sync/src/main/java/com/michaldrabik/ui_trakt_sync/TraktSyncViewModel.kt

Replacement: Provider map in a fresh ViewModel-scoped child; AndroidX retains store/key/extras.

- 36: import dagger.hilt.android.lifecycle.HiltViewModel
- 46: @HiltViewModel

### H327: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetProvider.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 24: import dagger.hilt.android.AndroidEntryPoint
- 27: @AndroidEntryPoint

### H328: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar/CalendarWidgetService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 9: import dagger.hilt.android.AndroidEntryPoint
- 12: @AndroidEntryPoint

### H329: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetProvider.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 24: import dagger.hilt.android.AndroidEntryPoint
- 27: @AndroidEntryPoint

### H330: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/calendar_movies/CalendarMoviesWidgetService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 9: import dagger.hilt.android.AndroidEntryPoint
- 12: @AndroidEntryPoint

### H331: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetEpisodeCheckService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 11: import dagger.hilt.android.AndroidEntryPoint
- 19: @AndroidEntryPoint

### H332: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetProvider.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 26: import dagger.hilt.android.AndroidEntryPoint
- 29: @AndroidEntryPoint

### H333: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress/ProgressWidgetService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 7: import dagger.hilt.android.AndroidEntryPoint
- 10: @AndroidEntryPoint

### H334: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetCheckService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 10: import dagger.hilt.android.AndroidEntryPoint
- 18: @AndroidEntryPoint

### H335: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetProvider.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 22: import dagger.hilt.android.AndroidEntryPoint
- 25: @AndroidEntryPoint

### H336: ui-widgets/src/main/java/com/michaldrabik/ui_widgets/progress_movies/ProgressMoviesWidgetService.kt

Replacement: Explicit injection before lifecycle use where members exist; shared base default ViewModel factory.

- 7: import dagger.hilt.android.AndroidEntryPoint
- 10: @AndroidEntryPoint


# Multiline Fragment member injection regression — 2026-12-13

Status: completed and manually accepted by the user on 2026-12-13; automated verification passed.

## Starting point and confirmed cause

The user stashed all post-Phase-4 work. This correction started from a clean experiment/pure-dagger checkout at d821aff37cafd1a1c2bcb42ec83f125e3ec25949. No stash was applied, dropped or changed; no rejected initializer/test was restored.

Reported exception:
```text
kotlin.UninitializedPropertyAccessException:
lateinit property networkIconProvider has not been initialized
DiscoverFiltersNetworksBottomSheet.getNetworkIconProvider
DiscoverFiltersNetworksBottomSheet.renderNetworks
```

Comparison with Hilt develop confirms that @AndroidEntryPoint was removed from this sheet without an explicit AndroidGraphOwner.injectAndroid call or root injector registration. The shared bottom-sheet base only supplies a ViewModel factory; it does not perform member injection. Constructor injection for the ViewModel cannot populate fields on the separate Fragment instance.

Searching standalone @Inject annotation lines found four affected classes with five member fields:

| Target | Missed member(s) |
| --- | --- |
| DiscoverFiltersNetworksBottomSheet | networkIconProvider |
| CollectionFiltersNetworkBottomSheet | networkIconProvider |
| BackupExportFragment | writeBackupJsonToFileUseCase, readBackupJsonFromFileUseCase |
| BackupImportFragment | readBackupJsonFromFileUseCase |

All four had lost the Hilt annotation but lacked explicit lifecycle injection and Android injector-map registration. The three additional classes have the same confirmed structural defect; the pre-fix runtime control failed on the first target, so it is not claimed that all four independently crashed during that control.

The earlier 29-target registration audit was incomplete. These multiline declarations were missed; the actual corrected target count is 33. Historical Phase 3/4 reports retain their original statements, with this correction linked from the migration index/evaluation notes. Repeating the original inventory was not an independent completeness check.

## Change

Each affected Fragment now injects its concrete instance in onAttach(Context), before super.onAttach and before view creation or field access. This follows the existing migrated Fragment convention.

Feature-local Dagger MembersInjector adapters register exact runtime class keys:
- Added UiDiscoverAndroidModule for the Discover sheet.
- Added the collection network sheet to UiMyShowsAndroidModule.
- Added UiBackupAndroidModule for both backup Fragments.
- Included the two new modules in AppComponent.

Internal classes retain internal visibility. No provider bodies, qualifiers, scopes, startup timing, ViewModel arguments/ownership, navigation behavior or backup operations were redesigned. Shared base classes were not changed to inject every Fragment indiscriminately. The migration skill is unchanged.

Production files:
- [Discover sheet](../../../../ui-discover/src/main/java/com/michaldrabik/ui_discover/filters/networks/DiscoverFiltersNetworksBottomSheet.kt)
- [Collection sheet](../../../../ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt)
- [Backup export Fragment](../../../../ui-backup/src/main/java/com/michaldrabik/ui_backup/features/export/BackupExportFragment.kt)
- [Backup import Fragment](../../../../ui-backup/src/main/java/com/michaldrabik/ui_backup/features/import_/BackupImportFragment.kt)
- [Discover Android module](../../../../ui-discover/src/main/java/com/michaldrabik/ui_discover/di/UiDiscoverAndroidModule.kt)
- [Collection Android module](../../../../ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt)
- [Backup Android module](../../../../ui-backup/src/main/java/com/michaldrabik/ui_backup/di/UiBackupAndroidModule.kt)
- [Application component](../../../../app/src/main/java/com/michaldrabik/showly2/di/AppComponent.kt)

## Regression test and limits

Added [FragmentMembersInjectionTest](../../../../app/src/androidTest/java/com/michaldrabik/showly2/di/FragmentMembersInjectionTest.kt).

The test launches the existing MainActivity and attaches all four concrete Fragments using FragmentManager. It limits each Fragment to CREATED, invokes each injected property's getter and removes the Fragment. It never calls injectAndroid directly: a missing lifecycle hook or missing registration fails the test. Reflection preserves feature-internal production visibility.

The CREATED limit avoids rendering backup views, selecting/importing/exporting files or invoking backup operations. MainActivity itself runs its ordinary startup behavior. This test establishes readiness after actual framework attachment; it does not establish chip rendering, configuration/process restoration, file I/O correctness or backup/restore safety.

### Failing control before the fix

Built debug/app-test APKs and installed with adb install -r, then ran only FragmentMembersInjectionTest on emulator-5554 (Pixel 10a/API 37).

Result: **1 test, 1 failure**, with the exact user-reported cause:
```text
Caused by: kotlin.UninitializedPropertyAccessException:
lateinit property networkIconProvider has not been initialized
at DiscoverFiltersNetworksBottomSheet.getNetworkIconProvider(...:35)
```

### Final automated results

The first combined debug/test/unit/R8/lint run stopped when the configured 2 GiB Gradle daemon heap began garbage-collector thrashing. This was not a source compilation failure. The retry used a command-local heap/metaspace limit and worker count; gradle.properties and build configuration are unchanged.

Successful retry:
```text
./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug --console=plain
```

**BUILD SUCCESSFUL in 57s; 2057 tasks: 11 executed, 2046 up-to-date.** Release R8 and lint executed on the retry. Debug/test assembly, app unit tests and release Kotlin compilation were up-to-date following the first invocation; these are successful cached verification results, not fresh executions in the retry. No signed-release packaging was attempted.

Installed app and test APKs with install -r, then ran:
```text
adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.FragmentMembersInjectionTest,com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner
```

**OK (9 tests), 2.419s**: the new attachment test and all eight existing graph/ViewModel/worker tests passed. The new test checked every listed getter across all four corrected Fragments. No uninstall, data clearing or backup import/export was performed.

Source checks found all four multiline member-injection targets registered with attach-time injection. There are 33 ClassKey registrations in the 13 Android modules. git diff --check passed. App.kt, gradle.properties and the migration skill have no changes. The fixed debug build is installed for manual review.

No large logs are copied into the repository.

## Focused manual validation — accepted 2026-12-13

User follow-up acceptance — 2026-12-13: the user reports the app is working and explicitly marks the four-Fragment injection correction and deferred widget validation complete. Current disposition, corrected during Metro plan revision 2 review: the intermittent Search-widget/query crash is unresolved, currently not reproducible, with further investigation deferred. This supersedes the earlier administrative closure; baseline acceptance does not establish a verified cause or fix. StrictMode disk/TLS violations are pre-existing and remain out of scope; no changes are requested.

Results below record the user's overall acceptance; no additional automated checks were run for this documentation update.

| ID | Route / action | Expected result | User result |
| --- | --- | --- | --- |
| N01 | Discover → Shows → network filters; inspect icons; select/apply, reopen, then clear | Icons/chips render without the lateinit crash; selected/cleared filters behave normally | Accepted by user, 2026-12-13 |
| N02 | Collection → Shows → network filters in the collection tabs you normally use; inspect icons and apply/clear | Same correct icon/filter behavior; no missing-injection exception | Accepted by user, 2026-12-13 |
| N03 | Settings → Backup → Export and Import screens; open/cancel the usual file pickers if desired | Normal screen/navigation behavior; no missing injected utility errors. Do not import over existing data solely for this check | Accepted by user, 2026-12-13 |

Opening backup screens and cancelling pickers does not establish full export/import behavior. Actual backup/restore remains unverified unless separately exercised with the user's normal data/workflow.

The intermittent Search-widget/query crash is unresolved and currently not reproducible; further investigation is deferred under the user's latest instruction. The earlier administrative closure is superseded. Its root cause remains unconfirmed; baseline acceptance and the network-sheet correction do not establish that this separate crash was resolved. Record the route/stack/snapshot if it recurs and obtain separate investigation authorization. Pre-existing disk/TLS StrictMode violations remain out of scope and will not be changed. No preload architecture, performance optimization, Metro migration or skill modification is included.

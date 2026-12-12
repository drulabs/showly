# Prerequisites status report

## Workflow

Execute the six numbered steps in [the plan](prerequisites-plan.md) on the current branch. After each step, present verification instructions and wait for user approval before checking off its items and recording the approval timestamp. Times use Asia/Kolkata (IST, UTC+05:30). This report accumulates decisions and evidence for the final handoff. Git commands must be read-only; the user handles all staging, commits, and pushes.

## Progress

| Step | Status | User approval timestamp (IST) |
| --- | --- | --- |
| 1. Preserve and verify starting point | Complete; user approved | 2026-12-12 07:32:36 |
| 2. Replace shared dynamic values | Complete; user approved | 2026-12-12 07:42:50 |
| 3. Convert Gradle scripts | Complete; user approved | 2026-12-12 07:57:18 |
| 4. Validate Kotlin DSL migration | Complete with documented limitations; user-created checkpoint recorded | 2026-12-12 12:53:51 |
| 5. Enable Compose | Complete; user verified previews and unchanged app behavior | 2026-12-12 19:13:53 |
| 6. Final verification and handoff | Complete; user committed/pushed baseline; references and checklist closed | 2026-12-12 19:16:50 |

## Step 1 evidence

Recorded 2026-12-12 at 07:28 IST.

- Current branch: `develop`; no branch created.
- Pre-prerequisite reference: `66f4540ba94c8f4182e4a518a65603d707c1b47b`. Recorded here for traceability; no tag created.
- Initial working tree: only `.modernization/plans/` untracked. No tracked production/build changes.
- Gradle: 9.6.0, revision `3f750f03d77e42327c5f9fcb9992110088330a32`.
- Launcher JVM: Oracle Java 21.0.1, `21.0.1+12-LTS-29`.
- Daemon JVM criteria: Java 25, any vendor, from `gradle/gradle-daemon-jvm.properties`. Actual selected vendor/patch version has not been captured.
- Host: Mac OS X 27.0.1, aarch64.
- Project Kotlin plugin: 2.4.21. Gradle's embedded Kotlin is separately reported as 2.3.21.
- AGP 9.5.3; KSP 2.3.6; Hilt 2.60.1.
- App version 3.62.0 (927); min SDK 24; compile/target SDK 37. Library lint/test overrides of 36 remain as currently configured.
- Java/Kotlin compilation targets: 21 across inspected scripts.
- Root `local.properties` and `app/keystore.properties` exist. Their contents were not printed or copied; successful configuration/build confirms the required current setup is usable. Release keystore availability/signing is not verified.
- Android Studio sync: **passed** via IDE sync tool.
- `./gradlew :app:assembleDebug testDebugUnitTest`: **passed**, exit 0; 939 actionable tasks, 226 executed and 713 up-to-date. Configuration cache entry stored. Some modules have no unit tests (`NO-SOURCE`).
- No build scripts or production sources changed during Step 1.

### Build inventory and decisions

All 34 Groovy scripts were read: root build/settings/shared versions and 31 module build files. Preserve the following during conversion:

- Existing `api`/`implementation` boundaries and intermodule dependencies, including Room KSP, Hilt KSP, WorkManager Hilt integration, and Parcelize where applied.
- Root-wide KSP application and Kotlin compiler module names derived from project names.
- Java 21 targets, desugaring, View Binding, generated BuildConfig fields, library test/lint overrides, consumer rules, and common-test resource exclusions.
- App signing paths and properties, build-type suffixes/icons, release minification, Hilt aggregation, language configuration, and dependency metadata options.
- API key values already contain String quotes; preserve that contract while closing property input streams during conversion.
- Keep `android.builtInKotlin=false` and `android.newDsl=false` during this prerequisite work. No toolchain upgrade or AGP behavior migration is planned.
- Keep prerequisite work on `develop`. The validated post-prerequisite Hilt + XML commit becomes the common experiment baseline. Benchmarking remains Experiment 5.
- Do not mark any plan items complete before user approval. Keep the status report on disk so decisions survive across sessions.

### Pre-existing findings

The successful build emits AGP deprecated-option and legacy variant API warnings, Kotlin Android plugin deprecation warnings, library dependency constraint warnings, JVM class-sharing warnings, and Byte Buddy `sun.misc.Unsafe` warnings. Gradle reports deprecated features incompatible with Gradle 10. These are starting-state findings; no warning suppression or unrelated fixes were applied.

### User verification and approval

User confirmed everything is working and supplied IDE details. Step 1 approved and recorded at 2026-12-12 07:32:36 IST. Emulator/device details will not be collected, per user preference.

- Android Studio Rabbit 2 | 2026.2.2 Patch 3.
- Build `AI-262.10968.63.2622.17032966`, built November 25, 2026.
- IDE runtime: JetBrains OpenJDK `25.0.4.1+-16960414-b635.79`, aarch64.
- macOS 27.0.1. IDE runtime is recorded separately from the Gradle launcher and daemon criteria.

## Step 2 decisions and evidence

- Added `showlyVersionCode`, `showlyVersionName`, `sdkMin`, `sdkCompile`, and `sdkTarget` aliases to the existing catalog with unchanged values.
- `versions.gradle` remains as a temporary compatibility bridge, reading all five values from the catalog instead of duplicating literals. Existing Groovy consumers continue to work; the bridge will be removed in Step 3.
- The bridge converts numeric values with `.toInteger()` and retains version name as a String. Kotlin DSL scripts will use `.get().toInt()` and `.get()` when introduced in Step 3. Adjusted the Step 2 checklist wording to reflect this sequencing.
- No dependency/toolchain versions, SDK levels, production code, signing configuration, or API key handling changed.
- Android Studio sync after the changes: **passed**.
- IDE build `:app:assembleDebug testDebugUnitTest`: **passed**, 162 tests passed, 0 skipped, 0 failed across 8 modules with tests.
- `git diff --check`: **passed**. Tracked build changes are limited to the catalog and temporary bridge.
- Manual verification: confirm successful sync, run the app, and check Settings/About still shows version 3.62.0 (with the existing debug suffix where shown). Approve Step 2 before script conversion begins.
- User confirmed Settings displays 3.62.0; Step 2 approved and recorded at 2026-12-12 07:42:50 IST.

## Step 3 decisions and evidence

- Converted root/settings and all 31 module build scripts to Kotlin DSL (33 `.gradle.kts` files). Removed `versions.gradle` after confirming no consumers remain. Shared app/SDK values are read directly from the catalog.
- Replaced root buildscript classpath dependencies with version-catalog plugin aliases and moved plugin repositories to `pluginManagement` in settings. Removed the three obsolete classpath-library aliases. Pinned versions remain unchanged.
- Used canonical Kotlin and Hilt plugin IDs. Preserved root-wide KSP application; module plugin declarations also expose typed KSP dependency accessors.
- Preserved compiler module-name customization through `KotlinAndroidProjectExtension`; replaced deprecated `kotlinOptions` with typed compiler options targeting JVM 21.
- Removed repeated `compileSdkVersion` assignments inside `defaultConfig`; the module-level compile SDK remains 37.
- Preserved all module dependency declarations/configurations; normalized before/after comparisons matched for all 31 modules. All namespaces and module includes remain present.
- Preserved View Binding, BuildConfig fields, Room/Hilt/WorkManager processors, Parcelize, resource exclusions, app suffixes/icons, resource languages, ProGuard rules, release signing paths, minification, and metadata options.
- Local property input streams now close with `use`. API key values retain existing quoting. Missing API key property errors name the missing property without printing values.
- App manifest placeholders use map mutation (`putAll`) because the Kotlin DSL exposes the map as a read-only property with mutable contents.
- Initial app sync exposed Kotlin deprecation errors for the existing AGP legacy app DSL and `resourceConfigurations`. Added a documented, app-script-local `DEPRECATION`/`DEPRECATION_ERROR` suppression to retain the explicitly planned legacy AGP behavior and resource language list. No AGP flags changed. A future AGP behavior migration should remove this suppression and migrate those APIs.
- Removed an obsolete commented-out LeakCanary dependency referencing the removed dynamic version map; no active dependency changed.
- Root/settings plus `common` and `ui-navigation`: sync and targeted builds **passed** before converting remaining libraries.
- All libraries converted: sync and `:ui-base:assembleDebug` **passed**, including View Binding/Hilt/Parcelize and its dependencies.
- App converted: sync **passed** after resolving map mutation and legacy API deprecations.
- Final `:app:assembleDebug testDebugUnitTest`: **passed**, 162 passed, 0 skipped, 0 failed across 8 modules with tests.
- Final Android Studio sync after catalog cleanup and removal of the Groovy bridge: **passed**.
- `git diff --check`: **passed**. No production source or `gradle.properties` changes. No commits or pushes performed during this step.
- Manual verification requested: confirm sync and `.gradle.kts` editing/navigation work in the IDE; run the app and check discovery, details, search, settings/version 3.62.0, and back navigation. Approve Step 3 before proceeding to Step 4.
- User verified Kotlin DSL files load correctly, app behavior is unchanged, and Settings displays 3.62.0. Step 3 approved and recorded at 2026-12-12 07:57:18 IST. Runtime verification carries forward to Step 4 because no build or production changes have been made since that check.
- Reference used: [official Android Kotlin DSL migration guide](https://developer.android.com/build/migrate-to-kotlin-dsl), retrieved through Android Studio documentation tools.

## Step 4 validation evidence and limitations

- Step 3's final successful IDE sync remains applicable; no build scripts changed in Step 4.
- `./gradlew :app:assembleDebug testDebugUnitTest --console=plain`: **passed** (16 seconds), configuration cache stored. The IDE run in Step 3 reported 162 tests passed, 0 skipped, 0 failed.
- Repeated the exact command: **passed** (1 second), explicitly reported `Reusing configuration cache` and `Configuration cache entry reused`. These timings are operational checks, not benchmarks.
- User's Step 3 smoke-test confirmation carries forward: app behavior unchanged and Settings shows 3.62.0.
- `git diff --exit-code HEAD -- ':(glob)**/src/**'`: **passed**. All tracked source/resources remain identical to the starting commit. `git diff --check`: **passed**.
- Direct inspection of generated `data-remote` BuildConfig was unavailable: the IDE tool excludes generated build files via gitignore/aiexclude filtering. No alternate read was attempted. Successful compilation and user runtime verification provide indirect evidence, but direct field/type/value inspection remains unverified. No secrets were printed.
- Release configuration reviewed against the original: same keystore path/property keys, signing configuration, release minification, ProGuard rules, icons, and app/version configuration. `app/keystore` is absent, so no signed release build was attempted. Release artifact/signing validation remains unverified.
- Validated Kotlin DSL checkpoint: user-created commit `4b8820a253278a1ace216900770e8c9f94dc440f`, `(build): establish Kotlin DSL baseline`. Verified locally before Compose work; user reports it has not been pushed.

### Lint result

`./gradlew lintDebug --continue --console=plain` finished with exit 1 and 12 failed lint tasks. Reported first failures:

| Module               | First reported issue                                             |
|----------------------|------------------------------------------------------------------|
| ui-model             | MissingTranslation: textSortRuntime missing in Portuguese        |
| ui-backup            | MissingTranslation: textBackupExportSchedule                     |
| ui-base              | MissingTranslation: textReleaseDay                               |
| ui-my-movies         | DiffUtilEquals in CollectionItemDiffCallback.kt:55               |
| ui-my-shows          | DiffUtilEquals in CollectionItemDiffCallback.kt:55               |
| ui-premium           | MissingTranslation: textPremiumAdFull                            |
| ui-progress          | MissingTranslation: tabHistory                                   |
| ui-settings          | ExtraTranslation: textTraktVipLoginSuccess                       |
| ui-show              | MissingDefaultResource: drawable-ar/ic_arrow_right.xml           |
| ui-statistics-movies | ExtraText: stray s in fragment_statistics_movies.xml:87          |
| ui-trakt-sync        | ExtraTranslation: textTraktVipLoginSuccess                       |
| app                  | RestrictedApi: BottomNavigationItemView in BottomMenuView.kt:148 |

These are first failures, not an exhaustive issue inventory. Per-module HTML/SARIF reports were generated under each module's `build/reports/`. The complete local command output is in shell session `shell-14`.

All cited files are unchanged from the starting commit, and the dependency versions and relevant lint configuration are preserved. Treating these as existing code/resource findings is based on that evidence; lint was not run against an isolated original checkout, so exact before/after lint parity has not been established. No lint errors were fixed, suppressed, or baselined during Step 4.

### Lint follow-up during Step 4

The user subsequently removed the stray layout text, updated the default arrow drawable, disabled translation checks in the app, and enabled release resource shrinking. These are changes after the original Step 4 validation above; the earlier source-identity and release-parity observations describe the state before those edits.

At the user's explicit request, the root build now disables only `MissingTranslation` and `ExtraTranslation` for every Android application/library module using plugin callbacks and typed Android extensions. No other lint check was disabled. Android Studio sync passed.

Reran `./gradlew lintDebug --continue --console=plain` (session `shell-17`): exit 1, **4 failed modules**, down from 10 after the user's resource fixes. First failures:

- `ui-base`: `ImpliedQuantity` at `src/main/res/values-fr/strings.xml:64` (14 errors, 89 warnings overall).
- `ui-my-movies`: `DiffUtilEquals` at `CollectionItemDiffCallback.kt:55`.
- `ui-my-shows`: `DiffUtilEquals` at `CollectionItemDiffCallback.kt:55` (2 errors, 13 warnings overall).
- `app`: `RestrictedApi` at `BottomMenuView.kt:148`.

Missing/extra translation checks no longer fail library tasks. The remaining module entries list first failures, not every issue. Step 4 remains pending approval; Compose setup has not started.

### Latest lint verification: passed

Recorded 2026-12-12 12:50:03 IST. Following the user's targeted `ImpliedQuantity` suppressions in French, Portuguese, Russian, and Ukrainian resources, `DiffUtilEquals` suppressions in both collection callbacks, and the `RestrictedApi` suppression in `disableTooltips`:

- `:ui-base:lintDebug`: **passed** (session `shell-21`).
- `./gradlew lintDebug --continue --console=plain`: **passed across all modules**, exit 0, `BUILD SUCCESSFUL in 24s` (session `shell-22`). No remaining lint errors under the current fixes/suppressions. Existing warnings are not claimed to be resolved.
- User approved continuation after the passing all-module lint run. Approval recorded 2026-12-12 12:53:51 IST, with direct BuildConfig inspection and signed release validation still unverified.
- Rechecked `:app:assembleDebug testDebugUnitTest` after all user lint edits: **passed**, 162 tests passed, 0 skipped, 0 failed. This is the state to preserve in the Kotlin DSL checkpoint.

### Step 4 review requested

Step 4 review is approved as recorded above. Direct generated-field inspection remains unchecked; signed release validation remains deferred. The upcoming checkpoint includes the user's lint fixes/suppressions and release resource-shrinking setting. These are part of the shared starting state for later experiment branches.

## Compose preparation and checkpoint tooling issue

Step 4 continuation was approved at 2026-12-12 12:53:51 IST. After the lint fixes, the debug build and all 162 tests passed again. Step 4 verified checklist items were marked; direct generated-field inspection remains unchecked.

The Android Studio shell tool did not return from two Git staging attempts. No active shell sessions were reported, and a read-only index check after the first attempt showed only the pre-existing staged entries, not the requested checkpoint. The waiting orchestration calls were terminated. No checkpoint commit or push has been created. Confirm index state before retrying staging, in case a delayed operation completes.

Compose build changes have not started, preserving the validated pre-Compose state for the required checkpoint. Official Android documentation was reviewed: use `org.jetbrains.kotlin.plugin.compose` with the project's Kotlin version (2.4.21), enable `buildFeatures.compose`, and manage runtime libraries through the Compose BOM. Android Studio version lookup returned stable BOM 2026.12.00. Planned scope is app/ui-base with runtime, UI, foundation, and debug-only preview/tooling; defer Material/navigation and Activity integration until needed. Planned validation uses debug-only previews so production screens remain unchanged.

Resolved: the user created checkpoint `4b8820a253278a1ace216900770e8c9f94dc440f` (`(build): establish Kotlin DSL baseline`) locally, without pushing. A read-only status check confirmed a clean working tree before Compose changes.

Git policy for all subsequent work: use read-only commands only (`status`, `diff`, `log`, etc.). The user handles all staging, commits, and pushes. Do not attempt `git add`, `git commit`, or `git push` again.

Step 5 subsequently completed; user approval and evidence are recorded below.

## Step 5: Compose setup

- Starting checkpoint: `4b8820a253278a1ace216900770e8c9f94dc440f`; read-only Git status confirmed a clean working tree.
- Added `org.jetbrains.kotlin.plugin.compose` using the existing Kotlin version `2.4.21`. Root declaration uses `apply false`; only `app` and `ui-base` apply it and enable `buildFeatures.compose`.
- Compose BOM: `2026.09.00`. Initially tried latest stable `2026.12.00`, but AAR metadata rejected its Compose 1.13.1 libraries because they require compile SDK 37.1+. Chose the setup guide's `2026.09.00` instead to preserve compile SDK 37 and avoid a toolchain migration. Sync and debug build/unit-test validation passed with this selection. Runtime, UI, and foundation dependencies are declared directly in both enabled modules. Preview/tooling dependencies use `debugImplementation`.
- Kept View Binding and all existing XML screens/navigation. Deferred Material, Compose navigation, Compose UI tests, and Activity/ViewModel integration dependencies until a migration requires them.
- Added debug-only `ComposeReadinessPreview.kt` files in `ui-base` and `app`. The app preview calls the debug-only shared composable from ui-base to verify cross-module compilation/rendering. Nothing is wired into the app's normal UI.
- Android Studio Gradle sync: **passed**.
- `:app:assembleDebug testDebugUnitTest`: **passed** with BOM 2026.09.00. Existing unit test task set succeeded; no tests added or changed.
- `:app:lintDebug :ui-base:lintDebug`: **passed** for both modules modified for Compose.
- Preview rendering: **passed** in both modules via Android Studio. Semantics contain `Showly` and `Compose is ready`; the app successfully calls the ui-base composable.
- Made the smoke previews' background explicitly white after the app preview inherited a dark background. Re-rendered the app preview and confirmed readable black text on white. This is a preview-only setting, not an app theme change.
- `git diff --check`: **passed**. Read-only status confirms changes are limited to Compose build setup, two debug preview files, and prerequisite documentation; no staging, commits, or pushes attempted.
- Manual verification requested: open the app debug preview and confirm the two text lines render; run the app and confirm existing screens/navigation still behave as before. Approve Step 5 before final handoff.
- User confirmed Compose previews render and the app has no behavioral inconsistencies. Step 5 approved and timestamped 2026-12-12 19:13:53 IST; its checklist is checked.
- Setup reference: [official Compose compiler/dependencies documentation](https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler), fetched through Android Studio documentation tools. Compiler follows Kotlin version independently of the library BOM.

## Final handoff — complete

Prepared 2026-12-12 19:13:53 IST; approved and closed 2026-12-12 19:16:50 IST following the user's confirmation of commit and push. Final local commit and clean working tree were verified read-only before this documentation update.

### Delivered

- Root/settings and all 31 modules use Kotlin DSL. Shared app/SDK values are in the existing version catalog; the Groovy compatibility bridge is removed.
- Compose is enabled only in app/ui-base with compiler plugin 2.4.21, BOM 2026.09.00, runtime/UI/foundation dependencies, and debug-only preview/tooling.
- Two debug previews verify compilation/rendering and cross-module composable consumption. XML screens, View Binding, Hilt, and existing production navigation remain in use.
- User's lint fixes/suppressions and release resource-shrinking setting are preserved. Warning cleanup, DI migration, screen migration, module consolidation, and benchmarking are outside these prerequisites.

### Validation evidence carried forward

No app/build code changed during this handoff, so successful checks were not repeated without a new cause.

| Check | Result |
| --- | --- |
| Android Studio sync with final BOM | Passed |
| Post-Compose debug build and existing unit-test task set | Passed |
| All-module lint after user's lint changes, before Compose setup | Passed |
| Post-Compose lint for app/ui-base (the two affected modules) | Passed |
| Preview rendering in app/ui-base | Passed |
| User preview and app behavior verification | Approved 2026-12-12 19:13:53 IST |
| Configuration-cache reuse during Kotlin DSL validation | Passed; not separately rechecked after Compose setup |
| Final read-only diff/working-tree review | Changes limited to Compose build setup, debug previews, and documentation |
| Whitespace validation (`git diff --check`) | Passed |

### Reproducible references and environment

- Branch: `develop` (reconfirm when creating future experiment branches).
- Original reference: `66f4540ba94c8f4182e4a518a65603d707c1b47b`.
- User-created Kotlin DSL/lint checkpoint: `4b8820a253278a1ace216900770e8c9f94dc440f`.
- Final Compose-ready baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604`, `(build): enable Compose and finalise prerequisite setup`, on `develop`. User reports committed and pushed; local SHA and clean working tree verified. This is the shared reference for independent experiments.
- Android Studio Rabbit 2, 2026.2.2 Patch 3; Gradle 9.6.0; AGP 9.5.3; Kotlin/Compose compiler 2.4.21; KSP 2.3.6; Hilt 2.60.1; Compose BOM 2026.09.00.
- SDK min/compile/target: 24/37/37. App version: 3.62.0 (927). Java/Kotlin compilation targets: 21. Gradle launcher and daemon criteria/IDE runtime details are recorded in Step 1.
- Existing AGP legacy flags and deprecation suppression remain; latest BOM 2026.12.00 was rejected because it requires SDK 37.1+. No SDK or compiler upgrade was introduced to adopt it.

### Validation limits and remaining actions

Direct generated BuildConfig inspection remains unverified because generated files are excluded by the IDE tool. Compilation and runtime checks passed. Signed release artifact validation remains deferred because the release keystore is absent. Existing lint/AGP/JVM warnings are not claimed to be resolved.

All four prerequisite items and Step 6's handoff checklist are now checked. Direct generated BuildConfig inspection remains unchecked in Step 4 as an explicit validation limit; release signing remains deferred.

Start independent experiment branches from `9900dd862cb04cfbe2bf85cfd74c66f805261604`; start dependent migrations from their required predecessor, such as Metro from validated pure Dagger. Benchmarking remains Experiment 5.

This final reference/checklist update changes documentation only and follows the baseline commit. It does not alter the validated implementation baseline. The agent has not staged, committed, or pushed it; the user can include these closure notes in a subsequent documentation commit.

# Prerequisites implementation plan

Complete the four prerequisite items in the [experiment checklist](../../README.md#prerequisites) on the current branch to establish the shared baseline for all experiments. Do not create a dedicated prerequisite branch. Dedicated experiment branches come after this baseline is validated. Prerequisites are implemented and approved, with documented validation limits. Final experiment baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604` on `develop`, committed and pushed by the user. See the [status report](prerequisites-status-report.md) for evidence and documented validation limits.

## Scope

Convert the existing build to Kotlin DSL, enable Compose for future UI work, validate the app, and record reproducible reference commits. Preserve Hilt, XML screens, module boundaries, dependencies, signing behavior, and app behavior. DI migrations, screen migrations, module consolidation, and benchmarking remain separate experiments. Benchmarking is Experiment 5.

## Starting repository observations (before implementation)

- `settings.gradle` includes 31 modules. There are 32 `build.gradle` files including the root, plus `settings.gradle` and `versions.gradle`: 34 Groovy scripts to address.
- `versions.gradle` exposes a dynamic `ext.versions` map for app version and SDK values; modules load it with `apply from`.
- `gradle/libs.versions.toml` already centralizes dependency versions and has a KSP plugin alias.
- Declared versions: Gradle 9.6.0, AGP 9.5.3, Kotlin 2.4.21, KSP 2.3.6, Hilt 2.60.1. Java/Kotlin targets in inspected Android modules are 21. Record the actual Gradle JVM separately.
- `gradle.properties` explicitly sets `android.builtInKotlin=false` and `android.newDsl=false`. Preserve these settings during this work; Kotlin DSL conversion does not require an AGP behavior migration.
- The root applies KSP to every subproject and customizes Kotlin compiler module names. Preserve both behaviors during conversion.
- `app` and `ui-base` use View Binding. No Compose references were found in Gradle scripts, the version catalog, or Kotlin source.
- `app/build.gradle` loads local release signing properties. `data-remote/build.gradle` reads quoted API key values from root `local.properties` into generated `BuildConfig` fields.

Recheck these observations against the current branch before editing; versions and files may have changed since planning.

## 1. Preserve and verify the starting point

Approved by user: 2026-12-12 07:32:36 IST.

- [x] Record the current branch and starting commit SHA; perform prerequisite work on this branch.
- [x] Preserve the pre-prerequisite Hilt + XML commit for traceability. The validated post-prerequisite Hilt + XML commit will be the shared experiment baseline, including the DI comparison baseline for Experiment 5.
- [x] Inspect all build scripts before conversion, including special configuration for Room, Hilt, KSP, Parcelize, tests, resources, and generated constants.
- [x] Record Android Studio version, Gradle wrapper version, Gradle JVM vendor/version (`./gradlew --version`), AGP, Kotlin, KSP, Hilt, SDK levels, and installed SDK requirements.
- [x] Confirm local SDK, API key, and signing property files are available without copying secrets into tracked documentation.
- [x] Sync and run `./gradlew :app:assembleDebug testDebugUnitTest` to establish the existing build/test status; record pre-existing failures separately.
- [x] Launch the current debug app and record a small smoke-test route to repeat after conversion (startup, discovery, details, search, settings, and back navigation).

Deliverable: a starting-state record in this directory with reference SHA, environment, commands, outcomes, and known issues. Establish the shared experiment baseline after completing the remaining steps. Do not record performance measurements here.

## 2. Replace shared dynamic build values

Approved by user: 2026-12-12 07:42:50 IST.

- [x] Move the app version and SDK values from `ext.versions` into the existing version catalog, using clear aliases for version code, version name, min SDK, compile SDK, and target SDK.
- [x] Preserve the current values: version code 927, version name 3.62.0, min SDK 24, compile SDK 37, target SDK 37 (reconfirm at implementation time).
- [x] Verify integer/string reads through the temporary Groovy bridge; Kotlin DSL consumers will use `.get().toInt()` for numbers and `.get()` for version name in Step 3.
- [x] Keep `versions.gradle` temporarily for Groovy scripts until every consumer has been converted; remove it only after all references are gone.

Use the catalog directly for this migration. Introducing convention plugins or reorganizing build logic can be considered separately if repeated configuration remains a problem.

## 3. Convert Gradle scripts incrementally

Approved by user: 2026-12-12 07:57:18 IST.

- [x] Convert `settings.gradle` to `settings.gradle.kts`, preserving the project name and all module includes.
- [x] Convert the root build script. Declare Android application/library, Kotlin Android/Parcelize, Hilt, and KSP plugin aliases as needed for typed module scripts; preserve existing plugin versions and repository resolution behavior.
- [x] Preserve the Kotlin compiler module-name customization and KSP application behavior using typed configuration supported by the current toolchain.
- [x] Convert a small library first, then a representative UI library; sync/build to validate the pattern before applying it across modules. Groovy and Kotlin DSL scripts may coexist during conversion.
- [x] Convert remaining library scripts in dependency order: common/model/navigation/test utilities, data, repository, UI base, then dependent feature modules. Use the actual dependency graph to resolve ordering.
- [x] Convert `app/build.gradle` last, preserving build types, application ID suffixes, manifest placeholders, resource languages, release shrinking/signing, Hilt aggregation, packaging metadata options, and dependencies.
- [x] Convert Groovy syntax to typed Kotlin DSL: plugin declarations, dependency calls, properties, named build types, collections/maps, task registration, and explicit imports such as `java.util.Properties`.
- [x] Preserve `api` versus `implementation`, generated fields, namespace values, SDK overrides, Java/Kotlin targets, desugaring, test configuration, and ProGuard/consumer rules.
- [x] Keep API key String quoting compatible with existing `local.properties` values. Use closed input streams for property loading and clear missing-property errors without exposing values.
- [x] Retain local signing file behavior and paths; do not require release credentials for new validation beyond the project's existing setup.
- [x] Remove converted Groovy counterparts and finally remove `versions.gradle` and all `apply from` references to it.
- [x] Confirm all 31 modules still participate and no build configuration silently disappeared.

Do not upgrade Gradle, AGP, Kotlin, KSP, or Hilt as part of syntax conversion. If a compatibility problem blocks conversion, document the specific failure and smallest necessary resolution before expanding scope.

## 4. Validate the Kotlin DSL migration

Approved by user: 2026-12-12 12:53:51 IST. Direct BuildConfig inspection remains unverified; signed release validation is deferred because the keystore is absent.

- [x] Complete Android Studio Gradle sync with no script compilation or accessor errors.
- [x] Run `./gradlew :app:assembleDebug testDebugUnitTest` and compare with the starting-state results.
- [x] Run the relevant existing lint tasks; distinguish pre-existing findings from regressions.
- [x] Repeat a representative build with the existing configuration-cache setting to catch configuration regressions.
- [x] Launch the app and repeat the starting-state smoke-test route.
- [ ] Inspect generated `data-remote` BuildConfig fields locally for correct types/quoting without publishing their values.
- [x] Review release configuration parity; run a release build only when the required local keystore is available, otherwise document that validation limit.
- [x] Record the validated Kotlin DSL commit separately from Compose enablement. User-created checkpoint: `4b8820a253278a1ace216900770e8c9f94dc440f` (not pushed).

## 5. Enable Compose for future migration

Approved by user: 2026-12-12 19:13:53 IST. Preview rendering and unchanged app behavior confirmed.

- [x] Reconfirm that Compose has not been introduced on the branch in the meantime.
- [x] Check official Android/Kotlin setup documentation for compatibility with the pinned toolchain when implementing; record the chosen Compose BOM, compiler plugin, and integration dependency versions.
- [x] Add Compose aliases to `libs.versions.toml`, including the Kotlin Compose compiler plugin matched to the project's Kotlin version and the required runtime/UI/foundation/tooling artifacts.
- [x] Declare the compiler plugin at the root with `apply false`; apply it only in Compose-enabled Android modules.
- [x] Enable `buildFeatures.compose` in `ui-base` for shared UI foundations and in `app` for hosting/validation. Future screen migrations should enable it in each owning feature module when needed, rather than enabling every data/test/UI module now.
- [x] Add the Compose BOM and minimal dependencies to those modules, with preview tooling in the appropriate debug configuration. Add Activity Compose integration only if the validation host needs it; defer optional navigation or design-system dependencies until required.
- [x] Keep View Binding and XML rendering enabled for coexistence. Do not alter production navigation or migrate an existing screen.
- [x] Compile a minimal composable and verify a preview or temporary/debug-only host can render it. Keep validation UI out of the normal production flow; record what was verified.
- [x] Confirm Compose dependencies/compiler configuration resolve in each enabled module; do not assume a dependency in `ui-base` automatically configures consuming modules.

Deliverable: the app is ready to host Compose alongside Views, while existing screens retain their behavior.

## 6. Final verification and handoff

Approved and closed 2026-12-12 19:16:50 IST after the user confirmed commit and push. Final baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604` on `develop`. Existing post-Compose validation and user runtime/preview approval are recorded in the status report. Git remains read-only for the agent.

- [x] Sync, build debug, and run existing unit tests again after Compose enablement.
- [x] Launch the app and repeat the same smoke-test route. Device/emulator details are omitted at the user's request.
- [x] Record the current branch and validated baseline commit SHA, toolchain, SDK levels, dependency additions, validation results, and any remaining limitations in this directory.
- [x] Preserve the pre-prerequisite reference for traceability and the validated Hilt + XML baseline for subsequent dedicated experiment branches and Experiment 5.
- [x] Document baseline usage: start independent experiments from the final baseline and dependent migrations from their required predecessor (for example, Metro from validated pure Dagger).
- [x] Confirm the final changes cover build migration, Compose readiness, documentation, and the user's approved lint cleanup/suppressions and resource-shrinking setting.
- [x] Check the four prerequisite boxes in `.modernization/README.md` only when their corresponding work is verified; leave blocked or unverified items open with an explanation.

## Suggested commit boundaries

1. Record starting environment and reference commit.
2. Migrate shared values and all Gradle scripts to Kotlin DSL, with passing validation.
3. Enable and validate Compose without migrating screens.
4. Record final evidence and update the prerequisite checklist.

## Completion criteria

All active Gradle scripts use Kotlin DSL; shared configuration no longer depends on the Groovy map; Compose compiles and renders in the intended host modules; Gradle sync, debug build, existing tests, and app launch are verified; the pre-prerequisite reference, validated shared baseline commit on the current branch, and toolchain versions are documented. Benchmarking remains scheduled for Experiment 5.

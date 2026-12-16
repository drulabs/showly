# Showly modernization experiments

This directory tracks AI skill experiments, learning notes, migration work, and benchmark results for Showly. Check items off as they are completed and keep evidence alongside the relevant experiment.

The app is running locally. The starting architecture uses Hilt and legacy XML layouts. The upstream [Dev Notes](../README.md#dev-notes) call out architecture simplification, Compose migration, and test coverage as areas for improvement.

## Prerequisites

- [x] Migrate Gradle build scripts and shared configuration from Groovy to Kotlin DSL (`.gradle.kts`). Approved 2026-12-12 12:53:51 IST; see the [status report](plans/prerequisites/prerequisites-status-report.md).
- [x] Verify whether Compose is already enabled; enable it where needed for the UI migration. Approved 2026-12-12 19:13:53 IST; enabled in `app` and `ui-base`.
- [x] Verify Gradle sync, build, and app launch after the prerequisite changes. Approved 2026-12-12 19:13:53 IST; previews render and app behavior is unchanged.
- [x] Record a reproducible starting commit and toolchain versions for the experiments. Baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604` on `develop`, committed and pushed by the user. Recorded 2026-12-12 19:16:50 IST; toolchain and validation limits are in the [status report](plans/prerequisites/prerequisites-status-report.md).

Each experiment will use a dedicated branch. Preserve the original implementation and each migration's reference commit so benchmarking can be done later in Experiment 5.

## Experiment 1: Hilt to pure Dagger skill

Goal: evaluate the migration skill on a repository unseen by the skill and determine whether it needs fine tuning.

- [ ] Record the skill version, starting commit, prompt, and expected migration scope before the first attempt.
- [ ] Run the Hilt to pure Dagger migration skill.
- [ ] Validate the migration with build, relevant tests, and smoke checks of DI entry points and app flows.
- [ ] Record failures, manual interventions, scope/lifecycle issues, and missing skill instructions.
- [ ] Preserve the validated pure Dagger reference commit for Experiment 5.
- [ ] Assess whether the skill is good enough or needs fine tuning; document specific improvements.
- [ ] Apply any skill improvements and validate them separately, preserving the first unseen-repo attempt's results.

## Experiment 2: Pure Dagger to Metro skill

Goal: evaluate the migration skill on a repository unseen by the skill and determine whether it needs fine tuning.

- [x] Start from the validated pure Dagger version and record the skill version, starting commit, prompt, and expected scope. See [PLAN B0 / approval ledger](plans/dagger-to-metro/PLAN.md).
- [x] Run the pure Dagger to Metro migration skill. All ten phases accepted; completion recorded in PLAN A10 on 2026-12-15 IST.
- [x] Validate the migration with build, relevant tests, and smoke checks of DI entry points and app flows. Final 32 device tests/full gate/removal audits and all nine manual routes passed; [overall final report and limits](plans/dagger-to-metro/final-report.md).
- [x] Record failures, manual interventions, scope/lifecycle issues, and missing skill instructions. Phase evidence retains failures/recovery, approved amendment and unresolved follow-ups; skill assessment/fine tuning remains separate.
- [ ] Preserve the validated Metro reference commit for Experiment 5.
- [ ] Assess whether the skill is good enough or needs fine tuning; document specific improvements.
- [ ] Apply any skill improvements and validate them separately, preserving the first unseen-repo attempt's results.

## Experiment 3: XML to Compose migration skill

Goal: create a reusable migration skill, migrate all legacy XML layouts to Compose, and measure the effect on the app.

- [ ] Inventory legacy XML layouts and their screens, shared components, themes, navigation, and interop requirements.
- [ ] Create an XML layout to Compose migration skill with validation criteria.
- [ ] Select and migrate a representative screen to evaluate and refine the skill.
- [ ] Migrate all remaining legacy XML layouts to Compose and track completion against the inventory.
- [ ] Verify behavior, state restoration, accessibility, theming, and visual parity for migrated screens.
- [ ] Remove obsolete layout resources and View dependencies once they are no longer referenced.
- [ ] Preserve comparable XML and Compose reference commits for Experiment 5, keeping the DI framework and other relevant settings unchanged.
- [ ] Document behavior and maintenance tradeoffs.
- [ ] Record skill gaps and finalize the reusable migration skill.

## Experiment 4: Simplify feature modules

Goal: investigate whether combining related feature modules can reduce complexity while preserving useful boundaries, in line with the upstream Dev Notes.

- [ ] Inventory feature modules, responsibilities, dependencies, and shared code.
- [ ] Identify related modules that could be combined and document the rationale and tradeoffs.
- [ ] Choose a target module structure and record module counts before and after.
- [ ] Merge selected modules incrementally and update dependencies, DI wiring, and navigation.
- [ ] Validate builds, relevant tests, and affected app flows after each merge.
- [ ] Evaluate whether the resulting structure is simpler; record any effects on build times and maintainability.

## Experiment 5: Benchmarking and performance comparisons

Goal: learn and add Android benchmarking, then compare the implementations preserved on the dedicated experiment branches.

- [ ] Learn Android benchmarking tools and choose measurements appropriate to this app.
- [ ] Add benchmark infrastructure and document how to run the same harness against each reference version.
- [ ] Define repeatable scenarios for startup and representative screen/navigation/scrolling flows; add focused DI measurements if useful.
- [ ] Document device, OS, build variant, compilation/baseline profile settings, app data, network conditions, and repetitions; keep them consistent across comparisons.
- [ ] Measure the original Hilt + XML baseline, including raw results and traces.
- [ ] Measure pure Dagger and Metro using the same scenarios and conditions.
- [ ] Compare Hilt, pure Dagger, and Metro results; report variability and avoid attributing unrelated changes to DI.
- [ ] Measure comparable XML and Compose versions with the DI framework and other relevant settings held constant.
- [ ] Compare XML and Compose results and document performance tradeoffs.
- [ ] Save benchmark configurations, reference commits, raw results, traces, and conclusions.

## Evidence and completion

Keep each experiment's notes, prompts, skill versions, result files, and conclusions in this directory. Use commits or branches to preserve comparable Hilt, pure Dagger, Metro, XML, and Compose versions. Keep module consolidation separate from performance comparisons so its effects can be assessed independently.

- [ ] Summarize the migration skills' strengths, gaps, and recommended fine tuning.
- [ ] Summarize Hilt vs. pure Dagger vs. Metro benchmark results.
- [ ] Summarize XML vs. Compose benchmark results.
- [ ] Document the final module structure and remaining follow-up work.

# Phase 7 report — accepted

Progress, Calendar and Statistics producers now use native Metro in the existing application/child graph. [PLAN P07 / snapshot P7](../PLAN.md). Implementation and automated gates passed; all seven manual routes passed, user-reported; Phase 7 explicitly accepted (PLAN A07). Phase 8 is not authorized.

## Scope and preservation

[Original-target reconciliation](evidence/target-reconciliation.md): 50 expected/actual source targets, none missing/extra; 39 constructors, nine ViewModel aliases, eight child-scoped cases, nineteen AppScope producers/helpers, six containers and five Android registrations/fields. All fourteen keys, business/provider bodies, visibility, originally unscoped behavior and injection-before-super hooks preserved. No root/child/bootstrap/shared map/qualifier definitions, AndroidX factory, lifecycle ownership or initialization changes.

Four module Gradle scripts remove direct Dagger/compiler and redundant local KSP declarations. Statistics modules add pinned Metro; progress modules retain Metro and remove local includeDagger. Root global KSP/Room unchanged. Runtime Dagger/interop correctly remains through ui-base's three deferred workers. Legacy widget adapter declarations and service bodies unchanged; their native producer ownership is verified. T02 shrinks, T03/T04 remain.

Pinned Metro 1.6.1/Kotlin 2.4.21/Gradle 9.6.0/AGP 9.5.3/KSP 2.3.6, SDKs, Java targets, signing and diagnostics unchanged. Actual clean/full production/test compilation and installed assertions passed; no architectural amendment or compatibility workaround.

## Verification

- Four-module clean/debug integration passed, 46s, 673 tasks (126 executed/547 up-to-date).
- Full debug/test APK/unit/release-R8/lint/install gate passed, 2m 3s, 2126 tasks (196 executed/1930 up-to-date); both APKs installed.
- **26 installed device tests passed**, runner 7.66s, Pixel_10a Android 17 / emulator-5554. Original 23 unchanged. Three new tests verify all eight child cases' sharing/isolation, seven application producers shared between ViewModels and five unchanged legacy widget adapters, original unscoped history freshness, and automatic framework attachment injection of all five original Android targets/settings.
- Four-module debug/release compile reports contain no Dagger; all eight processor paths empty. Runtime retained through ui-base, no required transitive exclusions.
- Installed Show Progress/Calendar/History → Movies Progress → existing Spider-Man detail/Back → upcoming Movie Calendar → Movie Statistics no-History state → Show Statistics rendered counts/genres/show rows → Back passed. Existing data preserved, no watched/rating/collection edits. Crash buffer empty.

[Command/task evidence and limits](automated-verification.md), [runner output](device-tests.log), [completed manual checklist P7-M01–M07](manual-validation.md). Cached/NO-SOURCE tasks are not fresh test-body claims. Widget adapter identity tests explicitly inject unattached objects and do not claim automatic service launch; actual widget/manual routes subsequently passed, user-reported (PLAN A07). No full process-death/signed-release runtime/full restore/backend delivery/performance claim.

## Snapshot and handoff

Base: clean pushed accepted Phase 6 user commit e5c73c9cb2d9af3c10b5e10f948d7942bb77d28d, matching origin. Application/build/test delta: 54 tracked files (50 source/four Gradle scripts) plus new Phase7ProgressGraphTest. Review patch removed after explicit acceptance under the user's retention preference; acceptance-time reverse-check passed before deletion. At acceptance the delta was uncommitted over the recorded Phase 6 base; subsequent user commit 491a569bc8d794f277ff1bb1f6fc7699836dd80e preserves it, clean and matching origin before separately authorized Phase 8; phase/status documentation and Phase 6 committed-reference correction excluded. Saved-patch reverse-check passed (shell-444); whitespace check passed (shell-445). Status contains exactly 54 module files, new test and sixteen migration-document/evidence paths (shell-446); staged diff empty (shell-447). No active phase shell sessions. Proof recorded in automated verification and PLAN P7. No application changes after passing gates, no skill edits/staging/commit/push or Phase 8.

Historical Search-widget/query crash unresolved/currently not reproducible/investigation deferred; missing posters unresolved/baseline attribution unknown/investigation outside migration scope. StrictMode pre-existing/untouched; passing tests/smoke do not resolve these.

Phase 7 complete and explicitly accepted (PLAN A07). Stop; Phase 8 requires separate authorization.

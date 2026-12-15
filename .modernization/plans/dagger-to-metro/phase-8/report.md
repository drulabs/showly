# Phase 8 report — accepted

Workers, backup, settings, Trakt, premium and app consumers now use native Metro in the existing graph. [PLAN P08 / snapshot P8](../PLAN.md). Implementation and automated verification passed; all eight manual routes complete, user-reported, and Phase 8 explicitly accepted (PLAN A08). Phase 9 is not authorized.

## Scope and preservation

[Independent reconciliation](evidence/target-reconciliation.md): 71 original source targets; 50 normal/four assisted constructors, four handwritten factories, sixteen child cases, three AppScope bindings, sixteen ViewModel aliases/two backup aliases, eleven containers and twenty-one keys. Eleven original member fields across App and five registered Android targets preserved. Original bodies, visibility, unscoped behavior, assisted parameter names/types/order, persisted worker class names, scheduling keys/policies and lifecycle/bootstrap order unchanged.

Six build scripts remove direct Dagger/compiler/local KSP declarations after the consumer audit. Premium adds pinned Metro; libraries retain Javax interop only where needed for shared preferences/Provider contracts. App retains Dagger interop/Class-key option for unchanged widgets. Five libraries now have no resolved Dagger compile/runtime artifacts; app retains Dagger/interop directly and through ui-widgets. All twelve processor paths empty; root global KSP/Room unchanged. T02 shrinks; T03/T04 retained.

Pinned Metro 1.6.1, Kotlin 2.4.21, Gradle 9.6.0, AGP 9.5.3, KSP 2.3.6, SDK/Java targets, signing and diagnostic policies preserved. Tagged native assisted/container APIs and actual compilation validate compatibility. No architectural amendment or unsupported workaround.

## Verification

- Six-module clean integration passed: 1m 3s, 669 tasks (195 executed/474 up-to-date).
- Full debug/test/unit/release-R8/lint/install gate passed: 3m 19s, 2111 tasks (428 executed/1683 up-to-date). After correcting only a new test-fixture expectation, identical gate passed again: 23s, 9 executed/2102 up-to-date.
- **29 installed device tests passed**, runner 9.606s, Pixel_10a Android 17 / emulator-5554. Original 26 unchanged. New tests verify all four fresh workers' UUID/data/Context/preferences also before Application.onCreate, all sixteen child case identities, and automatic shell/backup/settings/sync member readiness. Existing fallback remains verified. No work executed/enqueued.
- Initial runner had one failure: my new test expected the early App wrapper's base application Context instead of the exact supplied Context. Selected WorkManager 2.12.0 source confirmed raw-Context storage. Corrected the expected identities; no production fix. Failed log retained separately, final full selection passed.
- Installed startup → Settings/Trakt authorization summary/General → OSS Premium information/Back → Backup Export/system save dialog/cancel → Backup Import/system open dialog/cancel → Settings passed. Existing data preserved; no file saved/restored, schedule/account/preference/collection mutation or sync submission. Crash buffer empty.

[Commands/task statuses/failure and recovery](automated-verification.md), [final runner](device-tests.log), [completed P8-M01–M08 checklist](manual-validation.md). Cached/NO-SOURCE tasks are not fresh-body evidence. No signed-release runtime/full restore/persisted queued-work delivery/backend delivery/full process-death/performance claim.

## Snapshot and stop boundary

Base: clean pushed accepted Phase 7 user commit 491a569bc8d794f277ff1bb1f6fc7699836dd80e. Scope: 77 tracked source/build files plus new Phase8ConsumersGraphTest. Review patch removed after explicit acceptance under the user's retention preference; acceptance-time reverse-check passed before deletion. At acceptance the delta was uncommitted over the recorded Phase 7 base; subsequent user commit 9250c360f4baf01352df77e91a9b770fc344f667 preserves it, clean and matching origin before separately authorized Phase 9; phase/status documents, initial failed-test log and Phase 7 committed-reference correction separate. Review-patch reverse-check passed (shell-499); whitespace check passed (shell-500), status limited to 77 source/build files, new test and seventeen migration-document/evidence paths (shell-501), staged diff empty (shell-502). No active shell sessions. Final consistency proof in automated verification/PLAN P8. No application changes after passing gates; no skill edits, staging/commit/push or Phase 9.

Search-widget/query crash remains unresolved/currently not reproducible/investigation deferred. Missing posters remain unresolved/baseline attribution unknown/investigation outside migration scope. StrictMode pre-existing/untouched. Passing checks do not resolve these observations.

Phase 8 complete and explicitly accepted (PLAN A08). Stop; Phase 9 requires separate authorization.

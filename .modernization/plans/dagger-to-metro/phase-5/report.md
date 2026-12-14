# Phase 5 report — complete and accepted

Authorization: [PLAN P05](../PLAN.md), user's “committed and pushed. execute next phase.” Phase 5 only; Phase 6 not started.

## Native result

Comments, people, gallery, episode details, movie/show details and their feature bindings are native Metro. Streamings has no DI sources and removes unused legacy build integration only. Existing native root/child, stable Class/Provider maps, shared annotations, AndroidX factory and lifecycle hooks are unchanged.

[Independent original-target reconciliation](evidence/target-reconciliation.md): 83 expected/actual source files; zero missing/extra. 75 native constructors, one native injected member field, 52 ViewModelScope cases, one AppScope SeasonsCache, seven containers, 22 ViewModel aliases and one Android contribution. Original 23 keys match exactly. All constructor/provider/business bodies, visibility, unscoped status and before-super seasons onAttach remain unchanged. No new cache, preload or owner.

Five modules newly apply pinned Metro; ui-show already applied it and removes local includeDagger. Seven modules remove direct Dagger compiler/runtime and redundant local KSP declarations. Root allprojects still applies KSP, untouched; all seven debug/release processor paths are empty. Room retained. Debug/release compile reports contain no Dagger, while runtime correctly retains Dagger/interop through ui-base's three legacy workers. No required transitive excluded. T02 shrinks; T03/T04 remain.

Pinned Metro 1.6.1, Kotlin 2.4.21, Gradle 9.6.0, AGP 9.5.3, KSP 2.3.6, SDK/Java targets and diagnostic policies unchanged. Same selected-release native APIs already verified in Phase 4; actual clean/full builds and runtime tests validate this expanded production composition. No unsupported workaround or architectural amendment required.

## Evidence

- Seven-module clean/debug production build passed: 54s, 685 tasks (194 executed/491 up-to-date).
- Full debug/test APK/unit/release-R8/lint/install gate passed: 2m, 2148 tasks (309 executed/1839 up-to-date). Both APKs installed.
- **20 actual device tests passed**, 4.05s, emulator-5554 / Pixel_10a Android 17. Original 17 unchanged. Three new tests verify shared detail cases across creators within a child, cross-child isolation, application SeasonsCache identity, deferred required-argument failure and automatic native seasons member readiness after real framework attachment.
- Installed launch → Discover → The Pitt details/streaming information → comments → Back → Season 2 → Episode 1 → Back through episode list/detail/Discover passed. Correct supplied arguments and content observed. No watched/rating/collection edits; crash buffer empty.
- Scoped source and seven-module debug/release compile/runtime/processor audits passed with explicit retained ui-base ownership.

[Commands/counts/limits](automated-verification.md), [runner output](device-tests.log), [all seven manual routes passed](manual-validation.md), user-reported; explicit Phase 5 acceptance in PLAN A05. Cache/NO-SOURCE tasks are not fresh test-body claims; signed-release runtime/full restore/backend delivery/full process-death/performance not claimed.

## Snapshot and handoff

Base: clean pushed Phase 4 user commit `0192f6e003f659d2a8b0263287650e8b6b8fc56a`. Accepted application/build/test delta: 90 tracked files plus one new test. Reverse-check passed (shell-341); git diff --check passed (shell-342). Documentation and Phase 4 committed-reference reconciliation accompany it separately. No pre-existing delta, skill modification, staging, commit or push. All seven manual routes passed and Phase 5 explicitly accepted (PLAN A05). Acceptance-time reverse-check passed (shell-345); review patch removed under the user's retention preference. At acceptance the delta was uncommitted over the recorded Phase 4 base. The user subsequently committed it as c2293f511b2644ef7ad7f6b15e4d1bc2b1bac20b; clean and matching origin before Phase 6 (shell-349/350).

[Missing posters](../follow-ups/missing-posters/report.md) remain unresolved, possibly pre-existing but baseline attribution unknown; investigation explicitly outside migration scope. Intermittent Search-widget/query crash remains unresolved/currently not reproducible/investigation deferred. StrictMode debt remains pre-existing and untouched. Passing checks do not resolve these observations.

Phase 5 complete and explicitly accepted. User explicitly prohibits starting Phase 6; stop until separately authorized.

# Phase 6 report — accepted

Movie discovery, Search, show/movie collections and lists now use native Metro injection in the existing production application/child graph. [Authorization P06 and snapshot P6](../PLAN.md). Phase 6 implementation and required automated verification are complete; all seven manual routes passed, user-reported, and Phase 6 is explicitly accepted (PLAN A06). Phase 7 is not authorized.

## Scope and preservation

[Independent original-target mapping](evidence/target-reconciliation.md): all 92 expected source files reconciled, no missing/extra; 71 native constructors, 42 child-scoped cases, seven AppScope helpers, twenty ViewModel aliases, ten containers, twelve providers and eleven Android registrations/twelve member fields. All 31 original keys preserved. Unscoped helpers/providers remain unscoped; constructor/provider/business bodies, visibility and injection-before-super lifecycle hooks are unchanged. No new root, cache, preload, registry representation or owner.

Five module build scripts remove direct Dagger/compiler and redundant local KSP declarations. Existing Metro plugin retained; search/collections remove local includeDagger. Movie discovery retains includeJavax for shared ApplicationContext; lists retains includeJavax and explicit javax.inject:1 for the existing tipsPreferences Named key, with explicit constructor-param use site. Actual device identity matches legacy Main tips and PREFERENCES_TUTORIALS. Shared definitions remain unchanged under T04; no duplicate preferences binding. Root global KSP/Room remain unchanged.

Pinned Metro 1.6.1, Kotlin 2.4.21, Gradle 9.6.0, AGP 9.5.3, KSP 2.3.6, SDK/Java targets and diagnostic policies preserved. Existing selected-release native/interop configuration passed actual clean compilation and runtime checks. No unsupported compatibility workaround or architectural amendment required.

## Evidence and limits

- Five-module clean/debug integration passed: 51s, 678 tasks (146 executed/532 up-to-date).
- Full debug/test APK/unit/release-R8/lint/install gate passed: 2m 1s, 2137 tasks (218 executed/1919 up-to-date). Both APKs installed.
- **23 actual device tests passed**, runner 5.864s, Pixel_10a Android 17 / emulator-5554. Original twenty unchanged. Three new tests verify child/application/unscoped ownership, legacy/native tips preference identity and all eleven original Android targets through automatic framework attachment.
- Five-module debug/release compile paths contain no Dagger; all ten processor configurations empty. Runtime Dagger/interop correctly retained through ui-base's deferred workers. No required transitive exclusions.
- Installed movie discovery → Project Hail Mary detail → Manage Lists/close → Back → Search Dune/movie+show suggestions → Dune detail → Back → Discover passed; collection Movies/Shows/Lists empty states and create-list composer/Back passed. No creation/deletion, watched/rating/collection/filter changes or data clear. Empty collections limit the automated smoke's populated-data sort/filter coverage; the user subsequently reports all seven manual routes passed. Crash buffer empty.

[Commands, task statuses and limits](automated-verification.md), [runner output](device-tests.log), [manual checklist P6-M01–M07](manual-validation.md). UP-TO-DATE/NO-SOURCE tasks are not fresh test-body claims. No signed-release runtime, full restore, persisted backend delivery, complete process-death or performance claim.

## Snapshot and stop boundary

Base: clean pushed Phase 5 user commit c2293f511b2644ef7ad7f6b15e4d1bc2b1bac20b (shell-349/350). Application/build/test scope: 97 tracked files in the five modules plus new Phase6BrowsingGraphTest. Review patch removed after explicit Phase 6 acceptance under the user's retention preference; acceptance-time reverse-check passed before deletion. At acceptance the delta was uncommitted over the recorded Phase 5 base. The user subsequently committed it as e5c73c9cb2d9af3c10b5e10f948d7942bb77d28d, clean and matching origin before separately authorized Phase 7. Phase documentation and prior-phase committed-reference corrections are separate. Review-patch reverse-check passed (shell-397); git diff --check passed (shell-398). Status contains only the 97 module files, new test and sixteen migration-document/evidence paths; cached diff empty (shell-399/400). All phase shell work finished. Consistency proof is recorded in automated verification and PLAN P6. No application changes after passing gates; no skill edits, staging, commit/push or Phase 7 work.

[Missing posters](../follow-ups/missing-posters/report.md) remain unresolved, baseline attribution unknown, investigation outside migration scope. Search-widget/query crash remains unresolved/currently not reproducible/investigation deferred. Pre-existing StrictMode untouched. Passing checks do not resolve those observations.

Phase 6 complete and explicitly accepted (PLAN A06). Stop; Phase 7 needs separate authorization.

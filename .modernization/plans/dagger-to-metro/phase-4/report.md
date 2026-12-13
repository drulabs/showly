# Phase 4 report — complete and accepted

Authorization: [PLAN P04](../PLAN.md), user's “all the changes committed and pushed. execute next phse now.” Phase 4 only. Phase 5 has not started.

## Result

Shared ui-base non-worker infrastructure and Discover now use native Metro declarations. The existing parent/child graph and Class/Provider registry contract remain authoritative. Pinned Metro 1.6.1, Kotlin 2.4.21, Gradle 9.6.0, AGP 9.5.3, KSP 2.3.6, SDK/Java targets, Room, diagnostics and installed data remain unchanged.

[Original-target reconciliation](evidence/target-reconciliation.md): 60 expected and 60 converted source files; zero missing/extra targets. Includes 55 constructor annotations, one injected member field, 18 application-scoped infrastructure classes, 21 child cases, twelve ViewModel aliases and thirteen exact contribution keys (twelve ViewModels plus one Android target), four binding containers and two provider functions. All provider/constructor/business bodies, visibility, first-use hooks, original unscoped status and scheduling code are unchanged.

New common ViewModelScope token is declared on the existing ViewModelComponent extension and its 21 converted cases. The original legacy ViewModelScoped annotation remains on that same extension for unconverted cases. No shared annotation-definition change, new graph, extra registry or cache. Runtime tests prove both case families share within their child and isolate across children. The twelve ViewModels remain unscoped creators, with AndroidX lifetime ownership unchanged.

Native ClassKey/IntoMap/alias contributions work with the existing app Class-key interop option. That option and javax Provider stay under T03 until Phase 10. The native network-sheet member field keeps the exact before-super onAttach hook and adapter facade. ImageTypeProvider remains unscoped with the same phone/tablet selection.

ui-discover removes its direct Dagger runtime/compiler and KSP plugin, retaining includeJavax for shared ApplicationContext. Its debug/release compile reports contain no Dagger; runtime still correctly includes Dagger/interop through ui-base. ui-base processing and its three assisted workers remain unchanged for Phase 8. No required transitive excluded. T02–T04 remain active.

## Verified runnable boundary

- Clean ui-base/Discover/app debug build passed: 1m14s; 687 tasks (131 executed/556 up-to-date).
- Full debug/test APK/unit/release-R8/lint/install gate passed: 3m; 2162 tasks (374 executed/1788 up-to-date); both APKs installed.
- Actual device runner: **17 passed**, 2.456s on emulator-5554 / Pixel_10a Android 17. Original fifteen checks unchanged; two new production mixed-graph tests. Includes whole 79/33 key reconciliation, deferred creation, native/legacy child isolation, parent identity, four automatic Fragment attachments and unchanged early/fresh/fallback worker construction.
- Debug/release compile/runtime/processor audits pass with explicit mixed ui-base ownership. Room untouched.
- Verified app launch → Discover results → rendered network sheet with Disney selected → Back, filters unchanged; no filter edits applied. Crash buffer empty after route. No benchmark or complete manual-journey claim.

[Exact commands and limits](automated-verification.md), [device runner evidence](device-tests.log), [manual P4-M01–M05/M09](manual-validation.md).

## Snapshot and handoff

Base: clean pushed Phase 3 user commit `056ee28707b797ea83a862fa3f03465bcbf484c4`. Accepted uncommitted application/build/test delta: 62 tracked files and two new files. Reverse-check passed (shell-297); git diff --check passed (shell-298). Documentation/Phase 3 commit-reference updates accompany it separately. No skill edits, staging, commit or push. Acceptance-time reverse-check passed (shell-301); patch removed after approval under the user's preference. At acceptance Phase 4 was uncommitted over Phase 3. Its accepted delta is now preserved in user commit 0192f6e003f659d2a8b0263287650e8b6b8fc56a, verified clean and matching origin before Phase 5 (shell-305/306); no agent commit/push.

[Manual checklist](manual-validation.md) is complete, user-reported; Phase 4 explicitly approved (PLAN A04). A few movie/show posters did not load. The [poster observation](../follow-ups/missing-posters/report.md) is unresolved, possibly pre-existing but unverified; investigation deferred outside migration scope at the user's instruction. Search-widget/query crash remains unresolved/currently not reproducible, investigation deferred; successful smoke does not resolve it. StrictMode debt remains pre-existing/untouched. Signed-release runtime, full restore, backend delivery and full process death are not claimed.

Phase 4 complete and explicitly accepted, with the poster observation retained for separate investigation. Stop; Phase 5 requires separate authorization.

Pinned API provenance: [ClassKey 1.6.1](https://github.com/ZacSweers/metro/blob/1.6.1/runtime/src/commonMain/kotlin/dev/zacsweers/metro/ClassKey.kt), [SingleIn 1.6.1](https://github.com/ZacSweers/metro/blob/1.6.1/runtime/src/commonMain/kotlin/dev/zacsweers/metro/SingleIn.kt), [GraphExtension 1.6.1](https://github.com/ZacSweers/metro/blob/1.6.1/runtime/src/commonMain/kotlin/dev/zacsweers/metro/GraphExtension.kt). Actual clean/full builds and runtime tests establish repository compatibility.

# Phase 2 — completed and accepted

The amended application/child graph cutover is implemented. Required automated gates and 13 device tests pass; startup smoke passed. **User reports manual M01–M07 successful without hiccups and explicitly accepts Phase 2 (PLAN A02). Phase 3 is explicitly not authorized.** [Approval authority](../PLAN.md), [automated evidence](automated-verification.md), [manual checklist](manual-validation.md).

## Result

AppComponent is the single native Metro DependencyGraph; ViewModelComponent is its GraphExtension. App retains its synchronized lazy bootstrap, direct injection, qualified Context factory input, AndroidGraphOwner hooks and existing startup order. Child creation retains SavedStateHandle and AndroidX store/key/extras ownership.

Native CommonModule is composed directly. The Phase 1 CommonGraph dependency/bootstrap/type has been removed; AppScope and the native dispatcher binding remain. Dispatcher ownership is now local to the native root, with no duplicate live production graph.

All 33 Android adapter entries use Metro MembersInjector. Their facade, exact Class keys, Provider-valued registry, legacy Module/Provides/IntoMap/ClassKey declarations and lifecycle hooks remain. The actual 1.6.1 runtime uses injectMembers, so final adapter bodies are unchanged and only imports differ. The tagged guide's inject example was contradicted by actual runtime source/compiler; that failed attempt is preserved in the automated record.

All 79 ViewModel registrations and 139 child-scoped case declarations remain in their legacy feature phases. Exact expected 33/79 key-set comparison found no missing or unintended entries. No unrelated feature binding conversion occurred. Worker routes, factory types/order, scheduling, storage schemas and installed data remain intact.

## Representative gate before expansion

The user-approved amendment required one existing production adapter to compile before changing the other 32. MainActivity's existing AppAndroidModule was selected. For that compile only, the same root temporarily omitted the other twelve Android containers, retaining all other real root/child dependencies. No second application graph or probe install was introduced.

The native injector input plus legacy contribution declarations compiled successfully in shell-222 (65 seconds, 524 tasks: 65 executed/459 up-to-date). Only after that pass were the remaining twelve adapter files changed (32 entries) and the full root container list restored. The final build/test/install uses the complete registry.

## Compatibility integration

Metro/includeDagger metadata was needed in seventeen upstream modules: data-local, data-remote, repository, ui-base, ui-backup, ui-discover, ui-discover-movies, ui-lists, ui-my-movies, ui-my-shows, ui-progress, ui-progress-movies, ui-search, ui-settings, ui-show, ui-trakt-sync and ui-widgets. Existing Dagger/Room processors remain for their real consumers. The root retains Class-key interop, legacy qualifier/child-scope recognition and legacy Singleton support alongside AppScope.

Compiler-required adjustments preserve behavior: explicit return types in app Services/Work and remote OkHttp/Tmdb providers; removal of redundant scoped Binds aliases while implementation classes retain Singleton; backup assisted factory parameter name aligned to appContext; BaseWidgetProvider marked HasMemberInjections. Full native worker/widget/provider annotation conversion remains in its planned later phase.

Upstream generated-factory reuse initially failed in IR for qualified OkHttp/preferences Provider keys. Compiling the owning upstream declarations with supported Metro metadata resolved these failures. No version upgrade, version-check bypass, custom compatibility bridge, provider-body rewrite, preload, scope promotion, second registry or initialization workaround was introduced. Failed attempts and actual recovery evidence remain in the automated record.

## Verification and limits

- Bridge-free full debug/test APK/unit/R8/lint gate passed, and both APKs installed: shell-225, 2m34s, 2176 tasks (360 executed/1816 up-to-date).
- All 13 selected device tests passed on Pixel_10a Android 17. Original nine regression assertions retained; dispatcher identity/deferral, exact registry reconciliation and four inherited widget receive hooks added/adapted. [Runner evidence](device-tests.log).
- Real four-Fragment framework attachment, saved-state/store/key behavior, parent sharing/child isolation, pre-onCreate worker configuration, four assisted worker constructions and unknown-worker fallback pass. Worker construction does not establish execution/backend delivery.
- [Generated-root inspection](evidence/generated-root-summary.md) and runtime counted-fake assertions support selected initialization contracts. No full SDK allocation/performance conclusion.
- Resolved debug runtime confirms Metro runtime and interop artifacts at 1.6.1. Pinned Kotlin/Gradle/AGP/KSP/targets unchanged. Targeted source audit finds no old root bootstrap, CommonGraph declaration or Dagger MembersInjector import. Full Dagger removal audit remains Phase 10.
- Android CLI run/layout shows focused Showly Progress UI; crash buffer query returned empty. Existing data was retained. This is smoke evidence, not M01–M07 user acceptance.

Permanent accepted Phase 2 snapshot: user commit `9adfc82f2505e0248d1faae91f16f352b608e499` (`(migration) Phase 2 implemented and validated.`), relative to accepted Phase 1 commit `4360ec4cad8b3fca700dae8a99f028059c5088b7`. The working tree was clean before this evidence cleanup. Both final and intermediate patch copies were removed after approval at the user's request; prior evidence remains in Git history. No agent commit/push or migration skill modification.

Search-widget/query crash remains unresolved, currently not reproducible, with further investigation deferred. Successful tests/smoke do not resolve it. Pre-existing StrictMode debt and policies are untouched. Missing-keystore signed-release limitation, full backup restore, persisted queued backend delivery and complete process-death limits remain.

T01 is removed; T02–T04 remain active with named cleanup phases. Phase 2 manual validation and explicit acceptance are recorded in PLAN A02. Stop; do not start Phase 3 until explicitly authorized.

# Temporary-solution register

Planning assessment, revision 2, 2026-12-13. Phase 1 is authorized: T01 is active; Phase 1 automation and user manual validation passed; Phase 1 explicitly accepted (PLAN A01). T02–T04 remain proposed for later, unauthorized phases. Reassess before each phase and preserve disposition history.

## Transitional architecture assessment

| Option | Feasibility / ownership evidence | Decision / plan consequence |
| --- | --- | --- |
| Small Metro graph feeds Dagger component | Tagged interop supports public accessor dependencies. CoroutineDispatchers has one internal implementation and no constructor inputs; binding can move without exporting internal implementation. | Selected Phase 1; graph owns only dispatcher binding, Dagger must stop creating it. A real existing consumer exercises it. |
| Metro root reuses Dagger bindings/factories | Tagged includeDagger supports upstream generated bindings; explicit native graph/extension replaces component hierarchy. | Selected Phase 2; retain named legacy processors/annotations until corresponding native conversion. |
| Component dependency bridge for entire old AppComponent | Existing public accessors expose registries/factories, not every internal singleton; making a second root can duplicate scope ownership and demands wider APIs. | Rejected; no second full application singleton graph. |
| Native bindings while unchanged Dagger root consumes them | Native annotations/metadata alone are not Dagger-readable. Would require per-binding adapters or duplicate implementations. | Rejected for broad conversion before root switch; only selected pilot crosses a narrow accessor. |
| Fully atomic native conversion | Technically possible but unnecessary given supported interop; combines lifecycle cutover with hundreds of declarations and loses regression isolation. | Rejected; Phase 4 is split into six behavior checkpoints (4–9), with shared-contract removal in Phase 10; see the [dependency assessment](discovery/phase-4-granularity.md). |
| Unused sample graph/plugin-only stage | Compiles without proving a production consumer or parent ownership. | Rejected; pilot must feed live CoroutineDispatchers consumers. |

## Revision 2 transition decision

Native feature constructors, containers and member adapters can convert independently while the single parent/child graph consumes both native metadata and legacy Dagger factories. Retain Class/Provider keys/creators, shared qualifier/scope recognition and existing AndroidMembersInjector facade until their named final consumers are gone. No second registry, cache or production root is selected. This is supported by the selected tag and source relationships, not yet proven by a mixed repository build. Phase 4 must establish that evidence; material incompatibility returns to plan review.

Per-feature adapters convert in their owning phase. The inherited BaseWidgetProvider field and four subclass injector routes have one coordinated Phase 9 exit. Worker constructor/factory parameter names match within each worker in Phase 8; unrelated factories are grouped for shared dispatch verification, not because they form an atomic cycle. [Assessment and rejected alternatives](discovery/phase-4-granularity.md).

## Active and historical solutions

| ID / state | Files / dependencies / consumers | Reason / risk / identity constraint | Introduction / owner | Removal condition / phase | Verification / disposition |
| --- | --- | --- | --- | --- | --- |
| T01 / active — Phase 1 accepted; removal awaits authorized Phase 2 | common CommonGraph/AppScope/native binding containers; AppComponent dependency/factory; App lazy bootstrap | One authoritative dispatcher instance; no duplicate CommonModule binding and no object preload | Phase 1 / migration implementation | Phase 2 root incorporates native common bindings; delete bridge graph/dependency | Eleven device tests passed, including native identity and repository/worker sharing; generated graph/factory bytecode confirms lazy construction. [Phase 1 evidence](phase-1/automated-verification.md); user acceptance received in [PLAN A01](PLAN.md); T01 remains active until verified removal in an authorized Phase 2 |
| T02 / proposed | includeDagger, interop-dagger, legacy module/factory processing in unconverted modules | Native roots consume unchanged upstream bindings; preserve original scopes and providers | Phase 2 / migration implementation | Remove consumers progressively in Phases 3–9; retain ui-base processing for its three workers until Phase 8. Remove final project interop/runtime in Phase 10 after audits | Resolved dependency/processor queries and native build/device checks |
| T03 / proposed | Class-key interop option and javax Provider registries/factory parameters | Keep root-cutover boundary small; map keys must resolve correctly and values stay deferred | Phase 2 / migration implementation | Keep one Class/Provider registry representation through Phases 4–9. Convert root/child/factory/lookup/test endpoints together in Phase 10; remove the option only after lookup/deferral checks. AppWorkerFactory's independent deferred inputs may convert in Phase 8 | Lookup and creator-deferral checks; missing binding still explicit |
| T04 / proposed | Shared ApplicationContext/ViewModelScoped legacy meta-annotations; mixed singleton support on graph | Avoid breaking surviving Dagger processors and keep both scope representations local to same owner | Phases 2/3 / migration implementation | Last Dagger consumers gone; native qualifier/scope definitions and only native AppScope support in Phase 10 | Native graph identity and child isolation; source/resolved audit |

No bridge is approved for indefinite retention. Failed proposals become abandoned entries with reasons; cleanup success must be verified rather than deleting register history.

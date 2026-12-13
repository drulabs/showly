# Dagger-to-Metro migration records

State: **Revision 2 approved; Phase 1 implemented and automated verification passed; manual validation successful and Phase 1 explicitly accepted; see PLAN A01.** Phase 2 and its approved amendment are implemented; the full gate, installs, 13 device tests and startup smoke passed. [Phase 2 report](phase-2/report.md), [verification](phase-2/automated-verification.md), [manual checklist](phase-2/manual-validation.md), [accepted commit snapshot](PLAN.md). Phase 2 manual validation succeeded and the user explicitly accepted snapshot P2 (PLAN A02). Phase 2 is complete. Phase 3 is implemented; the full build/unit/R8/lint/install gate and 15 device tests passed. [Phase 3 report](phase-3/report.md), [verification](phase-3/automated-verification.md), [completed manual checklist](phase-3/manual-validation.md), [accepted snapshot P3](PLAN.md). All manual validation complete; Phase 3 explicitly accepted (A03). Its patch was removed under the user's retention preference. Phase 4 is implemented: shared ui-base non-worker infrastructure and Discover, full gates/installs/17 device tests and installed network-sheet smoke passed. [Phase 4 report](phase-4/report.md), [automated verification](phase-4/automated-verification.md), [completed manual checklist](phase-4/manual-validation.md), [accepted snapshot P4](PLAN.md). Phase 4 explicitly accepted (A04); patch removed under the user's preference. A few missing show/movie posters are an [unresolved observation for separate deferred investigation](follow-ups/missing-posters/report.md), possibly pre-existing but unverified. Phase 5 is implemented: native detail/supporting feature flows; full gates/installs/20 device tests and show/comment/season/episode smoke passed. [Phase 5 report](phase-5/report.md), [verification](phase-5/automated-verification.md), [completed manual checklist](phase-5/manual-validation.md), [accepted snapshot P5](PLAN.md). All seven manual routes passed; Phase 5 explicitly accepted (A05). Review patch removed under the user's retention preference. Phase 6 remains unstarted and unauthorized.

- [Authoritative plan and acceptance ledger](PLAN.md)
- [Phase 1 report](phase-1/report.md), [automated verification](phase-1/automated-verification.md), [manual checklist](phase-1/manual-validation.md)
- [Phase 1 exact implementation snapshot](phase-1/evidence/implementation.patch)
- [Architecture and toolchain](discovery/architecture.md)
- [Original source and target inventory](discovery/target-inventory.md)
- [Dependencies and removal scope](discovery/dependency-audit.md)
- [Initialization contracts](discovery/initialization-contracts.md)
- [Migration decisions](discovery/migration-decisions.md)
- [Phase 4 granularity and pinned interop assessment](discovery/phase-4-granularity.md)
- [All module assignments](discovery/module-phase-assignments.md)
- [Verification strategy](discovery/verification-strategy.md)
- [Baseline automated verification](discovery/baseline-verification.md)
- [Temporary-solution register](temporary-solution-register.md)

Baseline: clean `experiment/metro`, `fb4c5f8260b60d2eb13333be8dc656215159f500`, matching local upstream on 2026-12-13. User reports the accepted Dagger implementation and follow-ups committed/pushed. Skill identity: the bundle under `.modernization/skills/dagger-to-metro-migration/` at this same commit; it is not modified by this experiment.

This experiment follows the existing modernization documentation convention. Phase reports, automated evidence and manual checklists will live in phase-specific directories when those phases begin. No overall final report exists before all phase acceptances. Git staging/commits/pushes remain user-owned.

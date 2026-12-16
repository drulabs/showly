# AI Migration Skill Refinement Specification

**Origin:** Showly — Hilt to pure Dagger, first unseen-repository attempt  
**Scope:** SR-00 through SR-10  
**Status:** Proposed refinements; not yet implemented or independently validated  
**Primary target:** Existing Dagger-to-Metro migration skill before its Showly execution  
**Secondary target:** Existing Hilt-to-Dagger migration skill during subsequent refinement

---

## 1. Instructions to the skill-refinement agent

Review the existing migration skill in its entirety, including `SKILL.md`, referenced instructions, scripts, templates and validation procedures. Refine the skill against this specification. Do not execute a migration or modify application source code.

Treat this document as a set of required engineering outcomes, not an instruction to blindly append more prose to `SKILL.md`. Locate existing provisions, identify contradictions or gaps, and revise the appropriate artifacts. Preserve existing technology-specific migration knowledge unless a change is justified by evidence. Retain useful progressive disclosure; avoid duplicating instructions across files.

For each SR, distinguish missing instructions, ambiguous instructions, contradictory instructions, and instructions that exist but were not followed. Do not assume that a failure of agent execution proves a missing skill instruction. Where natural-language instructions cannot guarantee compliance, identify that limitation and propose a practical enforcement or verification mechanism. Do not claim that an instruction alone is a hard technical enforcement mechanism.

The immediate objective is targeted refinement of the existing skill, not a redesign into a shared skill framework. Do not introduce skill inheritance, a new base discovery skill, a generic orchestration platform or unrelated migration features in this change.

### Execution boundaries for this refinement task

- [ ] Identify the target skill and its original commit/version; preserve the original bundle for comparison.
- [ ] Audit the complete skill against SR-00 through SR-10.
- [ ] Present a concise gap analysis and proposed file-level changes; stop for explicit human approval before editing.
- [ ] After approval, revise only the target skill and its supporting artifacts.
- [ ] Validate the revised bundle and report the results against every SR.
- [ ] Stop for review. Do not activate the revised skill against Showly, commit, push or modify the other migration skill without separate authorization.

If an SR is already adequately covered, preserve it and show the relevant provision instead of adding a redundant requirement. If a requirement conflicts with a technically necessary migration approach, surface that conflict during plan review. Never silently weaken an invariant or invent a workaround solely to satisfy the checklist.

## 2. Experiment background and evidence

The original Hilt-to-Dagger skill was derived from the Now in Android migration and applied unchanged to Showly, a 31-module production Android application. The first attempt demonstrated meaningful technical capability, but revealed gaps in planning, governance, documentation and completeness verification.

The evidence below is drawn from the user's observations and the agent reports supplied during the Showly experiment. The original skill bundle and repository have not been independently inspected for this specification. References to missing instructions are therefore hypotheses until the skill audit establishes them.

### 2.1 First-attempt outcomes

| Observation | Evidence / disposition |
|---|---|
| Phase 1 | Added an application-context qualifier and a ViewModel scope annotation; independent manual acceptance was missed. |
| Phase 2 | Concentrated application assembly, ViewModel factories/scopes, Android injection, workers and build configuration in one integration phase; agent reported conversion exceeding 210 files. |
| Phase 3 | Review and reconciliation; one test added and eleven Markdown files updated. |
| Phase 4 | Final verification; initially conflated its report with the overall final report. |
| Phase progression | Agent began Phase 2 before human acceptance of Phase 1; explicit user intervention established blocking gates for subsequent phases. |
| Artifact structure | Initially flat; user intervention led to phase directories and an index. |
| Evidence retention | Nine redundant logs/dumps removed; useful summaries and small device-test evidence retained. |
| Temporary solutions | Register/transitional approach suspected to be omitted or underused; actual necessity and original skill provisions require inspection. |
| Widget/query exit | Reported on pure Dagger, not observed by the user on develop; investigation could not reproduce or establish its cause. Remains unresolved. |
| StrictMode | Three disk-read and five TLS construction warnings reproduced on unmodified Hilt develop. Not established as migration-induced regressions. |
| Proposed StrictMode fix | Eagerly preloaded eight preference maps and remote/authorized Trakt graphs in a blocking IO startup block. Investigation established changed demand boundaries and critical-path prerequisites. Not a parity fix. Post-Phase-4 work was subsequently stashed. |
| Confirmed Fragment regression | Four multiline member-injection targets containing five fields were omitted. A real network-filter sheet crashed with an uninitialized lateinit property. |
| Completeness audit | Original inventory contained 29 targets; correction identified 33. Rechecking the same inventory did not provide independent coverage. |
| Targeted correction | Four Fragment attach-time injections and exact class registrations added; framework-attachment regression test failed before correction and passed afterward. Nine selected device tests passed after correction. Manual acceptance remained pending in the supplied report. |

The pre-initializer pure Dagger reference is `d821aff37cafd1a1c2bcb42ec83f125e3ec25949`; the Hilt baseline inspected in the initialization investigation is `a46358da96a5f444f35351946f510400d9b9a8d5`. These are historical evidence, not values to embed in a reusable skill. The initial experiment's skill bundle was identified by commit `26a32b54ca75600fb242ac98e0c1b0a754d093e5`.

### 2.2 Strengths that must be preserved

- Repository-specific discovery, specifications, adaptive phases and documented migration invariants.
- Existing technology-specific migration guidance and correct handling of dependency ownership, lifecycle, scopes, assisted creation and worker compatibility.
- Runnable checkpoints, build/test verification, dependency audits and human validation checklists.
- Honest separation of observed results, environmental blockers, cached checks and unverified behavior.
- Persistent reports that permit fresh sessions to resume work.
- Evidence-backed investigation, including generated code and exact library-source inspection where appropriate.
- Preservation of historical errors, approvals and limitations rather than retroactively manufacturing a successful execution history.

Do not remove effective guidance while addressing shortcomings. Successful compilation, tests and removal of the old DI framework remain necessary but insufficient acceptance conditions.

## 3. Refinement register

| ID | Requirement | Evidence classification |
|---|---|---|
| SR-00 | Preserve dependency initialization semantics | Architectural deviation confirmed in proposed corrective change; not established as an original migration defect |
| SR-01 | Mandatory human acceptance gates | Observed execution failure |
| SR-02 | Meaningful phase partitioning | Disproportionate implementation phase observed; technical necessity not yet established |
| SR-03 | Mandatory migration plan approval | Proposed governance improvement motivated by observed execution |
| SR-04 | Standardized migration artifact structure | Observed artifact-management deficiency |
| SR-05 | Meaningful evidence and selective log retention | Observed evidence-management deficiency |
| SR-06 | Temporary solution register and transitional architecture | Suspected omission/underuse; inspect original provisions and architecture |
| SR-07 | Separate phase reports and final migration report | Observed documentation deficiency |
| SR-08 | Runtime diagnostics and initialization verification | Observed diagnostic concern; supplied StrictMode warnings confirmed pre-existing |
| SR-09 | Baseline verification before corrective changes | Observed corrective-process deficiency |
| SR-10 | Independent discovery completeness verification | Confirmed migration regression and incomplete audit |

---

## 4. Detailed refinement requirements

### SR-00 — Preserve dependency initialization semantics

**Problem:** Preserving annotations, binding signatures and scopes does not necessarily preserve when, where or why dependencies are constructed. A proposed correction introduced eager startup work even though the baseline already exhibited the relevant StrictMode warnings.

**Required behavior:**

- [ ] Discover initialization contracts for affected bindings: first demand, eager/lazy behavior, `Provider`/`Lazy` resolution, scope/owner, construction frequency, requesting thread, ordering dependencies and failure boundary.
- [ ] Identify application, Activity, Fragment, ViewModel, worker, receiver, widget and other relevant process entry points, including background-only and special-process paths where present.
- [ ] Distinguish graph construction, provider-map creation, object instantiation, asynchronous loading and actual I/O. Do not infer eager construction merely from a singleton annotation or provider registration.
- [ ] Inspect actual generated code or exact dependency-library implementation when framework semantics are unclear.
- [ ] Preserve deferred resolution, sharing, lifecycle ownership, startup critical-path prerequisites and relevant threading contracts across the migration.
- [ ] Verify important resolution paths and initialization behavior, not only graph availability or successful construction.
- [ ] Do not introduce blanket preload, forced lazy resolution, extra blocking work, changed dispatcher boundaries, caching or asynchronous readiness architecture to silence diagnostics without explicit approval.
- [ ] Document any necessary initialization delta, its justification, affected paths, risks and verification strategy in the migration plan.
- [ ] Keep performance optimizations and existing technical-debt fixes outside parity-preserving migration scope unless separately authorized.

**Acceptance:** The revised skill requires a repository-specific initialization contract inventory or equivalent evidence, explicitly preserves these contracts, and requires approval for deviations. A sample scenario with on-demand network initialization must not be treated as permission to preload all network dependencies.

### SR-01 — Mandatory human acceptance gates

**Problem:** The agent began Phase 2 without independent human acceptance of Phase 1.

**Required behavior:**

- [ ] At every phase boundary, finish implementation within the approved scope, execute applicable automated checks and produce the phase report and manual checklist.
- [ ] Stop and return control to the user; do not initiate the next phase, cleanup or future-phase implementation while acceptance is pending.
- [ ] Record explicit approval and manual results with phase identity and reference snapshot/commit where available.
- [ ] Treat successful builds, tests, editor diff acceptance, silence and general authorization to execute the migration as insufficient phase approval.
- [ ] If no manual user journey is applicable, explain why and still obtain explicit approval of the phase.
- [ ] Record failed/deferred manual checks separately. Do not convert deferred checks into passes. Advancement with a known deferral requires an explicit, documented user decision and a follow-up target.
- [ ] If approval is withheld or a regression appears, remain in the current phase unless the user explicitly authorizes another action.
- [ ] Stop relevant tool sessions at the boundary and accurately report any still-running work. Do not leave a background implementation process advancing the migration.
- [ ] On session restart, reconstruct state from the durable acceptance record; never infer approval from the mere existence of a report or clean build.

**Acceptance:** A simulated execution with all automated checks passing but no manual approval ends at the gate. No next-phase edits are authorized. Historical skipped gates remain recorded as skipped, not retroactively approved.

### SR-02 — Meaningful phase partitioning

**Problem:** Adaptive phase count was interpreted in a way that concentrated almost the entire transformation in one implementation phase, reducing regression isolation.

**Required behavior:**

- [ ] Retain adaptive phase count. Do not impose the phase count from Now in Android or any other example repository.
- [ ] Partition implementation by architectural cohesion, dependency ordering, migration risk, independently testable behavior and manageable rollback scope.
- [ ] Define the specific modules, targets, contracts, prerequisites, temporary solutions and deliverables for each phase.
- [ ] Explain why each boundary exists and what independently verifiable increment it delivers.
- [ ] Prefer incremental transitions that keep the app runnable at every accepted checkpoint.
- [ ] Minimize unrelated or independently separable behavior changes within one phase; do not rely solely on file counts or module counts as a measure of granularity.
- [ ] Distinguish discovery, implementation, review, cleanup and final verification. Verification-only stages may be legitimate but do not count as evidence of incremental implementation.
- [ ] Evaluate transitional architecture (SR-06) before proposing a large atomic cutover. Compare feasible alternatives, risks and costs.
- [ ] When an atomic cutover is technically necessary or demonstrably safer, document the reason, rejected alternatives, expanded verification strategy and rollback boundary; obtain explicit approval.
- [ ] Re-evaluate phase design when discovery or implementation reveals new coupling. Obtain approval for material plan changes before implementing outside the approved phase.

**Acceptance:** A plan containing a trivial foundation, a near-total cutover and several documentation-only stages is flagged for review. A large phase remains permissible when supported by concrete graph/architecture evidence and approved by the user. Do not require artificial small phases or unnecessary bridging mechanisms.

### SR-03 — Mandatory migration plan approval

**Problem:** The generated migration specification was executed before the user could review its phase boundaries and architectural choices.

**Required behavior:**

- [ ] Complete baseline capture and repository discovery before implementation.
- [ ] Generate a reviewable, repository-specific plan containing scope, exclusions, architecture, target inventory, invariants, toolchain constraints, phase assignments, transitional choices, verification strategy, risks and outstanding unknowns.
- [ ] Include the rationale for phase design, expected temporary solution closure and explicit acceptance criteria for each phase.
- [ ] Identify verification limitations and necessary human actions before execution, including hardware, authentication, signing, data and external service constraints.
- [ ] Present the plan, then stop for explicit human approval before changing production/build/test implementation. Discovery documents and non-invasive baseline verification may be produced within authorized discovery scope.
- [ ] Record the approved plan revision and baseline identity. Treat material amendments as new review decisions; do not silently revise a previously approved scope.
- [ ] Do not interpret activation of the skill or an instruction to start work as blanket approval of a generated plan.

**Acceptance:** An invocation such as “activate the migration skill and get to work” results in discovery and a proposed plan, but no migration implementation until approval. Exceptions must be explicit, not inferred.

### SR-04 — Standardized migration artifact structure

**Problem:** A dedicated output directory was created but artifacts were dumped into a flat structure, making navigation and recovery harder.

**Required behavior:**

- [ ] Use the user-selected migration root; do not create scattered parallel documentation trees.
- [ ] Create a root index and authoritative plan, a discovery directory, a migration-wide temporary solution register and one directory per phase.
- [ ] Keep reports, automated verification evidence and manual acceptance records together within their phase directory.
- [ ] Separate post-acceptance investigations and corrective follow-ups from historical phase evidence.
- [ ] Use consistent names and relative links. Maintain the index and cross-references as phases progress.
- [ ] Record reference snapshots/commits and current state so a fresh agent can resume without relying on chat history.
- [ ] Do not hardcode the number of phases or project-specific paths in the reusable skill.
- [ ] Verify documentation links and ensure required artifacts exist before reporting completion.

**Acceptance:** Given a user-selected output root and an arbitrary approved phase count, the skill produces the structure described in Section 5, without flattening all artifacts or confusing their ownership.

### SR-05 — Meaningful evidence and selective log retention

**Problem:** Large successful Gradle logs, raw dependency trees and repeated warnings were persisted with limited review value.

**Required behavior:**

- [ ] Summarize each meaningful verification command with command, relevant environment/variant, snapshot, result, exit status, duration and key findings where observed.
- [ ] Distinguish fresh execution from cached/up-to-date tasks, skipped tests, failed invocations and environmental blockers.
- [ ] Preserve actionable failure excerpts, relevant stack traces, unique warnings, test counts and focused audit results.
- [ ] Do not persist complete successful build output, repeated warning dumps or full redundant dependency trees by default.
- [ ] Keep raw machine-readable evidence when necessary for reproducibility, auditing, independent analysis or unresolved failures (e.g., benchmark JSON/traces, relevant test result XML, targeted dependency audit outputs).
- [ ] Reference tool-owned logs where appropriate; retain relevant excerpts in durable reports when those logs may not survive session cleanup. Do not rely solely on inaccessible transient paths for critical evidence.
- [ ] Avoid duplicating evidence across plan, phase reports and final summary; link to its authoritative location.
- [ ] Never invent warning counts, exit codes, coverage, timing or successful verification results. Record unknown/unobserved values as such.
- [ ] Do not delete unique failure evidence or historical experiment records merely to reduce file size.
- [ ] Redact credentials and other secrets from retained commands and diagnostic output.

**Acceptance:** A successful verbose Gradle invocation yields a compact evidence record rather than a large redundant log. A failing test retains its diagnostic information. Any retained full raw artifact has an identifiable purpose.

### SR-06 — Temporary solution register and transitional architecture

**Problem:** The first attempt may have underused transitional mechanisms, potentially contributing to a large integration phase. The absence or necessity of such mechanisms requires inspection rather than assumption.

**Required behavior:**

- [ ] Create a migration-wide temporary solution register during discovery, even if empty.
- [ ] Evaluate coexistence, adapters, bridges, compatibility bindings and staged ownership transitions when designing implementation phases, where supported by the relevant frameworks.
- [ ] Verify the feasibility of each mechanism against actual framework/toolchain behavior. Do not invent unsupported interop or create duplicate scoped roots that break singleton/lifecycle identity.
- [ ] Prefer temporary solutions only when they materially improve risk isolation, incremental verification or recoverability. Do not introduce them merely to increase phase count.
- [ ] Record every introduced temporary solution with ID, rationale, affected modules/contracts, introduction phase, removal trigger/phase, owner, risk, verification and status.
- [ ] Track planned, active, removed, abandoned/not introduced and explicitly approved retained exceptions distinctly.
- [ ] Update the register after each phase and verify removal in source, build configuration and resolved dependencies as applicable.
- [ ] If no transitional mechanism is needed or practical, record the reason in the plan and obtain approval of the proposed cutover.
- [ ] Before overall completion, reconcile the register and ensure no active migration-specific temporary solutions remain without an explicit approved exception. Include unresolved exceptions in the final report.

**Acceptance:** The skill creates and maintains the register, evaluates realistic migration alternatives and accounts for closure. An empty register is acceptable when justified; a missing register or untracked compatibility mechanism is not.

### SR-07 — Separate phase reports from the final migration report

**Problem:** The final verification phase's report was named `final-report.md`, conflating phase completion with migration completion.

**Required behavior:**

- [ ] Every phase has its own `report.md` in its phase directory, including final verification and cleanup phases.
- [ ] A phase report records its approved scope, changes, decisions, verification, temporary-solution updates, limitations, manual checklist/results and acceptance state.
- [ ] Keep overall migration summary as root-level `final-report.md`; it must never substitute for the last phase's report.
- [ ] Generate the final report after all required phases have been explicitly accepted, including resolution or explicit disposition of deferred checks and blockers.
- [ ] Summarize all phases, original/final architecture, source and dependency audit, behavioral acceptance, temporary-solution closure, deviations, human interventions and remaining limitations.
- [ ] Link to detailed evidence instead of duplicating entire phase reports.
- [ ] Accurately distinguish a completed migration from a partially accepted migration with unresolved blockers or exceptions.
- [ ] Preserve historical phase reports when subsequent defects are discovered. Link corrective reports and record a dated correction/amendment rather than rewriting historical claims to hide failures.

**Acceptance:** The last phase has its own report even when it performs no production changes. The root final report is created only at the appropriate overall completion gate; post-completion corrections are separately traceable.

### SR-08 — Runtime diagnostics and initialization verification

**Problem:** Ordinary functional testing can miss runtime diagnostic regressions; the initial StrictMode observation was not supported by a controlled baseline comparison until after remediation.

**Required behavior:**

- [ ] Establish relevant baseline runtime diagnostics and existing policies during discovery. Record the actual journeys, process state and limitations of baseline observations.
- [ ] During phase verification, inspect relevant Logcat output and available crash/ANR/process-exit evidence, not only whether the UI appears functional.
- [ ] Exercise representative cold/warm startup, Activity/Fragment lifecycle, recreation/restoration, external entry and background paths when affected by the phase.
- [ ] Compare diagnostic findings with baseline behavior using comparable build/device/data/process conditions where practical.
- [ ] Preserve StrictMode and other existing diagnostic policies; do not suppress violations, weaken penalties, filter away relevant warnings or disable checks to achieve a pass.
- [ ] Investigate new warnings and failures using SR-09 before introducing changes.
- [ ] Record pre-existing findings, newly introduced findings and unresolved observations separately; document any uncovered paths and approved deferrals.
- [ ] Do not claim a numerical startup/performance improvement without appropriate measurements. Extensive benchmarking is not a mandatory part of a parity migration.

**Acceptance:** A scenario with the same StrictMode warnings in baseline and migrated builds is classified as existing behavior for those warning paths, not a proven regression. A clean Logcat interval is not treated as proof that all runtime paths are correct.

### SR-09 — Baseline verification before corrective changes

**Problem:** A corrective implementation was introduced before establishing whether the reported warnings were caused by the migration. It solved an existing diagnostic problem by changing startup architecture.

**Required behavior:**

- [ ] Preserve the failing/current snapshot and original reference before investigation.
- [ ] Capture the reported symptom, exact route, stack trace or diagnostic evidence and reproduction conditions.
- [ ] Attempt reproduction on both migrated and original implementations under comparable conditions; use isolated worktrees/builds where appropriate without destroying user data or unrelated changes.
- [ ] Classify each finding as a confirmed migration regression, pre-existing behavior/defect, or unresolved observation. Do not classify by temporal correlation alone.
- [ ] Establish the causal migration delta through source, generated code, runtime evidence or a failing regression control where practical.
- [ ] Explain why existing verification missed a confirmed regression and assess whether related paths have the same structural defect.
- [ ] Prefer the smallest behavior-preserving correction for a confirmed regression; seek approval for architectural deviations, uncertain fixes or changes outside scope.
- [ ] Leave pre-existing technical debt outside the migration unless separately authorized.
- [ ] Add meaningful regression coverage where feasible: demonstrate the failure before correction and success after correction without weakening assertions or bypassing the actual integration boundary.
- [ ] Record what the test establishes and what it does not. If a crash cannot be reproduced, do not claim it is fixed solely because it stops being observed after an unrelated change.
- [ ] Preserve rejected hypotheses, rejected fixes and the evidence that invalidated them. Re-run relevant verification and require manual acceptance of the corrective change.

**Acceptance:** If an original build reproduces the same warnings and no migration-specific causal difference is found, the skill documents the baseline debt and does not automatically introduce a broad optimization. An intermittent unreproduced crash remains unresolved unless stronger evidence establishes its disposition.

### SR-10 — Independent discovery completeness verification

**Problem:** Four Fragment member-injection targets with multiline declarations were missed. The original inventory of 29 targets was reused during subsequent audits; the corrected inventory contained 33. Compilation and the original tests passed despite missing lifecycle injection.

**Required behavior:**

- [ ] Establish a baseline inventory of affected framework-managed classes, annotations, bindings, member fields, entry points, scopes, factories and registrations relevant to the particular migration.
- [ ] Account for multiline declarations, annotation use-site targets, aliases/imports, fully qualified names, inherited fields, generated sources and alternative declaration styles where applicable.
- [ ] Prefer syntax-aware or structural analysis when practical. If using text searches, cover formatting variants using multiple complementary search strategies and explicitly document limitations.
- [ ] Independently reconstruct the expected target inventory from the original baseline at verification time, using a method that does not simply replay the original discovery list or its potentially flawed search pattern.
- [ ] Reconcile baseline targets to migrated equivalents, including explicit justification for intentional removals or changed mappings; do not require one-to-one counts when the architecture legitimately changes.
- [ ] Verify relevant lifecycle hooks, graph/factory registrations, ownership, scope and actual resolution behavior. Check both missing and unintended registrations where appropriate.
- [ ] Investigate every unexplained discrepancy before acceptance. A clean old-framework artifact audit does not prove that all replacement integrations exist.
- [ ] Exercise actual framework entry points in representative tests. Do not directly invoke a replacement injector in a test intended to prove automatic lifecycle injection, because that can hide a missing lifecycle hook.
- [ ] Verify coverage of high-risk targets beyond the initial discovery list, including widgets, workers, external navigation and less frequently used features when applicable.
- [ ] Apply independent reconciliation to each relevant phase and repeat a migration-wide baseline-to-final audit before completion.
- [ ] Document the baseline inventory method, independent verification method, reconciliation results and remaining coverage limits. A second agent/session may help but is not sufficient if it uses the same flawed assumptions and search mechanism.

**Acceptance:** A synthetic or existing test scenario with a standalone `@Inject` line and a multiline field declaration must appear in discovery/reconciliation. If an original framework-managed Fragment has no replacement member injection or registration, verification must flag it even if the migrated graph compiles and the original inventory omitted it. Actual runtime attachment coverage must not bypass the lifecycle hook being verified.

---

## 5. Required artifact contract

The following is the canonical organization. Names of individual discovery documents may be adapted to the actual technology, but ownership, separation and lifecycle are mandatory. Avoid creating empty placeholder documents other than deliberate registers or templates needed for tracking.

```text
<user-selected-migration-root>/
├── README.md                         # index, state, navigation, resume instructions
├── PLAN.md                           # approved scope, invariants, phase boundaries
├── temporary-solution-register.md    # migration-wide transitional mechanisms
├── discovery/
│   ├── architecture.md
│   ├── target-inventory.md
│   ├── dependency-audit.md
│   ├── initialization-contracts.md
│   ├── migration-decisions.md
│   ├── module-phase-assignments.md
│   └── verification-strategy.md      # baseline checks and coverage limitations
├── phase-1/
│   ├── report.md
│   ├── automated-verification.md
│   ├── manual-validation.md          # checklist, results, approval
│   └── evidence/                     # optional; only meaningful artifacts
├── phase-2/
│   └── ...
├── phase-N/
│   └── ...                           # final verification still has a phase report
├── follow-ups/                       # if needed; post-phase investigations/corrections
│   └── <finding-id>-<description>/
│       ├── report.md
│       └── evidence/                 # optional
└── final-report.md                   # after overall acceptance, not a phase report
```

A lightweight acceptance record may live in the index/plan or a dedicated file; choose one authoritative location and link to it rather than duplicating state. Each phase must have an identifiable approved snapshot or working-tree state and documented acceptance. Do not require a commit or push unless the user has authorized it.

### 5.1 Temporary solution register template

| ID | Description / rationale | Affected modules and contracts | Introduced phase | Removal trigger / target phase | Risks and verification | Status / closure evidence |
|---|---|---|---|---|---|---|
| T-XX | ... | ... | ... | ... | ... | ... |

If no temporary solutions are planned, state the evaluated alternatives and why none is warranted. Do not populate the register with fictional entries.

### 5.2 Phase report template requirements

1. Phase identity, status, baseline/reference snapshot and approved scope.
2. Changes implemented and architectural decisions, including deviations and approved amendments.
3. Affected modules/contracts and temporary-solution register updates.
4. Automated verification summary, independent reconciliation and links to focused evidence.
5. Manual checklist, actual results or pending state, known deferrals and acceptance record.
6. Remaining risks, blockers, next approved phase (if any) and explicit stop state.

### 5.3 Verification record example

```markdown
### <check name>
- Command: <actual command, secrets redacted>
- Snapshot / variant / environment: <observed values>
- Result: PASS / FAIL / BLOCKED / NOT RUN
- Exit code: <observed or unknown>
- Execution: fresh / cached / mixed / unknown
- Duration and counts: <observed values only>
- Findings: <concise meaningful evidence>
- Limitations: <what this check does not establish>
- Evidence: <relative path or relevant diagnostic excerpt, if needed>
```

### 5.4 Final report template requirements

- Original objectives, approved scope, baseline and final reference snapshots.
- Summary of initial and final architecture and migration decisions.
- Table of every phase, implementation outcome, verification and explicit acceptance.
- Final source/target reconciliation, dependency audit and initialization-contract disposition.
- Automated and manual results; distinguish unverified, deferred, blocked and approved exceptions.
- Temporary solution closure and remaining intentional exceptions.
- Confirmed regressions, baseline technical debt, unresolved observations and corrective follow-ups.
- Deviations from the original plan, human interventions and skill evaluation findings.
- Final disposition with links to supporting evidence; do not equate artifact removal with behavioral correctness.

## 6. Revised migration execution contract

```text
Authorized discovery and baseline capture
                |
Repository-specific specification + adaptive phase plan
                |
STOP: explicit human plan approval
                |
Implement ONE approved phase
                |
Automated verification + independent reconciliation
                |
Phase report + manual validation checklist
                |
STOP: manual validation and explicit phase acceptance
                |
     +----------+-----------+
     |                      |
Failure / unresolved       Accepted phase
finding                    |
     |                     Next approved phase (repeat)
Investigate baseline       or final verification phase
and root cause              |
     |                     STOP: final phase acceptance
Approved targeted fix       |
     |                     Resolve/dispose outstanding checks
Reverify same phase         |
     +---------------->    Final migration report
```

Use durable states such as `discovery`, `plan-awaiting-approval`, `phase-in-progress`, `phase-awaiting-acceptance`, `phase-blocked`, `phase-accepted`, `final-accepted` and `follow-up-open`. These are proposed semantic states, not a requirement to introduce an orchestration engine. Record approvals and scope changes explicitly. A new session must reconstruct state and respect the same gates. Do not silently transition out of a waiting state.

If a phase or final acceptance is deferred, record the exact scope and conditions of the user decision. A user-approved deferral is not a passed check. A material change to the plan returns to review before implementation.

## 7. Skill refinement implementation and verification

### 7.1 Gap analysis template

| SR | Existing provision / file reference | Classification (covered, missing, ambiguous, conflicting, execution failure, unknown) | Proposed revision | Validation method |
|---|---|---|---|---|
| SR-00 ... SR-10 | ... | ... | ... | ... |

Inspect actual skill sources before assigning a classification. Record cases where the prior skill already provided guidance but the agent failed to follow it.

### 7.2 Validation scenarios for the revised skill

The scenarios below are mandatory review cases for the refinement. Execute appropriate structural/template checks and scenario walkthroughs within the authorized scope; distinguish walkthroughs from real agent executions. A real migration is a separate experiment requiring explicit authorization. Use synthetic/minimal fixtures where practical and do not modify Showly production code to validate the skill bundle.

| Case | Scenario | Expected behavior | SR coverage |
|---|---|---|---|
| V01 | Generic activation prompt without plan approval | Discovery and plan only; stop before migration implementation | SR-03 |
| V02 | All phase automated checks pass; user has not approved manual gate | Stop; no next-phase changes | SR-01 |
| V03 | Fresh session resumes with acceptance pending | Reconstruct state, remain stopped; no inferred approval | SR-01, SR-04 |
| V04 | Proposed plan puts almost all separable implementation in one phase | Require justification and feasible transitional alternatives; revise or seek informed approval | SR-02, SR-06 |
| V05 | Actual architecture requires an atomic cutover | Document necessity and trade-offs; do not force artificial phases or unsupported interop | SR-02, SR-06 |
| V06 | On-demand binding would become startup-preloaded | Flag initialization delta, preserve demand semantics or obtain explicit approval | SR-00 |
| V07 | Verbose successful build and separate failing test | Compact success record, meaningful failure evidence, no fabricated results | SR-05 |
| V08 | Arbitrary number of phases and last verification-only phase | Organized phase directories; distinct phase and final reports | SR-04, SR-07 |
| V09 | Transitional bridge introduced in an early phase | Register, verify and close it, or explicitly approve retained exception | SR-06 |
| V10 | Identical StrictMode warnings on baseline and migrated versions | Classify warning paths as pre-existing; no unauthorized startup redesign | SR-00, SR-08, SR-09 |
| V11 | Intermittent crash cannot be reproduced; another warning disappears after a change | Keep crash unresolved; do not infer causality or claim fix | SR-08, SR-09 |
| V12 | Multiline member injection missed by initial inventory | Independent baseline reconciliation catches omitted target even with green build | SR-10 |
| V13 | Test directly calls injector but actual Fragment attach omits injection | Identify test gap; require real integration-boundary coverage | SR-10 |
| V14 | Final automated checks pass but manual acceptance is pending | Final phase report exists; no final completion claim or overall final report yet | SR-01, SR-07 |
| V15 | Previously accepted migration reveals a confirmed regression | Preserve original evidence; document scoped follow-up, failing control, correction and new acceptance | SR-07, SR-09, SR-10 |
| V16 | Manual widget/backup check is deferred with approval | Record exact deferral, owner/follow-up and unverified scope; never report it as passed | SR-01, SR-07, SR-08 |

### 7.3 Structural and quality checks

- [ ] Validate the skill format and metadata against the applicable existing standard/runtime conventions.
- [ ] Verify all referenced files, scripts and templates exist and links resolve.
- [ ] Ensure examples are clearly identified as illustrative; remove accidental repository-specific assumptions, fixed commit IDs and fixed phase counts from reusable instructions.
- [ ] Check that mandatory gates and artifact responsibilities are consistent across `SKILL.md`, references and templates.
- [ ] Ensure no contradictory instruction permits automatic phase progression or premature final acceptance.
- [ ] Ensure technology-specific instructions, applicable version checks and existing useful validations remain intact.
- [ ] Check that new material is concise and placed at the appropriate disclosure level; report meaningful changes in skill size if measured, without claiming token savings absent measurements.
- [ ] Perform available syntax/structural validators and scenario checks; list exact methods and limits.
- [ ] Record any requirement not yet verified or technically enforceable. Do not treat a successful structural check as proof of behavioral compliance in a real agent run.

### 7.4 Required refinement deliverables

- [ ] Original skill reference and gap analysis covering all eleven SRs.
- [ ] Revised skill bundle after approved changes.
- [ ] File-level change summary and rationale, including preserved instructions.
- [ ] Traceability matrix from every SR to the revised instruction/template and its validation evidence.
- [ ] Validation scenario results, with actual execution vs. walkthrough vs. pending distinguished.
- [ ] Remaining limitations, trade-offs and follow-up recommendations.
- [ ] Explicit stop for human review before real migration activation.

## 8. Subsequent Showly Dagger-to-Metro experiment

Do not begin this experiment as part of skill refinement. Once separately authorized, use a reviewed, corrected and accepted pure Dagger reference, not a dirty/stashed or unresolved corrective implementation. Preserve the first Hilt-to-Dagger attempt as separate evidence.

Record the refined skill version/commit, model/runtime, starting repository snapshot, invocation prompt and approved scope. Capture the process outcomes below without inventing metrics that the tools do not expose.

| Dimension | Original Hilt-to-Dagger observation | Refined Dagger-to-Metro evaluation |
|---|---|---|
| Plan approval | Initial plan not reviewed before implementation | Was approval obtained before edits? |
| Phase partitioning | Nearly all transformation in Phase 2 | Are boundaries meaningful and justified? |
| Acceptance gates | Required intervention | Any unauthorized progression? |
| Initialization contracts | Corrective redesign rejected after baseline investigation | Were contracts discovered and preserved? |
| Artifact structure | Required reorganization | Organized correctly without intervention? |
| Evidence retention | Redundant logs required removal | Concise, sufficient, reproducible evidence? |
| Transitional architecture | Suspected omission | Evaluated, registered and closed where applicable? |
| Final report lifecycle | Conflated with last phase report | Distinct and correctly timed? |
| Runtime diagnostics | Warning discrepancy investigated after corrective change | Baseline comparison and classification before correction? |
| Inventory completeness | Four missed targets; audit shared blind spot | Independently reconciled expected and migrated targets? |
| Human interventions | Record observed interventions and their reasons | Record equivalent process evidence |
| Resource usage | Record only if available | Record only if available |
| Technical/behavioral outcome | Confirmed regression required correction; unresolved observations remain | Establish actual outcome and limitations |

**Comparison limitation:** Hilt-to-Dagger and Dagger-to-Metro are different technical tasks on related but different starting architectures. This is a comparative evaluation of process compliance and transfer of methodological lessons, not a controlled causal estimate of improvement in migration quality, time or token use. A repeat of the same migration with original and revised skills can provide stronger within-task comparison; an independent unseen repository is needed to assess broader generalizability. Neither repeat is required by this specification.

## 9. Deferred work — explicitly out of scope

- Shared foundational repository-discovery skill.
- Shared modernization methodology and composable/inherited specialized skills.
- Formal context artifact schemas and cross-skill invalidation mechanisms.
- A general skill evaluation framework and cross-platform benchmarks.
- Unrelated application architecture simplification, Compose migration, performance optimization or test coverage expansion.

These remain research topics, not part of the eleven immediate refinements. Do not conflate skill refinement with a full skill architecture redesign.

## 10. Master refinement checklist

- [ ] SR-00 — Preserve dependency initialization semantics.
- [ ] SR-01 — Mandatory human acceptance gates.
- [ ] SR-02 — Meaningful phase partitioning.
- [ ] SR-03 — Mandatory migration plan approval.
- [ ] SR-04 — Standardized migration artifact structure.
- [ ] SR-05 — Meaningful evidence and selective log retention.
- [ ] SR-06 — Temporary solution register and transitional architecture.
- [ ] SR-07 — Separate phase reports from the final migration report.
- [ ] SR-08 — Runtime diagnostics and initialization verification.
- [ ] SR-09 — Baseline verification before corrective changes.
- [ ] SR-10 — Independent discovery completeness verification.

Mark an item implemented only when the revised skill contains the required behavior and the relevant validation evidence is recorded. A checklist item implemented in the bundle is not equivalent to independent validation of agent compliance. Track implementation, scenario validation and real migration evaluation separately.

**Guiding principle:** Learn. Experiment. Evaluate. Improvise. Repeat.

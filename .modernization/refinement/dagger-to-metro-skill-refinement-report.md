# Dagger-to-Metro skill refinement report

**Status:** Refinement and maintenance validation complete; stopped for review.  
**Date:** 2026-12-13, Asia/Kolkata.  
**Authorization:** User requested application of the same approved SR-00–SR-10 refinements and five additional considerations to this bundle. This directly authorized implementation; no new approval of an identical methodology was requested.

## Original state and scope

All seven original files were inspected: SKILL.md, two references and four templates. There were no scripts, validators, agent metadata or fixture files.

The bundle was **newly staged, not committed**. Checkout HEAD `8f49cad0ef67ee72b41644e0ec8a2e8ab49793dd` does not contain an original committed Metro skill version. Before editing, a Git comparison confirmed the working-tree files matched the staged originals.

The [original-bundle snapshot](dagger-to-metro-original-bundle.json) preserves all seven original files and their index identities. Each archived file's Git blob SHA-1 was recomputed and matched the original index object, including original newline content. The snapshot is purposeful source history, not a retained build log.

| Original file | Preserved Git blob |
| --- | --- |
| SKILL.md | `b7c380ce025d5e784b11ec672fa6990250c0e42c` |
| assets/final-report-template.md | `bc732c9a0a50f0de88ce5eddab5f13a5ea65df09` |
| assets/phase-report-template.md | `399217963827ab8a03773bd8c63ffcbaec44a65b` |
| assets/plan-template.md | `4a067fee3c58e63c9ff7f80c011ea1d6ee5ac4cf` |
| assets/temporary-solution-register-template.md | `526e8118a7eac8f36bb829bfcf88f4ac84bbf1b6` |
| references/discovery-and-phasing.md | `eee81db749c42330f563f8f5f96c20dbf6623247` |
| references/native-migration.md | `520d60c2a1c0fc263e3ff5b5348807582e139e8e` |

This turn changed only this skill and created its original snapshot and this report. The Hilt-to-Dagger bundle, earlier reports, specification, application code, tests, build files, StrictMode policies and user staging were preserved. No migration, Android build/device interaction, commit or push was performed. Refined files are uncommitted working-tree changes; HEAD is not their accepted identity.

## Original gaps and SR traceability

The Showly experiment supplies methodology lessons, not evidence that the previously unexecuted Metro skill had already failed. No Metro execution failure is claimed here.

| SR | Original provision / classification | Refinement and evidence |
| --- | --- | --- |
| SR-00 Initialization | **Partial.** Native guidance already preserved Provider/Lazy, creator-map timing, scopes and side effects. No full first-demand/thread/blocking/failure inventory. | Discovery initialization matrix, native demand clarification and verification baseline; plan records separately approved deltas. V06/V10. |
| SR-01 Phase acceptance | **Partial/ambiguous.** Existing current-scope manual result and explicit-checkpoint rules did not universally require approval before advancement. | Execution state/stop/resume contract, phase report and authoritative acceptance ledger. V02/V03/V14/V16. |
| SR-02 Phase meaning | **Substantial partial coverage.** Graph-driven phases, real consumer pilots, upstream metadata and runnable targets already explicit. Rollback/alternatives/atomic approval incomplete. | Discovery phase rationale, register assessment, rollback and explicit atomic/material-amendment approval; retained native pilot/metadata guidance. V04/V05/V08. |
| SR-03 Plan approval | **Missing universal gate.** Planning template existed, but implementation intent could authorize generated-plan execution. | Entrypoint and execution contract stop after concrete plan; plan revision and approved snapshot recorded. V01. |
| SR-04 Records | **Partial.** Living records existed; canonical ownership, discovery/phase/follow-up separation and single acceptance authority absent. | Execution tree, seven-topic output guide, sibling automated/manual records and PLAN.md authority. V03/V08. |
| SR-05 Evidence | **Partial.** Original freshness, failures, exclusions and carried evidence were useful. Selective retention/redaction, duration and precise runner counts were incomplete. No existing blanket full-log rule to remove. | Dedicated verification policy/schema distinguishes invocation/tasks/runner/counts/cache/NO-SOURCE/assembly and preserves unique failures. V07. |
| SR-06 Transitional design | **Substantial partial coverage.** Register already tracked lifetime effects, owners, closure, failed experiments and permanent boundaries. It did not explicitly drive phase planning or reasoned no-bridge selection. | Alternatives/feasibility/rejection assessment before phase selection; active/historical entries and retained permanent-decision section. V04/V05/V09. |
| SR-07 Final report | **Separate final template already covered.** Timing and explicit every-phase acceptance were ambiguous; later addenda/history guidance useful. | Final report only after all phase approval; final phase remains separate; historical addenda/corrections preserved through scoped follow-ups. V08/V14/V15/V16. |
| SR-08 Runtime diagnostics | **Partial.** Build/install/launch, affected interactions and data preservation already present. Comparable crash/ANR/StrictMode baseline protocol missing. | Verification diagnostics/policy preservation and baseline/regression/unresolved classification; no benchmarking mandate. V10/V11/V16. |
| SR-09 Corrective process | **Partial.** Original narrow-cause baseline diagnosis present. No explicit rejected-hypothesis history or unresolved-symptom/causal-control protocol. | Verification corrective steps, smallest causal fix, related-site audit, failing control where feasible and new acceptance. V10/V11/V15. |
| SR-10 Completeness | **Partial.** Semantic inventory and source/resolved audits existed. No independent original-target reconstruction or missing/unintended lifecycle reconciliation. | Discovery independent method; native hook clarification; actual integration requirements and source fixtures. V12/V13/V15. |

The detailed revised provisions are in [execution and records](../skills/dagger-to-metro-migration/references/execution-and-records.md), [discovery](../skills/dagger-to-metro-migration/references/discovery-and-phasing.md), [native migration](../skills/dagger-to-metro-migration/references/native-migration.md), [verification](../skills/dagger-to-metro-migration/references/verification-and-closeout.md) and [maintenance scenarios](../skills/dagger-to-metro-migration/references/validation-scenarios.md). Implemented requirements are not equivalent to validated independent agent compliance.

## File-level implementation

| File | Changes / preserved material |
| --- | --- |
| [SKILL.md](../skills/dagger-to-metro-migration/SKILL.md) | Preserved name/description verbatim. Shorter entrypoint adds mandatory gates/snapshots and progressive routing; retains removal definition, tagged-release constraints, ownership and runnable-target invariants. |
| [references/discovery-and-phasing.md](../skills/dagger-to-metro-migration/references/discovery-and-phasing.md) | Added independent completeness, initialization contracts and behavior/rollback/atomic decisions. Retained toolchain/JDK distinctions, plugin classpath caution, mixed DI discovery, metadata prerequisites and real-pilot requirement. Conditional acceptance wording replaced. |
| [references/native-migration.md](../skills/dagger-to-metro-migration/references/native-migration.md) | Added only initialization-contract clarification and actual lifecycle-members-injection verification. Every original technical paragraph and all official source links retained. |
| [references/execution-and-records.md](../skills/dagger-to-metro-migration/references/execution-and-records.md) — new | Owns approval states, scoped committed/uncommitted/unsaved snapshots, background stopping, canonical records, final timing and corrective history. Default root is migration/dagger-to-metro/. |
| [references/verification-and-closeout.md](../skills/dagger-to-metro-migration/references/verification-and-closeout.md) — new | Focused JVM/Android-aware checks, comparable diagnostics, actual execution evidence, causal correction, independent audits and selective durable evidence. |
| [assets/plan-template.md](../skills/dagger-to-metro-migration/assets/plan-template.md) | Added revision/scope approval, snapshot reconstruction, rollback/register inputs and single acceptance ledger. Retained release/tag/removal definition and unrelated processor constraints. |
| [assets/phase-report-template.md](../skills/dagger-to-metro-migration/assets/phase-report-template.md) | Separates implementation summary from sibling automated/manual evidence; retains explicit runnable-target table, carried-evidence provenance and no inherited acceptance. |
| [assets/final-report-template.md](../skills/dagger-to-metro-migration/assets/final-report-template.md) | Requires all phase approvals first; covers native result, initialization, retained boundaries, per-phase snapshots, debt and corrective history separately from the final phase. |
| [assets/temporary-solution-register-template.md](../skills/dagger-to-metro-migration/assets/temporary-solution-register-template.md) | Adds planning alternatives and reasoned empty selection; explicit proposed/active/removed/abandoned/approved-retained states. Preserves permanent decisions, failed experiments and restoration history. |
| [assets/discovery-template.md](../skills/dagger-to-metro-migration/assets/discovery-template.md) — new | Seven discovery output schemas, with Metro version/tag/toolchain/removal scope and independent original-target/initialization contracts. |
| [assets/verification-record-template.md](../skills/dagger-to-metro-migration/assets/verification-record-template.md) — new | Precise invocation/task/runner/cache/NO-SOURCE/packaging evidence, failed attempts and selective artifacts. |
| [references/validation-scenarios.md](../skills/dagger-to-metro-migration/references/validation-scenarios.md) — new | Maintenance-only V01–V16, supplemental controls and plain-Dagger/native-contract fixtures. No fixed-release Metro API invented. |

The bundle remains self-contained. Methodological material was adapted locally rather than creating cross-skill imports, inheritance or a shared framework. Ordinary execution does not load the evaluation catalog.

### Preserved Metro-specific knowledge

Retained graph extensions and parent ownership; interop not translating component hierarchies automatically; provider/binds callable shape and visibility; plugin/source-set/compiled-metadata/JVM-name diagnosis; qualifier-versus-scope distinction; provider function versus Kotlin Lazy and creator maps; KClass/Class and provider-valued maps; assisted identifiers versus Kotlin names; handwritten factory interfaces; AndroidX ownership, saved state and worker persistence; unrelated processors; SDK transitives versus project-owned DI; dependency guards; selected-release tagged sources and focused compile experiments.

This task did not select/update a Metro version, verify current external API claims or execute those compile experiments. The original release-verification requirement is preserved for an authorized migration.

## Five additional considerations

1. Accepted snapshots include relevant staged/unstaged/untracked and unsaved IDE-buffer content, reconstructable evidence, excluded unrelated edits and actual user-tested state. A hash without available content is insufficient; mismatch remains pending.
2. Scenarios are explicitly maintenance/evaluation-only and are not required by runtime references.
3. Temporary register assessment informs phase boundaries and is revisited per phase. No bridge requires alternatives, rejection reasons and runnable/testable feasibility evidence.
4. Successful invocation, task selection, actual runner execution/counts/skips, NO-SOURCE/SKIPPED, cache/up-to-date and instrumentation assembly are distinct evidence fields.
5. Full size/loading measurements follow. Detailed protocols have single owners; templates link to acceptance/evidence rather than duplicating ledgers.

## Validation actually completed

| Method | Result and scope |
| --- | --- |
| Entire bundle inventory/read | Twelve refined files inspected through IDE tools; seven original plus five purposeful additions |
| Existing quick_validate.py | “Skill is valid!”, exit 0, using the existing disposable PyYAML-enabled environment; no new validation script or project dependency |
| Git diff --check | Passed, exit 0; new-file trailing whitespace and fences additionally checked in memory |
| Internal links/anchors | Twenty targets/anchors checked; zero missing |
| Existing official external links | Seven preserved unchanged; not fetched/revalidated because no APIs/version were updated |
| Metadata | SKILL.md frontmatter exactly unchanged; no agent metadata created |
| Technical preservation | Every original native-migration paragraph remains present; official-sources section unchanged after newline normalization |
| Original preservation | Seven archived files matched original Git blob hashes; archive roundtrip checked |
| Scope/structure | No project-specific Showly path, cross-skill dependency, commit ID, Studio tool prefix, unbalanced fence or trailing whitespace found in reusable bundle |

The existing temporary validator environment is outside the repository. All source edits used IDE write tools. No full build/dependency logs were retained; observed validation outcomes are durable here.

### V01–V16 walkthroughs

These are **maintainer walkthroughs**, not independent agent executions.

| Scenario | Reviewed result / boundary |
| --- | --- |
| V01 Generic activation | Discovery/baseline/plan only; implementation waits for concrete approval |
| V02 Green automation | Phase report/manual checklist and pending ledger; no next-phase changes |
| V03 Resume pending | Reconstruct snapshot/state and remain stopped; silence is not acceptance |
| V04 Separable cutover | Assess release-supported transitions and revise meaningful runnable increments |
| V05 Necessary atomic change | Permit with graph constraints, rejected alternatives, rollback, broader checks and explicit approval |
| V06 Deferred to preload | Flag changed demand/thread/blocking/failure contract; no silent parity claim |
| V07 Verbose success/failure | Compact observed success; preserve unique failing assertion/runner evidence |
| V08 Arbitrary phases | Discovery/phase/final ownership preserved; documentation-only phase is not an implementation increment |
| V09 Bridge lifecycle | Register selected interop with consumer/owner/removal tests; close or explicitly retain |
| V10 Baseline StrictMode | Classify comparable cause as debt and preserve diagnostic policies |
| V11 Unreproduced crash | Remains unresolved despite disappearance of another warning |
| V12 Omitted multiline member | Independent original-source reconstruction finds missing target |
| V13 Direct injection masks hook | Reject as automatic-integration evidence; require actual framework path |
| V14 Final approval pending | Final phase report exists; overall final report/completion withheld |
| V15 Later regression | Scoped follow-up, original evidence, causal correction/control and new acceptance |
| V16 Approved deferral | Exact unverified scope, owner/trigger and user decision; no pass inferred |

Supplemental walkthroughs covered a shared HEAD with different scoped working-tree content, no-manual-journey approval, reasoned no-bridge versus blank assessment, and maintenance-only reference loading.

Constructed in-memory artifact examples used **two and five phases**, including a documentation-only phase in the latter. Both had one acceptance authority, sibling phase outputs and no early final report; simulated accepted closeout retained all historical phase records and a scoped follow-up. These are schema examples, not outputs of a migration agent.

Synthetic verification-record cases separately classified successful NO-SOURCE, SKIPPED, FROM-CACHE, UP-TO-DATE and instrumentation assembly versus runner output with 2 passed/1 failed/1 skipped. These counts are illustrative, not application test execution. Prior/cache counts never became fresh execution; assembly remained packaging.

Metro-specific walkthroughs retained these boundaries: provider-valued maps versus eager instances, real-consumer interop with one owner, explicit SDK-transitive scope conflicts, selected-release key/assisted matching and upstream plugin/metadata requirements. No Metro compiler behavior was executed.

### Fixture-based checks

In-memory JavaScript checks used the actual inline fixture strings:

- Same-line Inject/lateinit and literal @Inject searches returned zero targets.
- Independent imports/annotation/declaration/hierarchy reconstruction recovered **three members across two concrete targets**: NetworkSheet's inheritedIcons/directIcons and BackupSheet's backup.
- Missing native contract: BackupSheet registration absent; NetworkSheet contract present but no automatic call before super/first use.
- Corrected contract: both targets mapped, both lifecycle source-order checks present.
- Extra control: UnrelatedSheet flagged as unintended.

All limited assertions passed. The extractor is fixture-specific text/class-block logic, not a Kotlin parser. NativeMembersContract is an illustrative boundary, **not asserted Metro API syntax**. Fragments have undefined host/domain symbols and were not compiled or attached to Android. These checks neither prove runtime integration nor substitute for a real failing framework control in a migration.

## Size and disclosure

Method: whitespace-separated words across headings/tables/code/template fields; UTF-8 bytes of preserved source/IDE-returned refined content. Entry totals include frontmatter. Final-newline presentation can affect a byte without changing words; original archive bytes were checked against Git. These are not model-token measurements. Report/snapshot/specification and the external validation environment are excluded.

| File | Original words | Refined words | Original bytes | Refined bytes |
| --- | --- | --- | --- | --- |
| [SKILL.md](../skills/dagger-to-metro-migration/SKILL.md) | 746 | 556 | 5628 | 4714 |
| [assets/final-report-template.md](../skills/dagger-to-metro-migration/assets/final-report-template.md) | 179 | 272 | 1451 | 2721 |
| [assets/phase-report-template.md](../skills/dagger-to-metro-migration/assets/phase-report-template.md) | 204 | 287 | 1692 | 2553 |
| [assets/plan-template.md](../skills/dagger-to-metro-migration/assets/plan-template.md) | 242 | 421 | 1964 | 3495 |
| [assets/temporary-solution-register-template.md](../skills/dagger-to-metro-migration/assets/temporary-solution-register-template.md) | 134 | 284 | 987 | 2093 |
| [references/discovery-and-phasing.md](../skills/dagger-to-metro-migration/references/discovery-and-phasing.md) | 764 | 1153 | 5913 | 9303 |
| [references/native-migration.md](../skills/dagger-to-metro-migration/references/native-migration.md) | 960 | 1054 | 7578 | 8366 |
| [references/execution-and-records.md](../skills/dagger-to-metro-migration/references/execution-and-records.md) | — | 869 | — | 6672 |
| [references/verification-and-closeout.md](../skills/dagger-to-metro-migration/references/verification-and-closeout.md) | — | 830 | — | 6989 |
| [references/validation-scenarios.md](../skills/dagger-to-metro-migration/references/validation-scenarios.md) | — | 1165 | — | 9145 |
| [assets/discovery-template.md](../skills/dagger-to-metro-migration/assets/discovery-template.md) | — | 592 | — | 4231 |
| [assets/verification-record-template.md](../skills/dagger-to-metro-migration/assets/verification-record-template.md) | — | 199 | — | 1966 |

| Aggregate | Original | Refined |
| --- | --- | --- |
| Files | 7 | 12 |
| Entire bundle | 3,229 words / 25,213 bytes | 7,682 words / 62,248 bytes |
| SKILL.md body only | 691 words | 501 words |
| Runtime instructions: entrypoint + runtime references | 2,470 words | 4,462 words |
| All instructions including evaluation reference | 2,470 words | 5,627 words |
| Output templates | 759 words | 2,055 words |
| Maintenance-only scenarios/fixtures | 0 | 1,165 words |

Entrypoint decreased 746 → 556 words. The bundle grew by **4,453 words / 37,035 bytes**; runtime instructions grew by **1,992 words**. The original Metro bundle was substantially shorter than the original Hilt skill, so implementing the same required outputs/protocols has a larger relative cost. No token/context saving is claimed from entrypoint reduction.

| Material | Loading policy |
| --- | --- |
| SKILL.md — 556 words | Entrypoint |
| execution-and-records.md — 869 words | Mandatory before discovery/execution and on resume |
| discovery-and-phasing.md — 1,153 words | Discovery/design/phasing |
| native-migration.md — 1,054 words | Applicable technical integration sections |
| verification-and-closeout.md — 830 words | Baseline/verification/corrective work |
| Templates — 2,055 words combined | Only the artifact currently being generated |
| validation-scenarios.md — 1,165 words | Maintenance/evaluation only; not ordinary execution |

Minimum discovery/execution instructions increase from the original entrypoint's 746 words to **1,425 words** for entrypoint plus mandatory record contract, before task-specific references. Advice-only use does not require loading the execution contract. Runtime details are separate from maintenance cases; no universal “load everything” step exists. Cross-bundle self-containment deliberately duplicates some methodology; no shared framework was introduced.

## Remaining limits and stop state

No unresolved internal contradiction was found in the reviewed gate/artifact paths. This is a source/walkthrough finding, not a guarantee:

- Natural-language gates cannot mechanically stop a model, authenticate user approval or prevent background mutations.
- Snapshot correctness depends on available content and truthful association with the user's tested state.
- Text fixtures do not cover arbitrary Kotlin syntax, Java consumers, real Metro generated metadata or actual Android lifecycle behavior.
- External technical guidance was preserved rather than re-versioned; an actual migration must verify its chosen release.
- Increased instruction/template volume is a real maintenance/context trade-off.
- **Independent agent execution: not performed. Real-repository migration validation: not performed. Application builds/device tests: not performed.**

The requested refinement is complete. No skill activation or further migration work follows; awaiting user review.

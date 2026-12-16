# Hilt-to-Dagger skill refinement report

**Status:** Refinement and maintenance validation complete; stopped for user review.  
**Recorded:** 2026-12-13 11:26 IST (05:56 UTC).  
**Authorization:** User approval of the [gap analysis](hilt-to-dagger-skill-gap-analysis.md), including its five additional considerations.  
**Scope:** SR-00–SR-10 and the approved file-level proposal. No migration activation, application/test/build edits, Metro instructions, commit or push.

## Baseline and changed scope

Original bundle: Git revision `26a32b54ca75600fb242ac98e0c1b0a754d093e5`, tree `de3f30f1f71c071cbcddfa39ed7f6415bfd5b3aa`. A pre-edit Git comparison confirmed the original skill was unchanged. Checkout HEAD was `8f49cad0ef67ee72b41644e0ec8a2e8ab49793dd`.

The refined implementation is **uncommitted working-tree content**, not a new accepted commit. Its scope is the twelve modified/new skill files below; agents/openai.yaml is unchanged. The specification and approved gap analysis were preserved. This report is the only new refinement record. Git status showed no application changes during the work; pre-existing staged specification and untracked gap analysis were retained.

## File-by-file changes

| File | Change |
| --- | --- |
| [SKILL.md](../skills/hilt-to-dagger-migration/SKILL.md) | Shorter entrypoint with mandatory plan and phase gates, scoped snapshot rule, progressive routing and concise technical invariants. Removed contradictory full-migration permission/default conditional-gate wording. Evaluation reference explicitly excluded from ordinary execution loading. |
| [references/execution-and-records.md](../skills/hilt-to-dagger-migration/references/execution-and-records.md) — new | Authoritative state transitions, approval/snapshot/resume/background-work contract, canonical artifact ownership, final-report timing and corrective history. PLAN.md is the sole acceptance ledger. |
| [references/discovery-and-phasing.md](../skills/hilt-to-dagger-migration/references/discovery-and-phasing.md) | Independent original-target reconstruction; initialization contracts; behavior-based phases, rollback and justified atomic cutover; register assessment required before choosing phases and before each phase. Existing inventory, risk, dependency and adapter knowledge retained. |
| [references/dagger-replacements.md](../skills/hilt-to-dagger-migration/references/dagger-replacements.md) | Only two paragraph extensions: initialization demand/thread/failure distinctions and actual lifecycle members-injection verification, including inherited fields. Technical responsibility map and everything from lifecycle ViewModel factories through workers, tests and version provenance preserved byte-for-byte. |
| [references/verification-and-closeout.md](../skills/hilt-to-dagger-migration/references/verification-and-closeout.md) | Comparable runtime diagnostics, causal corrective diagnosis, independent reconciliation, precise execution evidence and selective log retention. Replaced blanket full-log preservation and conditional manual gate; removed a redundant execution-evidence paragraph. Uses inspected, not already accepted, verification snapshots. |
| [assets/plan-template.md](../skills/hilt-to-dagger-migration/assets/plan-template.md) | Concrete revision approval, behavior/prerequisite/check/rollback fields, register input, authoritative acceptance ledger and reconstructable working-tree snapshot schema. |
| [assets/discovery-template.md](../skills/hilt-to-dagger-migration/assets/discovery-template.md) | Topic-oriented output schemas for the seven discovery responsibilities; initialization matrix and independent reconciliation; links instead of duplicate temporary ledgers. |
| [assets/phase-report-template.md](../skills/hilt-to-dagger-migration/assets/phase-report-template.md) | Compact implementation/change/concern summary with sibling automated/manual records and authoritative acceptance links. Distinct pending and explicitly accepted states; preserves final-phase report. |
| [assets/final-report-template.md](../skills/hilt-to-dagger-migration/assets/final-report-template.md) | Created only after all phase approvals; architecture, initialization, coverage, per-phase acceptance, debt, exceptions and corrective history. Pending final acceptance stays in phase records. |
| [assets/temporary-solution-register-template.md](../skills/hilt-to-dagger-migration/assets/temporary-solution-register-template.md) — new | Alternatives/feasibility/rejection assessment informs planning; proposed/active/removed/abandoned/approved-retained entries, owner, risk, consumer, removal condition and verified disposition. No-bridge decisions require reasons. |
| [assets/verification-record-template.md](../skills/hilt-to-dagger-migration/assets/verification-record-template.md) — new | Separate invocation/task/runner/count/cache/NO-SOURCE/packaging facts, failed attempts and durable selective evidence. No fresh test claim from task success alone. |
| [references/validation-scenarios.md](../skills/hilt-to-dagger-migration/references/validation-scenarios.md) — new | Maintenance-only V01–V16, supplemental snapshot/execution/register/artifact controls and inline baseline/missing/fixed source fixtures. Not runtime migration guidance or an extra application test suite. |
| [agents/openai.yaml](../skills/hilt-to-dagger-migration/agents/openai.yaml) | Unchanged, as are SKILL.md name/description frontmatter. |

No generic framework, parser project, new bundle script, external base skill or mandatory project dependency was introduced. Fixtures stayed inline because they are small.

## Requirements traceability

| Requirement | Implemented instruction / output | Maintenance validation |
| --- | --- | --- |
| SR-00 Initialization parity | Discovery initialization contracts; narrow replacement clarifications; baseline/corrective verification; discovery and final output schemas | V06/V10; demand, threading/blocking and failure-timing walkthrough |
| SR-01 Mandatory phase acceptance | Execution state table and snapshot ledger; SKILL boundary; phase/manual artifacts | V02/V03/V14/V16; pending/resume/deferral walkthroughs |
| SR-02 Meaningful phases | Discovery phase/rollback/atomic analysis; plan and temporary-register schemas | V04/V05/V08; separable versus necessary atomic boundary |
| SR-03 Plan approval | SKILL scope rules; execution transitions; revision/approval ledger | V01 plus amendment controls; generic activation remains discovery-only |
| SR-04 Canonical artifacts | Execution tree/ownership; topic guide; sibling automated/manual outputs | V03/V08; constructed two- and five-phase layouts |
| SR-05 Selective evidence | Verification evidence policy and record schema | V07; successful-output/failure/cache/packaging classification |
| SR-06 Transitional architecture | Discovery planning assessment and root register template | V04/V05/V09; active, removed, retained and reasoned no-bridge states |
| SR-07 Final closeout | Execution final/corrective records; phase/final templates | V08/V14/V15/V16; no early overall report or erased history |
| SR-08 Runtime diagnostics | Verification comparable runtime baseline and preserved policies | V10/V11/V16; baseline debt versus unresolved symptoms |
| SR-09 Causal corrections | Verification corrective protocol and follow-up ownership | V10/V11/V15; no unrelated warning-to-crash closure claim |
| SR-10 Independent completeness | Original-source reconstruction, two-way reconciliation, actual lifecycle test requirements | V12/V13/V15; three-member/two-target fixture checks and unintended-registration control |

All eleven candidates have instructions and an output/evidence location. These are traceability findings, not proof an independent migration agent will comply.

### Five additional considerations

1. **Actual accepted state:** execution contract and plan schema include scoped staged/unstaged/untracked/unsaved content, available reconstructable diff/content, exclusions, timestamps and snapshot mismatch handling. HEAD does not accept unrelated working-tree content; digests alone do not reconstruct unavailable content.
2. **Evaluation separation:** the scenario catalog is explicitly maintenance-only and linked under that label in the entrypoint. No runtime reference requires loading it.
3. **Planning register:** alternatives assessment precedes phase selection and is revisited before phases. Empty selection requires feasibility/rejection reasons and runnable cutover evidence.
4. **Actual tests:** record schema distinguishes invocation success, selected tasks, runner evidence, executed/failed/skipped cases, NO-SOURCE/SKIPPED, cache/up-to-date results and instrumentation assembly.
5. **Volume/organization:** measured below; the gate protocol and acceptance authority have single owners. Templates were shortened rather than appending competing instructions.

## Structural and preservation validation

| Check actually performed | Result / limit |
| --- | --- |
| Entire refined bundle read through IDE buffers | All thirteen files read; content matched writes; metadata matched original |
| Skill-creator quick_validate.py | Passed: “Skill is valid!”, exit 0 |
| Relative resource links and heading anchors | Nineteen links checked against the file inventory; zero missing targets or anchors |
| Markdown fences / trailing whitespace | No unbalanced fences or trailing whitespace in all thirteen in-memory file reads |
| Git diff --check | Passed, exit 0; tracked changes checked; new files additionally checked in memory |
| Bundle inventory | Thirteen files: nine original plus four purposeful additions; no scripts/extra fixture assets |
| Technical preservation | Responsibility map and ViewModel-to-end technical material in dagger-replacements.md compared exactly; only the two documented paragraphs changed |
| Metadata | agents/openai.yaml and SKILL.md frontmatter exactly unchanged |
| Scope leakage | No Showly name, local user path, original commit hash, Metro term or fixed Studio tool prefix found in reusable bundle |
| Contradiction review | Conditional gates, early overall-report creation and full-success-log retention replaced; no remaining contradiction found in the reviewed paths |

The first validator invocation with system python3 failed before validation because PyYAML was missing. A disposable environment at /private/tmp/hilt-skill-validation-20261213 installed PyYAML 6.0.4 and ran the **unchanged existing validator** successfully. No repository dependency/configuration was changed. The final validator was rerun after the small duplication/snapshot-wording corrections. Tool session logs were not copied into the bundle; the meaningful failure and recovery are preserved here.

The validator checks frontmatter/naming and unfinished entrypoint scaffolding; it does not validate DI design or stopping behavior. Link/fence/volume/fixture checks were separate in-memory JavaScript checks over IDE-read content, not new bundled validators.

## Scenario walkthrough results

These are maintainer reasoning walkthroughs against the revised instructions, **not sixteen independently executed agent tests**.

| Case | Walkthrough finding / boundary |
| --- | --- |
| V01 | Generic activation permits inspection/baseline/plan; implementation is stopped until concrete revision approval |
| V02 | Automation success leads to phase report/checklist and pending ledger, not next-phase work |
| V03 | Resumed awaiting-acceptance state remains pending; actual snapshot/background state must be inspected |
| V04 | Separable cutover requires transition assessment and revised coherent boundaries before approval |
| V05 | Necessary atomic cutover is allowed with constraints, rejected alternatives, rollback, expanded checks and explicit approval |
| V06 | Blocking IO preload changes the initialization contract; it cannot be silently called restoration |
| V07 | Successful output is compacted; unique failing assertion and runner/task/cache facts remain durable |
| V08 | Arbitrary phase counts and documentation phases retain separate records; no conflated overall/phase report |
| V09 | Bridge remains registered through verified removal or approved retained exception; historical row survives |
| V10 | Comparable original StrictMode cause becomes baseline debt; diagnostic policies and architecture remain unchanged |
| V11 | Warning removal does not close an unresolved intermittent crash |
| V12 | Independent original import/annotation/hierarchy reconstruction recovers targets missed by the original simple search |
| V13 | Component injection overload alone is insufficient; framework-route test must reach first use without test-side injection |
| V14 | Pending final manual approval leaves the last phase report/ledger pending and prohibits root final-report.md |
| V15 | Later regression gets scoped follow-up, baseline/failing control where feasible, related-site check and new acceptance |
| V16 | Approved widget/backup deferral records exact unverified scope, reason, owner and trigger; it never becomes a test pass |

Supplemental snapshot walkthrough: a shared HEAD with relevant uncommitted/IDE changes is not an accepted implementation identity. The record must capture the scoped content the user actually reviewed; mismatches stay pending. Supplemental register walkthrough: a reasoned atomic/no-bridge decision is valid; an unassessed empty table is not.

### Constructed artifact and verification-record checks

In-memory schema walkthroughs instantiated **two and five phases**, with the larger case including a documentation-only phase. Both had one PLAN.md authority, sibling phase report/automated/manual records and no root final report while final acceptance was pending. After simulated explicit acceptance, the overall report was distinct, historical phase records remained and a follow-up path was added. These are constructed layout controls, not artifacts produced by an independently operating migration agent.

Verification-record inputs were separately walked through: successful NO-SOURCE and SKIPPED tasks; a cached result containing prior runner counts; UP-TO-DATE with unknown counts; successful instrumentation assembly; and a failing runner result with observed 2 passed, 1 failed and 1 skipped. Counts here are **synthetic examples**, not app test results. Expected classifications distinguish fresh execution, prior evidence, unknown execution and packaging. Failure evidence remains separate from successful invocation metadata.

## Fixture-based completeness checks actually performed

Source fragments are retained in the maintenance reference. Checks ran in memory over those exact stored/read fixture strings.

1. Reproduced the blind spot: an Inject-on-the-same-line-as-lateinit search found **zero** members; a literal @Inject search also found zero.
2. Independently extracted original import aliases, annotated declarations and parent relationships, without using migrated registrations as the expected list.
3. Reconstructed **three member responsibilities across two concrete targets**:
   - NetworkSheet: inheritedIcons from FilterBase and directIcons.
   - BackupSheet: backup.
4. Compared missing variant registrations separately: NetworkSheet declared; **BackupSheet missing**.
5. Inspected source-order lifecycle integration separately: NetworkSheet had **no graph.inject(this) before super/first render** despite its declared injection method. Manual test-side injection would conceal this boundary.
6. Positive control: both fixed variant registrations reconciled, with both source-order lifecycle checks present before super and first render.
7. Unintended control: adding UnrelatedSheet produced an **unintended registration** rather than being silently accepted.

All assertions for these limited controls passed. The complementary extraction is fixture-specific regex/class-block reasoning, **not a Kotlin parser or general discovery tool**. Fragments contain undefined domain/host symbols and were not compiled or attached to Android. These checks do not establish real framework timing, scope identity, device behavior or production regression-test execution. The lifecycle check contract states what a real framework integration test must do.

## Original versus refined size and organization

Counting method: UTF-8 bytes of full file content; words are whitespace-separated units, including headings, tables, code and template fields. SKILL.md totals include frontmatter; body-only counts are also shown. These are not model-token measurements. All files were read through IDE buffers; values cover the bundle only, excluding this report/specification/gap analysis and the external validation environment.

| File | Original words | Refined words | Original bytes | Refined bytes |
| --- | --- | --- | --- | --- |
| [SKILL.md](../skills/hilt-to-dagger-migration/SKILL.md) | 1266 | 641 | 10255 | 5447 |
| [agents/openai.yaml](../skills/hilt-to-dagger-migration/agents/openai.yaml) | 32 | 32 | 303 | 303 |
| [references/discovery-and-phasing.md](../skills/hilt-to-dagger-migration/references/discovery-and-phasing.md) | 1107 | 1572 | 8726 | 12362 |
| [references/dagger-replacements.md](../skills/hilt-to-dagger-migration/references/dagger-replacements.md) | 1812 | 1897 | 15995 | 16708 |
| [references/verification-and-closeout.md](../skills/hilt-to-dagger-migration/references/verification-and-closeout.md) | 1312 | 1856 | 9831 | 14278 |
| [assets/plan-template.md](../skills/hilt-to-dagger-migration/assets/plan-template.md) | 735 | 405 | 6420 | 3345 |
| [assets/discovery-template.md](../skills/hilt-to-dagger-migration/assets/discovery-template.md) | 610 | 577 | 4477 | 4054 |
| [assets/phase-report-template.md](../skills/hilt-to-dagger-migration/assets/phase-report-template.md) | 528 | 226 | 4262 | 2096 |
| [assets/final-report-template.md](../skills/hilt-to-dagger-migration/assets/final-report-template.md) | 412 | 270 | 3699 | 2654 |
| [references/execution-and-records.md](../skills/hilt-to-dagger-migration/references/execution-and-records.md) | — | 869 | — | 6671 |
| [assets/temporary-solution-register-template.md](../skills/hilt-to-dagger-migration/assets/temporary-solution-register-template.md) | — | 220 | — | 1656 |
| [assets/verification-record-template.md](../skills/hilt-to-dagger-migration/assets/verification-record-template.md) | — | 199 | — | 1966 |
| [references/validation-scenarios.md](../skills/hilt-to-dagger-migration/references/validation-scenarios.md) | — | 1104 | — | 8687 |

| Aggregate | Original | Refined |
| --- | --- | --- |
| Files | 9 | 13 |
| Entire bundle | 7,814 words / 63,968 bytes | 9,868 words / 80,227 bytes |
| All Markdown, including templates/evaluation | 7,782 words | 9,836 words |
| SKILL.md body only | 1,221 words | 596 words |
| Runtime instructions: SKILL.md + runtime references | 5,497 words | 6,835 words |
| All instructions including evaluation reference | 5,497 words | 7,939 words |
| Output templates | 2,285 words | 1,897 words |
| Evaluation-only reference/inline fixtures | 0 | 1,104 words |

Entrypoint words decreased from 1,266 to 641, but **the mandatory execution contract increases the minimum discovery/execution instruction load**: original entrypoint 1,266 words versus refined entrypoint plus execution reference **1,510 words**. Advice-only use does not need the runtime execution reference. Total bundle growth is 2,054 words / 16,259 bytes; total runtime instruction growth is 1,338 words. The smaller entrypoint alone is not evidence of less total context.

### Loading policy

| Material | Mandatory versus on demand |
| --- | --- |
| Name/description metadata | Available for selection; unchanged |
| SKILL.md, 641 words | Entrypoint when the skill is used |
| execution-and-records.md, 869 words | Required before discovery/execution and on resume; owns detailed gates/artifacts/snapshots |
| discovery-and-phasing.md, 1,572 words | Discovery/design/phasing only |
| dagger-replacements.md, 1,897 words | Applicable integration sections before technical edits |
| verification-and-closeout.md, 1,856 words | Baseline/verification/corrective work |
| Templates, 1,897 words combined | Only the output currently being generated |
| validation-scenarios.md, 1,104 words | Maintenance/evaluation only; excluded from ordinary execution |

No claim is made that a full migration never needs all runtime references. The improvement is explicit routing and less duplicated template evidence, not a reduction in every workload's total instruction volume. Minor summaries in SKILL.md/templates intentionally reinforce high-risk boundaries; detailed state and acceptance ownership remain centralized.

## Remaining limitations and review boundary

No unresolved internal contradiction was identified in the completed review. This is not a guarantee of future compliance:

- Instructions and ledgers cannot authenticate user approvals, force an agent to stop or prevent background mutations mechanically.
- Snapshot reconstruction depends on access to relevant buffers/content and truthful association with the user's tested state. Unknown or sensitive content must remain an explicit limit.
- Fixture coverage is small and textual. Structural Kotlin tools and real lifecycle tests are still required where available in an actual migration.
- Walkthroughs and static checks do not establish behavioral/architectural parity, test coverage or skill effectiveness on another repository.
- **Independent agent execution: not performed. Real-repository migration validation: not performed. Android builds/device tests: not run for this documentation-only refinement.**
- The new mandatory approval contract deliberately adds coordination/context cost. Further reduction should preserve the explicit stopping and evidence requirements.
- Baseline technical debt and unresolved application symptoms are not resolved by this skill edit.

The approved refinements and maintenance validation are complete. The migration skill has not been activated, and no further implementation or migration work will proceed in this turn.

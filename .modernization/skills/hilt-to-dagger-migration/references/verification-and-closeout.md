# Verification and closeout

Read before selecting baseline checks, validating a batch or reporting completion. Use [execution and records](execution-and-records.md) for gates and artifact ownership, and the [verification record](../assets/verification-record-template.md) for command evidence. Build a verification matrix around actual graph changes and available infrastructure, not around a fixed emulator, Gradle variant name or assumed feature set.

## Baseline and evidence rules

Record the exact command and inspected implementation snapshot, variant/source set, device/API, result and meaningful evidence. Distinguish invocation success from task outcome and test-body execution. Record executed case counts, failures, skips and provenance only when observed in runner reports; source methods are not executed cases. Explicitly identify NO-SOURCE, SKIPPED, UP-TO-DATE, FROM-CACHE, excluded/not-selected tasks and unknown execution state. A task labeled successful does not establish how many tests ran. Instrumentation APK assembly proves packaging, not installation, runner execution or assertions.

When comparing a failure to baseline, distinguish matching test names from demonstrated identical causes. A previously failing screenshot name alone does not prove the pixel difference is unchanged. Preserve assertions, expected images, ignored tests and dependency versions unless modifying them is independently justified.

Dependency resolution is not behavioral testing.

Keep existing user data. Exercise the update path over the existing installation; use a separate device/profile for fresh startup. Do not uninstall, clear storage or change app IDs just to make startup pass. Use repository policy for screenshot recording and dependency baseline/lock updates.

## Comparable runtime baseline

Capture focused Logcat/crash/ANR/process-exit evidence where relevant to affected paths, with ref plus working-tree snapshot, variant, device/API, data/account and process conditions. Compare cold/warm startup, existing-data relaunch, restoration/recreation, external/widget/deep-link entry and background paths as applicable. Use separate checkouts/builds when useful without overwriting user buffers or data; record differences that prevent comparison.

Record existing StrictMode and diagnostic policy configuration. Do not suppress, disable or weaken it to obtain parity. Classify confirmed baseline debt, demonstrated migration regression and unresolved symptoms separately. Identical warnings need comparable causes, not just matching labels. Absence of a warning after moving/blocking work does not prove architectural equivalence or a crash fix. No extensive benchmarking is required; do not infer performance gains from logs or launch success.

## Corrective diagnosis

Before changing implementation for a reported defect:

1. Preserve symptom, route, affected snapshot, diagnostic evidence and process/data conditions. An input-channel disposal message alone is not a root cause.
2. Reproduce where feasible and compare original baseline under controlled conditions. Inspect the actual causal dependency path and changed demand/hook/owner, including generated/library sources when unclear.
3. Record hypotheses, supporting/contrary evidence and classification. If an intermittent crash remains unreproduced or lacks a causal trace, keep it unresolved. An unrelated warning fix does not close it.
4. For a demonstrated regression, propose the smallest causal correction and inspect structurally related sites for the same omission. Avoid unrelated startup optimizations. Add a failing control/regression check at the actual integration boundary where feasible; explain unavailable reproduction rather than inventing a failing result.
5. Reverify affected consumers, supply focused manual routes and stop for acceptance under the record contract. Preserve rejected hypotheses, rejected code approaches and later baseline evidence; link corrective follow-ups rather than overwriting history.

## Select meaningful automated checks

| Changed responsibility | Evidence to obtain |
| --- | --- |
| Binding/qualifier/module assembly | Compile affected components and reachable consumers, including distinct flavor compositions. |
| App root/default bindings | Build relevant apps; check actual startup with the production graph, not just injected test Activities. |
| Activity/retained/Fragment scopes | Identity/sharing and lifetime checks appropriate to changed owners; recreation/navigation integration. |
| ViewModel factory | Same owner/key returns stored instance; distinct owners/keys remain separate; arguments/assisted values correct; saved-state restoration supported. |
| Test bootstrap/replacements | Test graph installed before launch; shared fake identity and intended graph-local storage; separate graphs/tests isolated. |
| Worker construction | Registered class uses fresh assisted construction; unknown class delegates; persisted wrapper/inputs preserved; actual scheduling path tested where available. |
| Application/service/provider ordering | Earliest access succeeds and initializer configuration does not recursively create graphs or initialize twice. |
| Gradle/compiler/conventions | Relevant production/test source sets compile; flavor/test processors and component exposed types resolve. |
| UI hosts/screenshot helpers | Existing UI/screenshot comparisons and affected instrumentation paths; no new visual baseline merely to pass. |
| Final cleanup | Repeat source/configuration and resolved dependency audit, compile app variants, targeted DI/lifecycle tests and repository formatting/guards. |

Run the target's actual Gradle/build tasks, discovered from its configuration. A conceptual command shape is:

```text
./gradlew :application:assembleVariant :feature:testVariantUnitTest
./gradlew :application:dependencyInsight --configuration variantRuntimeClasspath --dependency hilt
```

These are command shapes, not assumed task/module names. Substitute observed module/configuration names, use the existing wrapper and run commands according to the execution environment. Include convention/included builds where they can inject dependencies.

Prefer the smallest meaningful regression set plus transitive consumers. Broaden when changes, new failures or incomplete coverage justify it. Avoid rerunning an expensive full suite after documentation-only closeout. Preserve prior test evidence as prior evidence.

## Independent integration reconciliation

Use the [independent baseline reconstruction](discovery-and-phasing.md#independent-target-reconstruction) per phase and at final review, alongside source search. Check the expected original responsibilities against actual replacements in both directions, including scope/owner and lifecycle timing, not just method names. Document the two methods, source snapshots and limitations.

For members injection, validate the real attach/create path and first injected-field read. A test that calls component.inject before launch cannot prove automatic lifecycle wiring. For workers distinguish construction, scheduling, execution and backend delivery. For a production root distinguish test-root substitution from actual startup. Retain precise failing controls where a fix is claimed.

## Source/configuration audit

Search each module and source set, build logic, catalog/settings, root scripts, manifests, test runners/applications, CI, resources, shrinker/configuration files and checked-in dependency reports. Include indirect convention/plugin references and helper module names.

Classify every match:

- Active production/test Hilt API or graph requirement.
- Active build/plugin/compiler/dependency requirement.
- Unused declaration proposed for authorized cleanup.
- Historical report/documentation.
- Unrelated application content or test fixture.
- Generated/stale local output.
- Inaccessible/excluded/unsupported surface.

Require zero unexplained active matches within the stated scope, not zero literal occurrences of the word Hilt. Preserve content/history and do not delete stale generated trees indiscriminately. Record counts at a named snapshot: writing reports itself changes documentation match counts.

## Resolved dependency audit

Check representative reachable production runtime/compile, test runtime and processor/plugin configurations, including distinct flavors and shared conventions. Inspect included build/plugin classpaths separately where normal app dependency reports cannot show them.

A dependencyInsight query filtered by hilt is useful but only covers the named configuration. Inspect full output when indexed or incremental output is truncated; durable retention follows the selective evidence policy below. A nonzero/failed reporting command is not evidence of absence; use a supported explicit configuration or report the gap.

Record each checked configuration and whether Hilt appears directly or transitively, its origin, and the safe removal. Inspect a shared version key before deleting it. Compare expected dependency changes using repository guards/locks. Retain ordinary Dagger runtime/compiler, injection APIs and unrelated KSP/KAPT consumers.

If cleanup is approved, repeat the relevant queries after the actual edit. Do not claim a resolved graph result for configurations that were never queried. An unused catalog declaration can be removed even though it never appeared on a classpath; explain that distinction.

## Selective durable evidence

Summarize successful builds and dependency queries with exact invocation, inspected scope/configuration, observed outcomes and important limits. Do not retain full successful build logs, repeated warning blocks or entire dependency trees by default. Keep full machine-readable output, traces, XML, unique failures or unresolved diagnostic evidence when needed to substantiate/revisit findings.

Extract critical results and excerpts from transient tool logs into durable records; a disappearing session-log link alone is insufficient evidence. Retain failed attempts separately, with cause, classification and which later check establishes recovery. Deduplicate bulk only after checking that unique failure/history evidence survives. Redact credentials, tokens and personal data; state relevant redaction limits. Do not delete historical evidence to manufacture a clean result.

## Manual acceptance

Supply actual routes in the target app, not generic instructions to “test everything.” Pick journeys that reach the changed injection paths and explain expected behavior. Adapt these categories to existing features:

| Category | Journey to specify | Expected preservation |
| --- | --- | --- |
| Existing-data startup | Relaunch over existing data and inspect saved content/preferences. | Data, images/loading and startup triggers intact. |
| Feature ownership | Navigate between list/detail items or equivalent screens, return and reopen distinct IDs. | Correct instance/arguments, no duplicates or wrong-item state. |
| Mutations/persistence | Change an available setting or saved item, restart and verify; undo if supported. | Same persistence, sharing and user-visible result. |
| State/lifecycle | Rotate/resize with a meaningful query/detail open; background/return and follow an existing valid deep link. | Correct destination, owner, inputs and Back behavior. |
| Background/offline | Exercise normal scheduling; disconnect/reconnect and inspect cached/offline/recovery behavior. | Same work policy and user-visible recovery. |
| Fresh startup | Use a separate profile/device to exercise first-run setup. | New graph and initial data flow function without erasing existing data. |
| Additional consumers | Launch other apps/catalogs/services sharing the affected modules if present. | Same integration/behavior. |
| Delivery/retry | Exercise only available, authorized backend/message scenarios. | Record actual delivery/retry separately from a successful local navigation check. |

Ask for each result and relevant observations. If a user explicitly skips a path, record the scope exclusion and do not repeatedly ask or mark it tested. A sync pass does not establish forced backend retry; ordinary recreation does not establish device-wide process death; a successful build is not a performance benchmark.

Every phase requires explicit acceptance under the execution contract, including a phase without a manual journey. Keep unanswered checks pending; distinguish an explicitly approved scoped deferral from a pass. Record results in the manual record and acceptance only in the authoritative ledger.

## Review earlier reports

For every concern/retention entry, inspect the current code and choose a state:

- Resolved with current evidence and affected test result.
- Still required by a named consumer, with cleanup condition.
- Accepted policy/scope limitation with actual user input.
- Baseline/test-infrastructure follow-up with evidence.
- Blocked by a concrete unresolved choice; request direction.
- Not yet verified.

Retain historical context without presenting an old adapter or pending approval as today's active state. Update authoritative summaries and provide links to detailed evidence in the target's generated records.

## Final report and completion

Only after all phase approvals, create the overall report separately from the final phase report. Until then, retain pending status in the last phase report and PLAN.md. It should summarize initial/final graphs, module coverage, decisions, compatibility bridges and their closure, dependency changes, automated/manual results, unresolved concerns and accepted limits.

Mark complete only when active Hilt integration has been replaced, authorized dependency cleanup is verified, graph ownership/persistence invariants have evidence and the agreed validation gates are met. If a requested capability remains blocked or a required check is unanswered, report partial completion accurately.

Historical content, unmeasured coverage, baseline failures and accepted limits can remain without pretending they were fixed or tested. State final status within the verified scope. A successful DI migration does not authorize starting the next framework migration, committing or publishing changes.

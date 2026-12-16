# Verification and closeout

Use [execution and records](execution-and-records.md) for gates/snapshots and [verification records](../assets/verification-record-template.md) for observed evidence. This guide applies to JVM and Android targets as present; do not invent device gates for a JVM-only project.

## Baseline and comparable diagnostics

Record command/check, implementation snapshot including relevant working-tree content, selected variant/source set, toolchain, environment/device/API, process/data/account conditions, observed result/exit/duration and limitations. Reuse credible prior evidence only with provenance and unchanged relevant inputs.

Compare representative original and migrated startup, affected interactions, cold/warm or background-only entry, restoration and external paths where applicable. Capture focused runtime exceptions, Logcat/crash/ANR/process-exit evidence and existing StrictMode/diagnostic policy on Android. Preserve policies: suppression or absence of a warning is not parity. Match causes under comparable conditions, not just test names or message labels.

Keep user data; test fresh install on a separate profile/device where needed. Do not uninstall, clear storage, rename app IDs, overwrite screenshots, change assertions or regenerate guards to hide a regression. Record environmental differences. No extensive benchmarking is required; launch success is not performance evidence.

## Execution evidence

Distinguish command success, selected task outcome and actual runner execution. Record observed executed/failed/skipped counts and runner-report provenance, or unknown. Source method counts, discovery counts and executed cases differ. Identify NO-SOURCE, SKIPPED, excluded/not-selected, UP-TO-DATE and FROM-CACHE tasks explicitly; no fresh test-body claim follows from them. Instrumentation APK compilation/assembly is packaging, not installation, device execution or assertions.

A fake graph does not prove production bootstrap; worker construction does not establish scheduling/execution/backend delivery; source cleanup is not resolved dependency cleanup. Record failed attempts independently, their actual causes and the later check establishing recovery.

## Meaningful checks

| Responsibility | Evidence |
| --- | --- |
| Plugin/toolchain/metadata | Real affected modules/source sets, upstream compiled bindings and owning app/test graphs; exact selected release compatibility |
| Roots/scopes/children | Authoritative parent identity, child isolation, visibility, inputs, disposal and per-test fake isolation |
| Deferred/collections | Provider repeated creation versus Lazy caching, creator-map demand, key representation and actual lookup |
| Assisted/members | Parameter identity and repeated-type identifiers; original targets versus actual native APIs and real lifecycle first use |
| Android ownership | ViewModel store/key/extras/saved-state, recreation, early provider/factory access and persisted work routes |
| Runnable checkpoints | Build/install/launch and representative changed-path interaction for all affected applications; explicit unavailable gates |
| Cleanup | Source/configuration plus resolved runtime/test/processor/plugin/included-build audits and repository guards |

Use discovered task names and supported configurations, not assumed module/variant names. Documentation-only phases may carry recent runtime evidence only with provenance and unchanged application/build inputs. They still require acceptance. Prefer meaningful focused checks plus affected consumers; broaden for new changes/failures/gaps.

## Independent audit and removal

Follow the [original-target reconstruction](discovery-and-phasing.md#independent-completeness). Report methods, original/current snapshots, exclusions, missing and unintended mappings, owner/initialization parity and actual resolution limits. Real lifecycle tests must not bypass automatic injection with manual setup.

Audit all applicable source sets, included/convention builds, catalogs, plugin registrations, processors, generated references, test bootstraps and configuration. Classify active project DI, temporary interop, retained SDK transitives, tooling injection, unused declarations, history, fixtures, generated output and inaccessible paths separately.

Inspect resolved compile/runtime/test/processor/plugin classpaths for the agreed removal definition. A failed query or truncated search cannot prove absence. Inspect full output when needed; retain only purposeful evidence. Trace retained coordinates and shared version-key consumers. Repeat relevant audits after removal; preserve unrelated KSP/kapt. Surface incompatible zero-artifact requirements rather than excluding a necessary SDK silently.

## Corrective diagnosis

Preserve symptom, route, exact snapshots and diagnostic evidence before a change. Compare original baseline in isolated checkouts/builds where useful without overwriting buffers/data. Establish the causal dependency/hook/owner delta, inspecting generated/library implementations when uncertain. Classify baseline debt, confirmed regression or unresolved observation.

An input-channel disposal message is not a cause; a warning disappearing does not resolve an intermittent crash. If unreproduced, retain that status and limits. For confirmed regressions, use the smallest causal correction, inspect related sites, obtain a failing control and actual integration-boundary regression evidence where feasible. Record unavailable reproduction honestly; do not substitute unrelated startup optimization.

Reverify affected paths, supply focused manual routes and stop for acceptance. Preserve original hypotheses, contrary evidence, rejected fixes and subsequent baseline findings. Post-acceptance work uses a scoped follow-up with new acceptance; historical approvals remain historical.

## Durable evidence and acceptance

Compact successful builds/dependency trees into exact observed summaries. Keep unique failures, assertions, focused traces, relevant test XML or other raw outputs when reproducibility/unresolved analysis needs them. State each raw artifact's purpose; redact secrets. Copy critical facts from transient logs into durable records. Deduplicate only after preserving unique failure/history evidence.

Manual records identify route, expected preservation, actual observation, snapshot/environment and Pass/Fail/Deferred/Not tested/Pending result. Approval never turns a deferred check into a pass. A journey, scheduling check or smoke test establishes only its observed scope.

Reconcile inventory, initialization contracts, temporary register and all carried concerns before acceptance. Unanswered checks remain pending unless explicitly dispositioned by the user with scope/owner/follow-up. After all phase approvals, create the overall report separately from the final phase report; retain debt, unresolved findings and accepted exceptions. Do not start another migration or publish/commit/push.

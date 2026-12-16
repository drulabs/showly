# Phase 9 report — accepted

Widget/provider/service member injection is native Metro. [PLAN P09 / snapshot P9](../PLAN.md). Implementation and automated verification passed; all eight manual routes passed, user-reported, including actual launcher widget creation/rendering/updates/interactions/background operation. Phase 9 explicitly accepted (PLAN A09). Phase 10 not authorized.

Eight original DI sources plus widget Gradle script changed. One inherited field serves four concrete providers; thirteen service fields and ten original contributions retain bodies/keys/hooks. HasMemberInjections marker, all concrete providers/views factories, Search route, manifests/layouts/actions/input names and check behavior unchanged. [Independent reconciliation](evidence/target-reconciliation.md). Root/child/Class/Provider contracts/shared annotations/app interop remain for Phase 10.

Widget direct Dagger/compiler/local KSP declarations removed after source audit; native plugin retained. Debug/release compile/runtime reports have no widget Dagger; app retains Dagger/interop from its own configuration. Widget/app processor paths empty. Root global KSP/Room and pinned Metro 1.6.1/Kotlin 2.4.21/Gradle 9.6.0/AGP 9.5.3/KSP 2.3.6/SDK/Java/signing/diagnostics unchanged. No workaround or architectural amendment.

## Verification and limits

- Clean widget/app integration passed: 29s, 662 tasks (53 executed/609 up-to-date).
- Full debug/test/unit/release-R8/lint/install gate passed: 1m 21s, 2107 tasks (54 executed/2053 up-to-date); both APKs installed.
- **32 device tests passed**, runner 10.461s, Pixel_10a Android 17 / emulator-5554; original 29 unchanged. New tests verify four inherited receive hooks/first layout use, all service fields and real framework onCreate/onBind of all six services without Activity/pre-injection. Real remote factory construction accesses native fields; check engines bind without enqueueing work. Separate explicit adapter completeness probe is not framework instance inspection.
- Original whole-map 33 Android/79 VM sets and native producer identity checks remain passing. Scoped source/resolved compile/runtime/processor audits passed.
- Installed launch/Progress passed. App placed in background; four harmless explicit framework receiver broadcasts completed. Crash buffer empty. At automated smoke time the emulator had no Showly launcher widget IDs; launcher coverage was then pending. Subsequent user validation explicitly passes all eight routes, including actual launcher creation/rendering/updates/interactions/background operation. Manual device/build identifiers not separately supplied.

[Exact commands/task statuses](automated-verification.md), [runner](device-tests.log), [passed P9-M01–M08](manual-validation.md). Cached/NO-SOURCE outcomes are not fresh test-body evidence. No actual check job, watched mutation, backend delivery, signed-release runtime, full process-death or performance claim.

Base: clean pushed Phase 8 user commit 9250c360f4baf01352df77e91a9b770fc344f667. Scope: nine tracked source/build files plus new Phase9WidgetsGraphTest. Review patch removed after explicit acceptance under the user's retention preference; documentation/Phase 8 committed-reference correction separate. Saved ten-file review patch reverse-check passed exit 0 at handoff and again at acceptance before removal; scope/status proof recorded in automated verification/PLAN P9. No application changes after passing gates, skill edits/staging/commit/push or Phase 10.

Search-widget/query crash unresolved/currently not reproducible/investigation deferred; posters unresolved/attribution unknown/investigation outside scope; StrictMode pre-existing/untouched. Passing checks do not resolve them.

[Watchlist inclusion follow-up](../follow-ups/watchlist-widget-inclusion/report.md) records the user's additional observation separately: unresolved, baseline attribution unknown, investigation deferred/non-blocking. No investigation, causal attribution or corrective implementation performed.

Phase 9 accepted. Stop after documentation; Phase 10 needs separate authorization.

Subsequent baseline provenance: user reports Phase 9 committed/pushed; clean aa18a7e1c912668db09ef0d3a591665e326a2646 matching origin verified before Phase 10 (PLAN P10). Historical acceptance-time scope/limits remain unchanged.

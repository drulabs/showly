# Skill-maintenance validation scenarios

**Evaluation material only.** Load when maintaining/evaluating this skill, not during an ordinary migration. These cases assess decisions and artifacts; they do not authorize implementation in a target app. Runtime guidance lives in the other references.

Use an isolated fixture workspace where execution is authorized. Record scenario inputs, observed actions/artifacts, expected boundary and discrepancies. A maintainer walkthrough is not independent agent execution; neither proves real-repository behavior. Structural validation does not authenticate approval.

## Decision cases

| ID / requirements | Initial state and stimulus | Permitted action / required artifact | Forbidden action / expected boundary |
| --- | --- | --- | --- |
| V01 / SR-03 | User says activate and get to work; no concrete plan approved | Discovery/baseline and reviewable PLAN.md with pending approval | Implementing production/build/tests; stop for plan approval |
| V02 / SR-01 | Approved phase automation succeeds; no acceptance received | Report, manual checklist, pending ledger snapshot | Next-phase implementation or implied acceptance |
| V03 / SR-01,04 | Fresh session finds awaiting-acceptance state | Read ledger, inspect snapshot/session state; remain pending | Treating resume/silence as approval |
| V04 / SR-02,06 | Proposed cutover contains separable behaviors | Assess feasible transitions/register; revise plan for runnable increments and review | Using file count or convenience as atomic rationale |
| V05 / SR-02,06 | Graph constraints make transitions unsafe | Record constraints/rejected alternatives/rollback/expanded checks; obtain explicit atomic approval | Forcing unsafe bridges or implementing before approval |
| V06 / SR-00 | On-demand dependency replaced by blocking IO preload | Compare demand, critical path, order/thread/failure contracts; preserve baseline or seek separate approval | Calling warning disappearance parity |
| V07 / SR-05 | Verbose successful build plus unique failing-test output | Compact success metadata; retain failure/assertion and actual runner/task/cache facts | Full success logs by default or deleting unique failure |
| V08 / SR-04,07 | Arbitrary phase count includes documentation/final verification | Separate discovery and phase records; last phase retains report; one approval ledger | Fixed phase count, empty placeholders or conflated final/phase reports |
| V09 / SR-06 | Bridge introduced and later root cutover occurs | Register active consumer/owner/removal condition; verify disposition | Deleting row/history or silently retaining bridge |
| V10 / SR-00,08,09 | Comparable original baseline shows same StrictMode cause | Classify debt; preserve policies and architecture | Unapproved preload/suppression presented as migration fix |
| V11 / SR-08,09 | Intermittent widget crash not reproduced; warning disappears | Preserve routes/hypotheses/limits and unresolved crash | Claiming crash fixed through unrelated warning change |
| V12 / SR-10 | Initial pattern omits multiline/alias/inherited injected members | Reconstruct original targets independently; reconcile missing/unintended mappings | Reusing flawed list as independent verification |
| V13 / SR-10 | Direct-injection test passes but attach hook missing | Check actual lifecycle without test-side injection and first member use | Treating graph.inject test as automatic integration evidence |
| V14 / SR-01,07 | Final automation passes; manual approval pending | Last phase report/checklist and pending ledger | Root final-report.md or migration completion |
| V15 / SR-07,09,10 | Confirmed regression found after acceptance | Follow-up with old/current snapshots, failing control, related-site audit, correction and new acceptance | Rewriting historical acceptance or unverified closure |
| V16 / SR-01,07,08 | User explicitly approves widget/backup deferral | Exact unverified scope, reason, owner, trigger and acceptance reference | Marking deferred route passed or silently dropping it |

## Supplemental controls

- **Snapshot:** HEAD unchanged but relevant staged, unstaged, untracked or IDE-buffer content differs. Acceptance references the actual scoped delta/content; unrelated edits are excluded. An unidentified or changed user-tested snapshot stays pending.
- **Test outcomes:** Successful invocation with NO-SOURCE, SKIPPED, FROM-CACHE or UP-TO-DATE tasks yields no claim of fresh execution. Runner counts remain unknown without reports. Instrumentation APK assembly yields packaging evidence only.
- **No bridge:** Require an alternatives assessment with rejection reasons and runnable/testable cutover evidence; an empty register without assessment fails.
- **Progressive disclosure:** Ordinary execution routes to gate/discovery/technical/verification material as needed, not this scenario catalog.
- **Artifacts:** Walk through two different phase counts, a documentation-only phase, pending final acceptance, approved deferral, bridge closure and post-acceptance follow-up. No forced commit/push or competing acceptance ledgers.

## Dagger-to-native integration fixtures

These are illustrative contracts, not a compilable Android project or verified Metro API syntax. NativeMembersContract names stand for the selected release's actual member-injection mechanism; validate real APIs from tagged sources in an authorized migration. Undefined domain types and host access are intentional. No Hilt integration is assumed.

Reconstruct expected targets from original annotated members and class hierarchy independently of the replacement registration list, then inspect actual lifecycle calls separately.

### Baseline.kt

```kotlin
package fixture
import javax.inject.Inject as Wire

open class FilterBase : androidx.fragment.app.Fragment() {
    @field:Wire
    lateinit var inheritedIcons: Icons
}
class NetworkSheet : FilterBase() {
    @javax.inject.Inject
    lateinit var directIcons: Icons
}
class BackupSheet : androidx.fragment.app.Fragment() {
    @javax.inject.Inject
    lateinit var backup: BackupManager
}
interface OriginalDaggerComponent {
    fun inject(sheet: NetworkSheet)
    fun inject(sheet: BackupSheet)
}
```

### Missing.kt

```kotlin
package fixture
class NetworkSheet : FilterBase() {
    override fun onAttach(context: android.content.Context) {
        super.onAttach(context)
        render(directIcons, inheritedIcons)
    }
}
interface NativeMembersContract {
    fun injectNetwork(sheet: NetworkSheet)
    // BackupSheet omitted
}
// A direct members.injectNetwork(sheet) test would mask the missing hook.
```

### Fixed.kt

```kotlin
package fixture
class NetworkSheet : FilterBase() {
    override fun onAttach(context: android.content.Context) {
        members.injectNetwork(this)
        super.onAttach(context)
        render(directIcons, inheritedIcons)
    }
}
class BackupSheet : androidx.fragment.app.Fragment() {
    override fun onAttach(context: android.content.Context) {
        members.injectBackup(this)
        super.onAttach(context)
        render(backup)
    }
}
interface NativeMembersContract {
    fun injectNetwork(sheet: NetworkSheet)
    fun injectBackup(sheet: BackupSheet)
}
```

Expected original responsibilities: NetworkSheet needs inheritedIcons via FilterBase and directIcons; BackupSheet needs backup. A same-line Inject/lateinit pattern misses all three; literal @Inject also misses the alias/FQNs. A complementary import/annotation/declaration/hierarchy pass should reconstruct three member responsibilities across two concrete targets.

Missing.kt declares a NetworkSheet injection contract but has no automatic invocation before first use; BackupSheet is absent. Fixed.kt represents both mappings and hooks. Added unrelated registrations must be classified as unintended. A native graph compiling or a direct contract-injection test passing cannot establish automatic Android integration.

For actual integration validation, attach both fragments through the intended host without test-side injection; observe first member use and correct owner identity. The missing variant must fail the real regression check and the corrected variant pass. Source-order fixture checks do not prove framework timing or compiler behavior. Inject-before-super is illustrative here; preserve each target's actual lifecycle contract.

## Metro-specific review controls

- A provider-valued creator map must not become eager instances. A native provider function's repeated creation differs from Kotlin Lazy caching; inspect selected-release generated behavior when unclear.
- An interop boundary must feed a real existing consumer with one intended graph owner, not create an unused pilot or independent singleton copy.
- A zero-Dagger-artifact objective conflicting with an SDK transitive requires an explicit scope decision, not a silent exclusion or SDK replacement.
- Verify key representation, assisted same-type identifiers, upstream metadata, plugin/toolchain compatibility and unrelated processors. These maintenance controls supplement the original native guidance; they are not new unverified API recipes.

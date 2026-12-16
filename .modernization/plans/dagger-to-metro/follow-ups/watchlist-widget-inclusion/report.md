# Watchlist inclusion in widgets — unresolved observation; investigation deferred

Reported during Phase 9 manual validation and explicit acceptance (PLAN A09), 2026-12-15 IST; exact message timestamp unavailable.

User observations:

- Watchlisted movies appear under Movies Progress.
- Unreleased watchlisted movies appear under Movies Calendar.
- Watchlisted shows do not appear under Shows Progress.

Affected snapshot: accepted Phase 9 snapshot P9 over accepted Phase 8 commit 9250c360f4baf01352df77e91a9b770fc344f667. All eight Phase 9 manual routes passed, user-reported, including actual launcher widget creation, rendering, updates, interactions and background operation. User IDE context reports successful app build/run. Manual device/build identifiers, item titles, logs and comparable baseline results were not separately supplied.

Status: unresolved; baseline attribution unknown. Baseline behavior has not been established. Whether these observations reflect intended behavior, an existing issue or a migration regression is undetermined. No root-cause hypothesis, causal attribution or corrective change is recorded; no investigation performed.

Disposition: investigation deferred at the user's explicit instruction; this observation does not block Phase 9 acceptance. Owner: user/future separately authorized follow-up. Trigger: explicit investigation authorization; establish and compare baseline behavior before attributing it. No investigative or corrective implementation is currently authorized.

This observation is separate from the unresolved intermittent Search-widget/query crash (currently not reproducible, investigation deferred), missing posters (baseline attribution unknown, investigation outside migration scope) and pre-existing StrictMode debt. Existing verification limitations remain unchanged. Phase approval does not resolve this observation.

Links: [PLAN A09 / accepted snapshot P9](../../PLAN.md), [Phase 9 manual record](../../phase-9/manual-validation.md), [Phase 9 report](../../phase-9/report.md).

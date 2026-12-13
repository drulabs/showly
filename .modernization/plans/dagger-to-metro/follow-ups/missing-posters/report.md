# Missing posters — unresolved observation; investigation deferred

Reported during user manual validation of Phase 4, accepted in PLAN A04 on 2026-12-14 (exact message timestamp unavailable).

User observed that a few movies and shows did not load their posters. They consider this possibly pre-existing and explicitly place further investigation outside the Dagger-to-Metro migration. Phase 4 is approved with this observation retained.

Affected snapshot: Phase 4 application delta over accepted Phase 3 commit 056ee28707b797ea83a862fa3f03465bcbf484c4, as identified by PLAN snapshot P4. User IDE context reports successful app build/run. Specific titles, routes, device/build, image URLs, error responses, reproducibility and logs were not supplied.

Status: unresolved; baseline attribution unknown. Pre-existing behavior is a hypothesis, not a verified finding. No cause, migration regression or fix established; no investigation or application change performed for this observation.

Disposition: investigation deferred at the user's instruction, outside migration scope. Owner: user/future separately authorized follow-up. Trigger: explicit investigation authorization, preferably with affected titles/routes, reproduction steps and image/network/log evidence, then compare with the accepted pre-Phase-4 baseline before attributing causality. Phase approval and passing smoke/tests do not establish poster-loading correctness for every title or resolve this observation.

This is separate from the existing unresolved intermittent Search-widget/query crash and pre-existing StrictMode debt. No speculative image loading, caching, network, startup or diagnostic-policy change is authorized.

Links: [PLAN A04 / accepted snapshot P4](../../PLAN.md), [Phase 4 manual record](../../phase-4/manual-validation.md), [Phase 4 report](../../phase-4/report.md).

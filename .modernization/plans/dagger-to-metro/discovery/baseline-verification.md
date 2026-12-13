# Automated baseline verification — B0

**Snapshot:** [PLAN B0](../PLAN.md#snapshot-b0--inspected-baseline-not-a-new-phase-acceptance), committed unchanged application/build/test content at fb4c5f8260b60d2eb13333be8dc656215159f500. Discovery date: 2026-12-13, IST.  
**Environment:** macOS 27.0.1 aarch64, toolchain in architecture.md; connected emulator-5554, installation reports Pixel_10a / Android 17.  
**Limits:** no benchmark, full backup restore, queued backend delivery, exhaustive process-death test or signed release execution.

## Commands and observed evidence

| ID / exact invocation | Status | Actual task/runner result | Execution/cache/count limits |
| --- | --- | --- | --- |
| B01 / git status --short --branch; git rev-parse HEAD; git log -1 --format='%h %s' (read-only commands chained with &&) | Exit 0 | Clean experiment/metro, local tracking origin/experiment/metro; full B0 ref | Repeated before documentation writes; production baseline remained unchanged |
| B02 / ./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug --console=plain | Exit 0, BUILD SUCCESSFUL in 21s | 2176 actionable tasks: 39 executed, 2137 up-to-date; configuration cache reused | Full output inspected. App/test APK assembly is packaging, not device tests. R8 UP-TO-DATE. :ui-discover:testDebugUnitTest executed; seven other non-NO-SOURCE unit tasks UP-TO-DATE; 23 unit tasks NO-SOURCE. Runner unit case totals unknown/not extracted. |
| B03 / ./gradlew --version | Exit 0 | Gradle 9.6.0; launcher Oracle Java 21.0.1; daemon Java 25 criterion | Actual daemon vendor/patch unknown |
| B04 / dependency queries in dependency-audit.md | All exit 0 | App runtime/debug/release/unit/androidTest reports and debug processor report read in full | Source removal and all-configuration removal not claimed; initial repeated-task audit limitation recorded |
| B05 / command -v android && command -v adb && adb devices | Exit 0 | Android CLI and adb available; emulator-5554 connected | Device availability only |
| B06 / android describe --project_dir=/Users/dru/gitbase/showly | Exit 0 | Debug app APK exists at app/build/outputs/apk/debug/app-debug.apk; release listing absent | Wrote generated .gradle/init.gradle.kts, no tracked source/build change; no release package claim |
| B07 / ./gradlew :app:installDebug :app:installDebugAndroidTest --console=plain | Exit 0, BUILD SUCCESSFUL in 10s | Both APKs installed on one device; 728 actionable tasks: 2 executed, 726 up-to-date | Existing app data retained; no uninstall/clear. APK installation alone is not test behavior |
| B08 / instrumentation command below | Exit 0 | **OK (9 tests), 2.793 seconds** | Fresh runner execution: four App/worker/identity tests plus unknown-worker fallback (five), three factory/store/saved-state tests, one four-Fragment attachment test. No failures; skip count not separately emitted. |
| B09 / git status --short --branch && git diff --check | Exit 0 before record writes | Baseline clean and whitespace check passed | New discovery docs created afterward; no implementation modifications |

Instrumentation invocation:
```text
adb -s emulator-5554 shell am instrument -w -e class com.michaldrabik.showly2.di.FragmentMembersInjectionTest,com.michaldrabik.showly2.di.GraphViewModelFactoryTest,com.michaldrabik.showly2.di.AppGraphTest com.michaldrabik.showly2.debugoss.test/androidx.test.runner.AndroidJUnitRunner
```

Small [device runner output](device-tests.log) retained because it establishes the fresh test count. Successful megabyte build/dependency outputs are summarized here rather than copied into the repository.

## What the tests establish

FragmentMembersInjectionTest launches MainActivity and attaches the four corrected concrete Fragments through FragmentManager without manual test-side injection. It checks injected getters at CREATED, not full views/file operations. AppGraphTest proves selected app-scoped identities, child-case sharing/isolation, four worker constructions/freshness/fallback, and early worker configuration before Application.onCreate. Its direct injectAndroid calls are not lifecycle proof for every registered target. Factory tests establish AndroidX store/key/default argument/saved-state behavior with a controlled owner. Workers are constructed, never doWork/enqueued by these tests.

User acceptance of the full Dagger implementation, widget follow-up and four-Fragment correction is the prior manual baseline. No new broad discovery/search/settings/widget journey was executed in this discovery turn. Fresh tests do exercise production App startup and framework Fragment attachment, but are not complete manual UX coverage.

## Attempts and limitations retained

- Repeating :app:dependencies for five configurations executed one final configuration, so separate reports were needed. Only observed emitted configurations are claimed.
- Some tagged web URLs failed; bounded curl retrieved pinned interop/scopes. An earlier orchestration call lost its host/result; no source mutation or successful retrieval was claimed for that interrupted call. Session inventory showed no surviving command from it.
- Existing AGP option deprecations and ByteBuddy/Unsafe warnings occurred; no suppressions or toolchain changes applied.
- Metro plugin/runtime compilation is deliberately not yet attempted because application/build implementation requires plan approval. Kotlin 2.4.21 exact compatibility is a Phase 1 gate.
- StrictMode disk/TLS findings remain pre-existing, accepted and unchanged. Current disposition, corrected during revision 2 review: the intermittent Search-widget/query crash is unresolved, currently not reproducible; further investigation is deferred. The baseline acceptance and nine passing tests do not establish resolution or a verified causal fix.
- No signed release packaging: previous missing-keystore limit retained; successful cached R8 is not new signed release evidence.

Revision 2 is documentation/design-only: no build or device tests were rerun for rephasing. The results above retain their original B0 provenance and do not validate the proposed mixed-native checkpoints.

Acceptance and permitted next action are owned solely by [PLAN](../PLAN.md).

# Generated root and demand evidence

Bridge-free Phase 2 debug classes inspected with:
`javap -p -c -classpath app/build/tmp/kotlin-classes/debug 'com.michaldrabik.showly2.di.AppComponent$Impl'` (shell-227, exit 0).

Constructor takes the factory-supplied Context, wraps that input, constructs only the existing module holder objects, then invokes init/init2/.../init7. The seven initializer bodies initialize provider/factory/deferred map fields; inspected instructions contain no direct Provider.get, preference access, Room open or client construction call. Provider fields use dev.zacsweers.metro.Provider; the Android registry's public boundary remains Map<Class<?>, javax.inject.Provider<AndroidMembersInjector>>. This is generated-root inspection, not an allocation trace of all transitive SDK internals.

Runtime evidence is stronger for the selected contracts: all 13 focused device tests pass (device-tests.log). CountingDispatchers stays at zero through root creation, worker-factory retrieval, Android registry retrieval and child registry retrieval; first real App injection creates it once. Repository/repeated injection/worker consumers share that graph-owned object; separate app graphs isolate it. Actual MainViewModel cases share within one child and isolate across children. Existing saved-state/store/key and early WorkManager tests pass.

No preloads, extra production root, eager creator map, readiness barrier or diagnostic suppression was added. Existing blocking initialization/provider bodies remain unchanged. Broader SDK timing/performance, full process death and launcher/service journeys are not established by these checks.

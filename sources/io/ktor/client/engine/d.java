package io.ktor.client.engine;

import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.util.CoroutinesUtilsKt;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import la.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d implements HttpClientEngine {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f68724e = AtomicIntegerFieldUpdater.newUpdater(d.class, "closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f68725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.f f68726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f68727c;

    @NotNull
    private volatile /* synthetic */ int closed;

    public d(@NotNull String engineName) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        this.f68725a = engineName;
        this.closed = 0;
        this.f68726b = kotlin.g.lazy(new oc.a() { // from class: io.ktor.client.engine.b
            @Override // oc.a
            public final Object invoke() {
                return d.d(this.f68722a);
            }
        });
        this.f68727c = kotlin.g.lazy(new oc.a() { // from class: io.ktor.client.engine.c
            @Override // oc.a
            public final Object invoke() {
                return d.c(this.f68723a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext c(d dVar) {
        return CoroutinesUtilsKt.SilentSupervisor$default(null, 1, null).plus(dVar.getDispatcher()).plus(new CoroutineName(dVar.f68725a + "-context"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineDispatcher d(d dVar) {
        CoroutineDispatcher dispatcher = dVar.getConfig().getDispatcher();
        return dispatcher == null ? HttpClientEngineBase_jvmKt.ioDispatcher() : dispatcher;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (f68724e.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element element = getCoroutineContext().get(Job.Q8);
            CompletableJob completableJob = element instanceof CompletableJob ? (CompletableJob) element : null;
            if (completableJob == null) {
                return;
            }
            completableJob.complete();
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    @Nullable
    public abstract /* synthetic */ Object execute(@NotNull u uVar, @NotNull jc.c cVar);

    @Override // io.ktor.client.engine.HttpClientEngine
    @NotNull
    public abstract /* synthetic */ HttpClientEngineConfig getConfig();

    @Override // io.ktor.client.engine.HttpClientEngine, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.f68727c.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    @NotNull
    public CoroutineDispatcher getDispatcher() {
        return (CoroutineDispatcher) this.f68726b.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    @NotNull
    public Set<e> getSupportedCapabilities() {
        return HttpClientEngine.DefaultImpls.getSupportedCapabilities(this);
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public void install(@NotNull HttpClient httpClient) {
        HttpClientEngine.DefaultImpls.install(this, httpClient);
    }
}

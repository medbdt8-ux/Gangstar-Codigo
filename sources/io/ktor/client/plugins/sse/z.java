package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class z implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ g0 f69070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClientCall f69071b;

    public z(@NotNull HttpClientCall call, @NotNull g0 delegate) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f69070a = delegate;
        this.f69071b = call;
    }

    @NotNull
    public final HttpClientCall getCall() {
        return this.f69071b;
    }

    @Override // io.ktor.client.plugins.sse.g0, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69070a.getCoroutineContext();
    }

    @Override // io.ktor.client.plugins.sse.g0
    @NotNull
    public kotlinx.coroutines.flow.e getIncoming() {
        return this.f69070a.getIncoming();
    }
}

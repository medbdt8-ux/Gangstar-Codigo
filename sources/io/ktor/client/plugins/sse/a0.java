package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ h0 f69031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClientCall f69032b;

    public a0(@NotNull HttpClientCall call, @NotNull h0 delegate) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f69031a = delegate;
        this.f69032b = call;
    }

    @NotNull
    public final HttpClientCall getCall() {
        return this.f69032b;
    }

    @Override // io.ktor.client.plugins.sse.h0, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69031a.getCoroutineContext();
    }

    @Override // io.ktor.client.plugins.sse.h0
    @NotNull
    public oc.p getDeserializer() {
        return this.f69031a.getDeserializer();
    }

    @Override // io.ktor.client.plugins.sse.h0
    @NotNull
    public kotlinx.coroutines.flow.e getIncoming() {
        return this.f69031a.getIncoming();
    }
}

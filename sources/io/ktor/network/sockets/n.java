package io.ktor.network.sockets;

import io.ktor.network.sockets.Configurable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements Configurable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.network.selector.d f69758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f69759b;

    public n(@NotNull io.ktor.network.selector.d selector, @NotNull o options) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f69758a = selector;
        this.f69759b = options;
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public o getOptions() {
        return this.f69759b;
    }

    @Override // io.ktor.network.sockets.Configurable
    public void setOptions(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.f69759b = oVar;
    }

    @NotNull
    public final TcpSocketBuilder tcp() {
        return new TcpSocketBuilder(this.f69758a, getOptions().peer$ktor_network());
    }

    @NotNull
    public final UDPSocketBuilder udp() {
        return new UDPSocketBuilder(this.f69758a, getOptions().peer$ktor_network().udp$ktor_network());
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public n configure(@NotNull oc.l lVar) {
        return (n) Configurable.DefaultImpls.configure(this, lVar);
    }
}

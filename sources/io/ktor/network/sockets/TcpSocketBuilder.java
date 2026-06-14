package io.ktor.network.sockets;

import io.ktor.network.sockets.Configurable;
import io.ktor.network.sockets.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TcpSocketBuilder implements Configurable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.network.selector.d f69729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o.d f69730b;

    public TcpSocketBuilder(@NotNull io.ktor.network.selector.d selector, @NotNull o.d options) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f69729a = selector;
        this.f69730b = options;
    }

    public static /* synthetic */ Object bind$default(TcpSocketBuilder tcpSocketBuilder, String str, int i10, oc.l lVar, jc.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "0.0.0.0";
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            lVar = new oc.l() { // from class: io.ktor.network.sockets.t
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return TcpSocketBuilder.e((o.a) obj2);
                }
            };
        }
        return tcpSocketBuilder.bind(str, i10, lVar, cVar);
    }

    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, String str, int i10, oc.l lVar, jc.c cVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            lVar = new oc.l() { // from class: io.ktor.network.sockets.q
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return TcpSocketBuilder.g((o.e) obj2);
                }
            };
        }
        return tcpSocketBuilder.connect(str, i10, lVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(o.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(o.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m g(o.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m h(o.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return kotlin.m.f77947a;
    }

    @Nullable
    public final Object bind(@NotNull String str, int i10, @NotNull oc.l lVar, @NotNull jc.c<? super ServerSocket> cVar) {
        return bind(new InetSocketAddress(str, i10), lVar, cVar);
    }

    @Nullable
    public final Object connect(@NotNull String str, int i10, @NotNull oc.l lVar, @NotNull jc.c<? super Socket> cVar) {
        return connect(new InetSocketAddress(str, i10), lVar, cVar);
    }

    @Nullable
    public final Object bind(@Nullable l lVar, @NotNull oc.l lVar2, @NotNull jc.c<? super ServerSocket> cVar) {
        io.ktor.network.selector.d dVar = this.f69729a;
        o.a aVarTcpAccept$ktor_network = getOptions().tcpAccept$ktor_network();
        lVar2.invoke(aVarTcpAccept$ktor_network);
        return ConnectUtilsJvmKt.tcpBind(dVar, lVar, aVarTcpAccept$ktor_network, cVar);
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public TcpSocketBuilder configure(@NotNull oc.l lVar) {
        return (TcpSocketBuilder) Configurable.DefaultImpls.configure(this, lVar);
    }

    @Nullable
    public final Object connect(@NotNull l lVar, @NotNull oc.l lVar2, @NotNull jc.c<? super Socket> cVar) {
        io.ktor.network.selector.d dVar = this.f69729a;
        o.e eVarTcpConnect$ktor_network = getOptions().tcpConnect$ktor_network();
        lVar2.invoke(eVarTcpConnect$ktor_network);
        return ConnectUtilsJvmKt.tcpConnect(dVar, lVar, eVarTcpConnect$ktor_network, cVar);
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public o.d getOptions() {
        return this.f69730b;
    }

    @Override // io.ktor.network.sockets.Configurable
    public void setOptions(@NotNull o.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.f69730b = dVar;
    }

    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, l lVar, oc.l lVar2, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar2 = new oc.l() { // from class: io.ktor.network.sockets.s
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return TcpSocketBuilder.h((o.e) obj2);
                }
            };
        }
        return tcpSocketBuilder.connect(lVar, lVar2, cVar);
    }

    public static /* synthetic */ Object bind$default(TcpSocketBuilder tcpSocketBuilder, l lVar, oc.l lVar2, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        if ((i10 & 2) != 0) {
            lVar2 = new oc.l() { // from class: io.ktor.network.sockets.r
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return TcpSocketBuilder.f((o.a) obj2);
                }
            };
        }
        return tcpSocketBuilder.bind(lVar, lVar2, cVar);
    }
}

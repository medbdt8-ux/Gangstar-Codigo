package io.ktor.network.sockets;

import io.ktor.network.sockets.Configurable;
import io.ktor.network.sockets.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UDPSocketBuilder implements Configurable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.network.selector.d f69738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o.f f69739b;

    public UDPSocketBuilder(@NotNull io.ktor.network.selector.d selector, @NotNull o.f options) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f69738a = selector;
        this.f69739b = options;
    }

    public static /* synthetic */ Object bind$default(UDPSocketBuilder uDPSocketBuilder, l lVar, oc.l lVar2, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        if ((i10 & 2) != 0) {
            lVar2 = new oc.l() { // from class: io.ktor.network.sockets.v
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return UDPSocketBuilder.d((o.f) obj2);
                }
            };
        }
        return uDPSocketBuilder.bind(lVar, lVar2, cVar);
    }

    public static /* synthetic */ Object connect$default(UDPSocketBuilder uDPSocketBuilder, l lVar, l lVar2, oc.l lVar3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar2 = null;
        }
        if ((i10 & 4) != 0) {
            lVar3 = new oc.l() { // from class: io.ktor.network.sockets.w
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return UDPSocketBuilder.f((o.f) obj2);
                }
            };
        }
        return uDPSocketBuilder.connect(lVar, lVar2, lVar3, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(o.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(o.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(o.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.m.f77947a;
    }

    @Nullable
    public final Object bind(@Nullable l lVar, @NotNull oc.l lVar2, @NotNull jc.c<? super BoundDatagramSocket> cVar) {
        io.ktor.network.selector.d dVar = this.f69738a;
        o.f fVarUdp$ktor_network = getOptions().udp$ktor_network();
        lVar2.invoke(fVarUdp$ktor_network);
        return UDPSocketBuilderJvmKt.udpBind(dVar, lVar, fVarUdp$ktor_network, cVar);
    }

    @Nullable
    public final Object connect(@NotNull l lVar, @Nullable l lVar2, @NotNull oc.l lVar3, @NotNull jc.c<? super ConnectedDatagramSocket> cVar) {
        io.ktor.network.selector.d dVar = this.f69738a;
        o.f fVarUdp$ktor_network = getOptions().udp$ktor_network();
        lVar3.invoke(fVarUdp$ktor_network);
        return UDPSocketBuilderJvmKt.udpConnect(dVar, lVar, lVar2, fVarUdp$ktor_network, cVar);
    }

    @Nullable
    public final Object bind(@NotNull String str, int i10, @NotNull oc.l lVar, @NotNull jc.c<? super BoundDatagramSocket> cVar) {
        return bind(new InetSocketAddress(str, i10), lVar, cVar);
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public UDPSocketBuilder configure(@NotNull oc.l lVar) {
        return (UDPSocketBuilder) Configurable.DefaultImpls.configure(this, lVar);
    }

    @Override // io.ktor.network.sockets.Configurable
    @NotNull
    public o.f getOptions() {
        return this.f69739b;
    }

    @Override // io.ktor.network.sockets.Configurable
    public void setOptions(@NotNull o.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.f69739b = fVar;
    }

    public static /* synthetic */ Object bind$default(UDPSocketBuilder uDPSocketBuilder, String str, int i10, oc.l lVar, jc.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "0.0.0.0";
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            lVar = new oc.l() { // from class: io.ktor.network.sockets.u
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return UDPSocketBuilder.e((o.f) obj2);
                }
            };
        }
        return uDPSocketBuilder.bind(str, i10, lVar, cVar);
    }
}

package io.ktor.network.sockets;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SocketAddressKt {
    public static final int port(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        if (lVar instanceof InetSocketAddress) {
            return ((InetSocketAddress) lVar).getPort();
        }
        throw new UnsupportedOperationException("SocketAddress " + lVar + " does not have a port");
    }
}

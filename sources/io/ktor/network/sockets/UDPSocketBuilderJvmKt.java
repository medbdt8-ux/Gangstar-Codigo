package io.ktor.network.sockets;

import io.ktor.network.sockets.o;
import java.io.IOException;
import java.nio.channels.DatagramChannel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UDPSocketBuilderJvmKt {
    @Nullable
    public static final Object udpBind(@NotNull io.ktor.network.selector.d dVar, @Nullable l lVar, @NotNull o.f fVar, @NotNull jc.c<? super BoundDatagramSocket> cVar) throws IOException {
        DatagramChannel datagramChannelOpenDatagramChannel = dVar.getProvider().openDatagramChannel();
        try {
            Intrinsics.checkNotNull(datagramChannelOpenDatagramChannel);
            JavaSocketOptionsKt.assignOptions(datagramChannelOpenDatagramChannel, fVar);
            JavaSocketOptionsKt.nonBlocking(datagramChannelOpenDatagramChannel);
            if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                datagramChannelOpenDatagramChannel.bind(lVar != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar) : null);
            } else {
                datagramChannelOpenDatagramChannel.socket().bind(lVar != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar) : null);
            }
            return new DatagramSocketImpl(datagramChannelOpenDatagramChannel, dVar);
        } catch (Throwable th) {
            datagramChannelOpenDatagramChannel.close();
            throw th;
        }
    }

    @Nullable
    public static final Object udpConnect(@NotNull io.ktor.network.selector.d dVar, @NotNull l lVar, @Nullable l lVar2, @NotNull o.f fVar, @NotNull jc.c<? super ConnectedDatagramSocket> cVar) throws IOException {
        DatagramChannel datagramChannelOpenDatagramChannel = dVar.getProvider().openDatagramChannel();
        try {
            Intrinsics.checkNotNull(datagramChannelOpenDatagramChannel);
            JavaSocketOptionsKt.assignOptions(datagramChannelOpenDatagramChannel, fVar);
            JavaSocketOptionsKt.nonBlocking(datagramChannelOpenDatagramChannel);
            if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                datagramChannelOpenDatagramChannel.bind(lVar2 != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar2) : null);
            } else {
                datagramChannelOpenDatagramChannel.socket().bind(lVar2 != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar2) : null);
            }
            datagramChannelOpenDatagramChannel.connect(JavaSocketAddressUtilsKt.toJavaAddress(lVar));
            return new DatagramSocketImpl(datagramChannelOpenDatagramChannel, dVar);
        } catch (Throwable th) {
            datagramChannelOpenDatagramChannel.close();
            throw th;
        }
    }
}

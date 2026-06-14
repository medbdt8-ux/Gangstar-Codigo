package io.ktor.network.sockets;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import io.ktor.utils.io.core.ByteReadPacketKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Source f69751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f69752b;

    public h(@NotNull Source packet, @NotNull l address) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(address, "address");
        this.f69751a = packet;
        this.f69752b = address;
        if (ByteReadPacketKt.getRemaining(packet) <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            return;
        }
        throw new IllegalArgumentException(("Datagram size limit exceeded: " + ByteReadPacketKt.getRemaining(packet) + " of possible 65535").toString());
    }

    @NotNull
    public final l getAddress() {
        return this.f69752b;
    }

    @NotNull
    public final Source getPacket() {
        return this.f69751a;
    }
}

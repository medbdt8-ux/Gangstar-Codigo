package io.ktor.network.sockets;

import java.net.InetAddress;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class InetSocketAddress extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.net.InetSocketAddress f69717a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InetSocketAddress(@NotNull java.net.InetSocketAddress address) {
        super(null);
        Intrinsics.checkNotNullParameter(address, "address");
        this.f69717a = address;
    }

    public static /* synthetic */ InetSocketAddress copy$default(InetSocketAddress inetSocketAddress, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = inetSocketAddress.getHostname();
        }
        if ((i11 & 2) != 0) {
            i10 = inetSocketAddress.getPort();
        }
        return inetSocketAddress.copy(str, i10);
    }

    @NotNull
    public final String component1() {
        return getHostname();
    }

    public final int component2() {
        return getPort();
    }

    @NotNull
    public final InetSocketAddress copy(@NotNull String hostname, int i10) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return new InetSocketAddress(hostname, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(InetSocketAddress.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.network.sockets.InetSocketAddress");
        return Intrinsics.areEqual(getAddress$ktor_network(), ((InetSocketAddress) obj).getAddress$ktor_network());
    }

    @NotNull
    public final String getHostname() {
        String hostName = getAddress$ktor_network().getHostName();
        Intrinsics.checkNotNullExpressionValue(hostName, "getHostName(...)");
        return hostName;
    }

    public final int getPort() {
        return getAddress$ktor_network().getPort();
    }

    public int hashCode() {
        return getAddress$ktor_network().hashCode();
    }

    @Nullable
    public final byte[] resolveAddress() {
        InetAddress address = getAddress$ktor_network().getAddress();
        if (address != null) {
            return address.getAddress();
        }
        return null;
    }

    @NotNull
    public String toString() {
        String string = getAddress$ktor_network().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // io.ktor.network.sockets.l
    @NotNull
    public java.net.InetSocketAddress getAddress$ktor_network() {
        return this.f69717a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InetSocketAddress(@NotNull String hostname, int i10) {
        this(new java.net.InetSocketAddress(hostname, i10));
        Intrinsics.checkNotNullParameter(hostname, "hostname");
    }
}

package okhttp3;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f81038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f81039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f81040c;

    public n(@NotNull a address, @NotNull Proxy proxy, @NotNull InetSocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(socketAddress, "socketAddress");
        this.f81038a = address;
        this.f81039b = proxy;
        this.f81040c = socketAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_address, reason: not valid java name */
    public final a m9046deprecated_address() {
        return this.f81038a;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m9047deprecated_proxy() {
        return this.f81039b;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_socketAddress, reason: not valid java name */
    public final InetSocketAddress m9048deprecated_socketAddress() {
        return this.f81040c;
    }

    @NotNull
    public final a address() {
        return this.f81038a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (Intrinsics.areEqual(nVar.f81038a, this.f81038a) && Intrinsics.areEqual(nVar.f81039b, this.f81039b) && Intrinsics.areEqual(nVar.f81040c, this.f81040c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81038a.hashCode()) * 31) + this.f81039b.hashCode()) * 31) + this.f81040c.hashCode();
    }

    @NotNull
    public final Proxy proxy() {
        return this.f81039b;
    }

    public final boolean requiresTunnel() {
        return this.f81038a.sslSocketFactory() != null && this.f81039b.type() == Proxy.Type.HTTP;
    }

    @NotNull
    public final InetSocketAddress socketAddress() {
        return this.f81040c;
    }

    @NotNull
    public String toString() {
        return "Route{" + this.f81040c + '}';
    }
}

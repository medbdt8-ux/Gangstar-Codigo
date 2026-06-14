package io.ktor.network.sockets;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UnixSocketAddress extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69740b = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f69741c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SocketAddress f69742a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Class<?> checkSupportForUnixDomainSockets$ktor_network() {
            Class<?> cls = UnixSocketAddress.f69741c;
            if (cls != null) {
                return cls;
            }
            throw new IllegalStateException("Unix domain sockets are unsupported before Java 16.");
        }

        public final boolean isSupported() {
            return UnixSocketAddress.f69741c != null;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<?> cls = null;
        try {
            cls = Class.forName("java.net.UnixDomainSocketAddress");
        } catch (ClassNotFoundException unused) {
        }
        f69741c = cls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnixSocketAddress(@NotNull SocketAddress address) {
        super(null);
        Intrinsics.checkNotNullParameter(address, "address");
        this.f69742a = address;
        if (!Intrinsics.areEqual(getAddress$ktor_network().getClass().getName(), "java.net.UnixDomainSocketAddress")) {
            throw new IllegalStateException("address should be java.net.UnixDomainSocketAddress");
        }
    }

    public static /* synthetic */ UnixSocketAddress copy$default(UnixSocketAddress unixSocketAddress, String str, int i10, Object obj) throws NoSuchMethodException {
        if ((i10 & 1) != 0) {
            str = unixSocketAddress.getPath();
        }
        return unixSocketAddress.copy(str);
    }

    @NotNull
    public final String component1() {
        return getPath();
    }

    @NotNull
    public final UnixSocketAddress copy(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new UnixSocketAddress(path);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(UnixSocketAddress.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.network.sockets.UnixSocketAddress");
        return Intrinsics.areEqual(getAddress$ktor_network(), ((UnixSocketAddress) obj).getAddress$ktor_network());
    }

    @Override // io.ktor.network.sockets.l
    @NotNull
    public SocketAddress getAddress$ktor_network() {
        return this.f69742a;
    }

    @NotNull
    public final String getPath() throws NoSuchMethodException {
        Method method = f69740b.checkSupportForUnixDomainSockets$ktor_network().getMethod("getPath", null);
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        return method.invoke(getAddress$ktor_network(), null).toString();
    }

    public int hashCode() {
        return getAddress$ktor_network().hashCode();
    }

    @NotNull
    public String toString() {
        return getAddress$ktor_network().toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnixSocketAddress(@NotNull String path) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(path, "path");
        Object objInvoke = f69740b.checkSupportForUnixDomainSockets$ktor_network().getMethod("of", String.class).invoke(null, path);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.net.SocketAddress");
        this((SocketAddress) objInvoke);
    }
}

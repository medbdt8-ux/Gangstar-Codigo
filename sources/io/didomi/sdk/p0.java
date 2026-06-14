package io.didomi.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArraySet<q0> f67181b;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f67182a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(0);
            this.f67182a = context;
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConnectivityManager invoke() {
            return (ConnectivityManager) this.f67182a.getSystemService("connectivity");
        }
    }

    public static final class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
            if (p0.this.c()) {
                Iterator it = kotlin.collections.b0.toList(p0.this.b()).iterator();
                while (it.hasNext()) {
                    ((q0) it.next()).a();
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(@NotNull Network network, int i10) {
            Intrinsics.checkNotNullParameter(network, "network");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
        }
    }

    public p0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f67180a = kotlin.g.lazy(new a(context));
        this.f67181b = new CopyOnWriteArraySet<>();
        b bVar = new b();
        ConnectivityManager connectivityManagerA = a();
        if (connectivityManagerA != null) {
            connectivityManagerA.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).addTransportType(0).addTransportType(3).build(), bVar);
        }
    }

    private ConnectivityManager a() {
        return (ConnectivityManager) this.f67180a.getValue();
    }

    @NotNull
    protected CopyOnWriteArraySet<q0> b() {
        return this.f67181b;
    }

    public boolean c() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManagerA = a();
        if (connectivityManagerA == null || (networkCapabilities = connectivityManagerA.getNetworkCapabilities(connectivityManagerA.getActiveNetwork())) == null) {
            return false;
        }
        Intrinsics.checkNotNull(networkCapabilities);
        return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
    }

    public boolean a(@NotNull q0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return b().add(listener);
    }

    public boolean b(@NotNull q0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return b().remove(listener);
    }
}

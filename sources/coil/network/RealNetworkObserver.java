package coil.network;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import coil.network.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"MissingPermission"})
final class RealNetworkObserver implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f5620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f5621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f5622c;

    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network network) {
            RealNetworkObserver.this.b(network, true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            RealNetworkObserver.this.b(network, false);
        }
    }

    public RealNetworkObserver(@NotNull ConnectivityManager connectivityManager, @NotNull c.a aVar) {
        this.f5620a = connectivityManager;
        this.f5621b = aVar;
        a aVar2 = new a();
        this.f5622c = aVar2;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), aVar2);
    }

    private final boolean a(Network network) {
        NetworkCapabilities networkCapabilities = this.f5620a.getNetworkCapabilities(network);
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Network network, boolean z10) {
        Network[] allNetworks = this.f5620a.getAllNetworks();
        int length = allNetworks.length;
        boolean z11 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Network network2 = allNetworks[i10];
            if (Intrinsics.areEqual(network2, network) ? z10 : a(network2)) {
                z11 = true;
                break;
            }
            i10++;
        }
        this.f5621b.onConnectivityChange(z11);
    }

    @Override // coil.network.c
    public boolean isOnline() {
        for (Network network : this.f5620a.getAllNetworks()) {
            if (a(network)) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.network.c
    public void shutdown() {
        this.f5620a.unregisterNetworkCallback(this.f5622c);
    }
}

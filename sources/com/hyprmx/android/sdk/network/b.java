package com.hyprmx.android.sdk.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ConnectivityManager.NetworkCallback implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f31979b;

    public b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f31978a = context;
        this.f31979b = new HashSet();
    }

    @Override // com.hyprmx.android.sdk.network.l
    public final void a(HyprMXBaseViewController listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f31979b.add(listener);
        if (this.f31979b.size() == 1) {
            Object systemService = this.f31978a.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            try {
                ((ConnectivityManager) systemService).registerNetworkCallback(new NetworkRequest.Builder().build(), this);
            } catch (Exception unused) {
                HyprMXLog.d("Exception caught registering the network monitor");
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        Iterator it = this.f31979b.iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        Iterator it = this.f31979b.iterator();
        while (it.hasNext()) {
            HyprMXBaseViewController hyprMXBaseViewController = (HyprMXBaseViewController) ((k) it.next());
            hyprMXBaseViewController.getClass();
            HyprMXLog.d("No internet connection detected.");
            hyprMXBaseViewController.f31318m.o();
        }
    }

    @Override // com.hyprmx.android.sdk.network.l
    public final void a(k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f31979b.remove(listener) && this.f31979b.isEmpty()) {
            Object systemService = this.f31978a.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            try {
                ((ConnectivityManager) systemService).unregisterNetworkCallback(this);
            } catch (IllegalStateException unused) {
                HyprMXLog.d("Exception caught de-registering the network monitor");
            }
        }
    }
}

package com.hyprmx.android.sdk.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ConnectivityManager.NetworkCallback implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f31981b;

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f31980a = context;
        this.f31981b = new HashSet();
    }

    @Override // com.hyprmx.android.sdk.network.l
    public final void a(HyprMXBaseViewController listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f31981b.add(listener);
        if (this.f31981b.size() == 1) {
            Object systemService = this.f31980a.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            try {
                ((ConnectivityManager) systemService).registerDefaultNetworkCallback(this);
            } catch (Exception unused) {
                HyprMXLog.d("Exception caught registering the network monitor");
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        Iterator it = this.f31981b.iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        Iterator it = this.f31981b.iterator();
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
        if (this.f31981b.remove(listener) && this.f31981b.isEmpty()) {
            Object systemService = this.f31980a.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            try {
                ((ConnectivityManager) systemService).unregisterNetworkCallback(this);
            } catch (IllegalStateException unused) {
                HyprMXLog.d("Exception caught de-registering the network monitor");
            }
        }
    }
}

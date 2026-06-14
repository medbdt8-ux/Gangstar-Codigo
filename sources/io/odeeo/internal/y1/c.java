package io.odeeo.internal.y1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.annotation.RequiresApi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends io.odeeo.internal.y1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f76387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @RequiresApi(21)
    @NotNull
    public final a f76389d;

    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onAvailable(network);
            io.odeeo.internal.w1.b.f76269a.d("NetworkCallback: Network available. Retrying the request.");
            ConcurrentHashMap<UUID, oc.a> concurrentHashMapA = c.this.a();
            c cVar = c.this;
            synchronized (concurrentHashMapA) {
                try {
                    Collection<oc.a> collectionValues = cVar.a().values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "availabilityCallbackList.values");
                    List list = b0.toList(collectionValues);
                    cVar.a().clear();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((oc.a) it.next()).invoke();
                    }
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c.this.stopListenForSystemCallbacksIfInactive();
        }
    }

    public c(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        this.f76387b = connectivityManager;
        this.f76389d = new a();
    }

    @NotNull
    public final ConnectivityManager getConnectivityManager() {
        return this.f76387b;
    }

    @Override // io.odeeo.internal.y1.a
    @RequiresApi(21)
    public void startListenForSystemCallbacksIfInactive() {
        synchronized (this) {
            if (this.f76388c) {
                return;
            }
            getConnectivityManager().registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), this.f76389d);
            this.f76388c = true;
            m mVar = m.f77947a;
        }
    }

    @Override // io.odeeo.internal.y1.a
    @RequiresApi(21)
    public void stopListenForSystemCallbacksIfInactive() {
        synchronized (this) {
            if (this.f76388c) {
                try {
                    getConnectivityManager().unregisterNetworkCallback(this.f76389d);
                    this.f76388c = false;
                } catch (Exception e10) {
                    io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Failed to unregister network callback: ", e10.getMessage()));
                }
                m mVar = m.f77947a;
            }
        }
    }
}

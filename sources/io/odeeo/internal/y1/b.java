package io.odeeo.internal.y1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import io.odeeo.internal.k2.r;
import io.odeeo.internal.w1.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.odeeo.internal.y1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f76384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public BroadcastReceiver f76385c;

    public static final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context contextInner, @Nullable Intent intent) {
            Intrinsics.checkNotNullParameter(contextInner, "contextInner");
            if (r.f72921a.isNetworkConnected(b.this.f76384b)) {
                io.odeeo.internal.w1.b.f76269a.d("NetworkReceiver: Network available");
                ConcurrentHashMap<UUID, oc.a> concurrentHashMapA = b.this.a();
                b bVar = b.this;
                synchronized (concurrentHashMapA) {
                    try {
                        Collection<oc.a> collectionValues = bVar.a().values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "availabilityCallbackList.values");
                        List list = b0.toList(collectionValues);
                        bVar.a().clear();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((oc.a) it.next()).invoke();
                        }
                        m mVar = m.f77947a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                b.this.stopListenForSystemCallbacksIfInactive();
            }
        }
    }

    public b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76384b = context;
    }

    @Nullable
    public final BroadcastReceiver getNetworkReceiver$odeeoSdk_release() {
        return this.f76385c;
    }

    public final void setNetworkReceiver$odeeoSdk_release(@Nullable BroadcastReceiver broadcastReceiver) {
        this.f76385c = broadcastReceiver;
    }

    @Override // io.odeeo.internal.y1.a
    public void startListenForSystemCallbacksIfInactive() {
        if (this.f76385c == null) {
            this.f76385c = new a();
            this.f76384b.registerReceiver(this.f76385c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    @Override // io.odeeo.internal.y1.a
    public void stopListenForSystemCallbacksIfInactive() {
        synchronized (this) {
            try {
                BroadcastReceiver networkReceiver$odeeoSdk_release = getNetworkReceiver$odeeoSdk_release();
                if (networkReceiver$odeeoSdk_release != null) {
                    this.f76384b.unregisterReceiver(networkReceiver$odeeoSdk_release);
                    setNetworkReceiver$odeeoSdk_release(null);
                    m mVar = m.f77947a;
                }
            } catch (Exception e10) {
                a.C1045a.e$default(io.odeeo.internal.w1.b.f76269a, Intrinsics.stringPlus("Failed to unregister network receiver: ", e10.getMessage()), (Throwable) null, 2, (Object) null);
                m mVar2 = m.f77947a;
            }
        }
    }
}

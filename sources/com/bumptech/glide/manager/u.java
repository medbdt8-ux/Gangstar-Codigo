package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.util.GlideSuppliers;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile u f11102d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f11104b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11105c;

    class a implements GlideSuppliers.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11106a;

        a(Context context) {
            this.f11106a = context;
        }

        @Override // com.bumptech.glide.util.GlideSuppliers.b
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f11106a.getSystemService("connectivity");
        }
    }

    class b implements c.a {
        b() {
        }

        @Override // com.bumptech.glide.manager.c.a
        public void onConnectivityChanged(boolean z10) {
            ArrayList arrayList;
            Util.assertMainThread();
            synchronized (u.this) {
                arrayList = new ArrayList(u.this.f11104b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c.a) it.next()).onConnectivityChanged(z10);
            }
        }
    }

    private interface c {
        boolean register();

        void unregister();
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c.a f11110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final GlideSuppliers.b f11111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f11112d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.bumptech.glide.manager.u$d$a$a, reason: collision with other inner class name */
            class RunnableC0163a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f11114a;

                RunnableC0163a(boolean z10) {
                    this.f11114a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f11114a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                Util.postOnUiThread(new RunnableC0163a(z10));
            }

            void a(boolean z10) {
                Util.assertMainThread();
                d dVar = d.this;
                boolean z11 = dVar.f11109a;
                dVar.f11109a = z10;
                if (z11 != z10) {
                    dVar.f11110b.onConnectivityChanged(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        d(GlideSuppliers.b bVar, c.a aVar) {
            this.f11111c = bVar;
            this.f11110b = aVar;
        }

        @Override // com.bumptech.glide.manager.u.c
        @SuppressLint({"MissingPermission"})
        public boolean register() {
            this.f11109a = ((ConnectivityManager) this.f11111c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f11111c.get()).registerDefaultNetworkCallback(this.f11112d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.u.c
        public void unregister() {
            ((ConnectivityManager) this.f11111c.get()).unregisterNetworkCallback(this.f11112d);
        }
    }

    private u(Context context) {
        this.f11103a = new d(GlideSuppliers.memorize(new a(context)), new b());
    }

    static u a(Context context) {
        if (f11102d == null) {
            synchronized (u.class) {
                try {
                    if (f11102d == null) {
                        f11102d = new u(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f11102d;
    }

    private void b() {
        if (this.f11105c || this.f11104b.isEmpty()) {
            return;
        }
        this.f11105c = this.f11103a.register();
    }

    private void c() {
        if (this.f11105c && this.f11104b.isEmpty()) {
            this.f11103a.unregister();
            this.f11105c = false;
        }
    }

    synchronized void d(c.a aVar) {
        this.f11104b.add(aVar);
        b();
    }

    synchronized void e(c.a aVar) {
        this.f11104b.remove(aVar);
        c();
    }
}

package w2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f83037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f83038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Requirements f83039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f83040d = Util.createHandlerForCurrentOrMainLooper();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f83041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f83043g;

    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            a.this.e();
        }
    }

    public interface c {
        void onRequirementsStateChanged(a aVar, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f83045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83046b;

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            if (a.this.f83043g != null) {
                a.this.e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (a.this.f83043g != null) {
                a.this.f();
            }
        }

        private void e() {
            a.this.f83040d.post(new Runnable() { // from class: w2.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83048a.c();
                }
            });
        }

        private void f() {
            a.this.f83040d.post(new Runnable() { // from class: w2.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83049a.d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z10) {
            if (z10) {
                return;
            }
            f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f83045a && this.f83046b == zHasCapability) {
                if (zHasCapability) {
                    f();
                }
            } else {
                this.f83045a = true;
                this.f83046b = zHasCapability;
                e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            e();
        }
    }

    public a(Context context, c cVar, Requirements requirements) {
        this.f83037a = context.getApplicationContext();
        this.f83038b = cVar;
        this.f83039c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int notMetRequirements = this.f83039c.getNotMetRequirements(this.f83037a);
        if (this.f83042f != notMetRequirements) {
            this.f83042f = notMetRequirements;
            this.f83038b.onRequirementsStateChanged(this, notMetRequirements);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if ((this.f83042f & 3) == 0) {
            return;
        }
        e();
    }

    private void g() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.checkNotNull((ConnectivityManager) this.f83037a.getSystemService("connectivity"));
        d dVar = new d();
        this.f83043g = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    private void h() {
        ((ConnectivityManager) Assertions.checkNotNull((ConnectivityManager) this.f83037a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) Assertions.checkNotNull(this.f83043g));
        this.f83043g = null;
    }

    public Requirements getRequirements() {
        return this.f83039c;
    }

    public int start() {
        this.f83042f = this.f83039c.getNotMetRequirements(this.f83037a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f83039c.isNetworkRequired()) {
            if (Util.f25287a >= 24) {
                g();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f83039c.isChargingRequired()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f83039c.isIdleRequired()) {
            if (Util.f25287a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f83039c.isStorageNotLowRequired()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        b bVar = new b();
        this.f83041e = bVar;
        Util.registerReceiverNotExported(this.f83037a, bVar, intentFilter, this.f83040d);
        return this.f83042f;
    }

    public void stop() {
        this.f83037a.unregisterReceiver((BroadcastReceiver) Assertions.checkNotNull(this.f83041e));
        this.f83041e = null;
        if (Util.f25287a < 24 || this.f83043g == null) {
            return;
        }
        h();
    }
}

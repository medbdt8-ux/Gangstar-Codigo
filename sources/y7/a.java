package y7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.scheduler.Requirements;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f83386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f83387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Requirements f83388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f83389d = Util.createHandlerForCurrentOrMainLooper();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f83390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f83392g;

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
        private boolean f83394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83395b;

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            if (a.this.f83392g != null) {
                a.this.e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (a.this.f83392g != null) {
                a.this.f();
            }
        }

        private void e() {
            a.this.f83389d.post(new Runnable() { // from class: y7.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83397a.c();
                }
            });
        }

        private void f() {
            a.this.f83389d.post(new Runnable() { // from class: y7.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83398a.d();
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
            if (this.f83394a && this.f83395b == zHasCapability) {
                if (zHasCapability) {
                    f();
                }
            } else {
                this.f83394a = true;
                this.f83395b = zHasCapability;
                e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            e();
        }
    }

    public a(Context context, c cVar, Requirements requirements) {
        this.f83386a = context.getApplicationContext();
        this.f83387b = cVar;
        this.f83388c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int notMetRequirements = this.f83388c.getNotMetRequirements(this.f83386a);
        if (this.f83391f != notMetRequirements) {
            this.f83391f = notMetRequirements;
            this.f83387b.onRequirementsStateChanged(this, notMetRequirements);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if ((this.f83391f & 3) == 0) {
            return;
        }
        e();
    }

    private void g() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.checkNotNull((ConnectivityManager) this.f83386a.getSystemService("connectivity"));
        d dVar = new d();
        this.f83392g = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    private void h() {
        ((ConnectivityManager) Assertions.checkNotNull((ConnectivityManager) this.f83386a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) Assertions.checkNotNull(this.f83392g));
        this.f83392g = null;
    }

    public Requirements getRequirements() {
        return this.f83388c;
    }

    public int start() {
        this.f83391f = this.f83388c.getNotMetRequirements(this.f83386a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f83388c.isNetworkRequired()) {
            if (Util.f58026a >= 24) {
                g();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f83388c.isChargingRequired()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f83388c.isIdleRequired()) {
            if (Util.f58026a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f83388c.isStorageNotLowRequired()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        b bVar = new b();
        this.f83390e = bVar;
        this.f83386a.registerReceiver(bVar, intentFilter, null, this.f83389d);
        return this.f83391f;
    }

    public void stop() {
        this.f83386a.unregisterReceiver((BroadcastReceiver) Assertions.checkNotNull(this.f83390e));
        this.f83390e = null;
        if (Util.f58026a < 24 || this.f83392g == null) {
            return;
        }
        h();
    }
}

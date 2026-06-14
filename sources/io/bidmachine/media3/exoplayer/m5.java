package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import io.bidmachine.media3.common.util.Log;

/* JADX INFO: loaded from: classes9.dex */
final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f59982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f59983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59985d;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f59986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiManager.WifiLock f59987b;

        public a(Context context) {
            this.f59986a = context;
        }

        public void updateWifiLock(boolean z10, boolean z11) {
            if (z10 && this.f59987b == null) {
                WifiManager wifiManager = (WifiManager) this.f59986a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    Log.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f59987b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.f59987b;
            if (wifiLock == null) {
                return;
            }
            if (z10 && z11) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    public m5(Context context, Looper looper, io.bidmachine.media3.common.util.f fVar) {
        this.f59982a = new a(context.getApplicationContext());
        this.f59983b = fVar.createHandler(looper, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z10, boolean z11) {
        this.f59982a.updateWifiLock(z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(boolean z10) {
        this.f59982a.updateWifiLock(true, z10);
    }

    public void setEnabled(final boolean z10) {
        if (this.f59984c == z10) {
            return;
        }
        this.f59984c = z10;
        final boolean z11 = this.f59985d;
        this.f59983b.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.k5
            @Override // java.lang.Runnable
            public final void run() {
                this.f59937a.c(z10, z11);
            }
        });
    }

    public void setStayAwake(final boolean z10) {
        if (this.f59985d == z10) {
            return;
        }
        this.f59985d = z10;
        if (this.f59984c) {
            this.f59983b.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.l5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59965a.d(z10);
                }
            });
        }
    }
}

package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WifiManager f25659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f25660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25662d;

    public z3(Context context) {
        this.f25659a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void a() {
        WifiManager.WifiLock wifiLock = this.f25660b;
        if (wifiLock == null) {
            return;
        }
        if (this.f25661c && this.f25662d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void setEnabled(boolean z10) {
        if (z10 && this.f25660b == null) {
            WifiManager wifiManager = this.f25659a;
            if (wifiManager == null) {
                Log.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f25660b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f25661c = z10;
        a();
    }

    public void setStayAwake(boolean z10) {
        this.f25662d = z10;
        a();
    }
}

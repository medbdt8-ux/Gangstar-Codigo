package io.odeeo.internal.d;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final WifiManager f70909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public WifiManager.WifiLock f70910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f70911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f70912d;

    public b1(Context context) {
        this.f70909a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    public final void a() {
        WifiManager.WifiLock wifiLock = this.f70910b;
        if (wifiLock == null) {
            return;
        }
        if (this.f70911c && this.f70912d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void setEnabled(boolean z10) {
        if (z10 && this.f70910b == null) {
            WifiManager wifiManager = this.f70909a;
            if (wifiManager == null) {
                io.odeeo.internal.s0.p.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f70910b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f70911c = z10;
        a();
    }

    public void setStayAwake(boolean z10) {
        this.f70912d = z10;
        a();
    }
}

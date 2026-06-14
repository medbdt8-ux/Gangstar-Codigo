package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PowerManager f25647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f25648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25650d;

    public y3(Context context) {
        this.f25647a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    private void a() {
        PowerManager.WakeLock wakeLock = this.f25648b;
        if (wakeLock == null) {
            return;
        }
        if (this.f25649c && this.f25650d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void setEnabled(boolean z10) {
        if (z10 && this.f25648b == null) {
            PowerManager powerManager = this.f25647a;
            if (powerManager == null) {
                Log.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f25648b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f25649c = z10;
        a();
    }

    public void setStayAwake(boolean z10) {
        this.f25650d = z10;
        a();
    }
}

package io.odeeo.internal.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final PowerManager f70884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public PowerManager.WakeLock f70885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f70886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f70887d;

    public a1(Context context) {
        this.f70884a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    public final void a() {
        PowerManager.WakeLock wakeLock = this.f70885b;
        if (wakeLock == null) {
            return;
        }
        if (this.f70886c && this.f70887d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void setEnabled(boolean z10) {
        if (z10 && this.f70885b == null) {
            PowerManager powerManager = this.f70884a;
            if (powerManager == null) {
                io.odeeo.internal.s0.p.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f70885b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f70886c = z10;
        a();
    }

    public void setStayAwake(boolean z10) {
        this.f70887d = z10;
        a();
    }
}

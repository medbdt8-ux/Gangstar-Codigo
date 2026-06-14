package io.bidmachine.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import io.bidmachine.media3.common.util.Log;

/* JADX INFO: loaded from: classes9.dex */
final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f59890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f59891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59893d;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f59894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PowerManager.WakeLock f59895b;

        public a(Context context) {
            this.f59894a = context;
        }

        @SuppressLint({"WakelockTimeout"})
        public void updateWakeLock(boolean z10, boolean z11) {
            if (z10 && this.f59895b == null) {
                PowerManager powerManager = (PowerManager) this.f59894a.getSystemService("power");
                if (powerManager == null) {
                    Log.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.f59895b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            PowerManager.WakeLock wakeLock = this.f59895b;
            if (wakeLock == null) {
                return;
            }
            if (z10 && z11) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public j5(Context context, Looper looper, io.bidmachine.media3.common.util.f fVar) {
        this.f59890a = new a(context.getApplicationContext());
        this.f59891b = fVar.createHandler(looper, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z10, boolean z11) {
        this.f59890a.updateWakeLock(z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(boolean z10) {
        this.f59890a.updateWakeLock(true, z10);
    }

    public void setEnabled(final boolean z10) {
        if (this.f59892c == z10) {
            return;
        }
        this.f59892c = z10;
        final boolean z11 = this.f59893d;
        this.f59891b.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.h5
            @Override // java.lang.Runnable
            public final void run() {
                this.f59495a.c(z10, z11);
            }
        });
    }

    public void setStayAwake(final boolean z10) {
        if (this.f59893d == z10) {
            return;
        }
        this.f59893d = z10;
        if (this.f59892c) {
            this.f59891b.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.i5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59880a.d(z10);
                }
            });
        }
    }
}

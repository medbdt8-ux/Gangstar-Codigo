package com.google.android.gms.internal.gtm;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqd {
    private final ScheduledExecutorService zza;
    private ScheduledFuture<?> zzb;

    public zzqd() {
        ScheduledExecutorService scheduledExecutorServiceZzb = zzfz.zza().zzb(1, 2);
        this.zzb = null;
        this.zza = scheduledExecutorServiceZzb;
    }

    public final void zza(Context context, zzpq zzpqVar, long j10, zzph zzphVar) {
        synchronized (this) {
            try {
                ScheduledFuture<?> scheduledFuture = this.zzb;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zzb = this.zza.schedule(new zzqc(context, zzpqVar, zzphVar), 0L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

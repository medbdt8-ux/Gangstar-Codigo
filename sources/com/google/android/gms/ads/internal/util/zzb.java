package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcbv;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzb {
    private final Runnable zza = new zza(this);
    private volatile Thread zzb;

    public abstract void zza();

    public k0 zzb() {
        return zzcbv.zza.submit(this.zza);
    }

    final /* synthetic */ void zzc(Thread thread) {
        this.zzb = thread;
    }
}

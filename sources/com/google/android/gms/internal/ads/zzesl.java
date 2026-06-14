package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
final class zzesl {
    public final k0 zza;
    private final long zzb;
    private final Clock zzc;

    public zzesl(k0 k0Var, long j10, Clock clock) {
        this.zza = k0Var;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j10;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}

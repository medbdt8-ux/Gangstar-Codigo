package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeuw implements zzeya {
    private final zzgus zza;

    public zzeuw(zzgus zzgusVar) {
        this.zza = zzgusVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return this.zza.submit(zzeuv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 20;
    }
}

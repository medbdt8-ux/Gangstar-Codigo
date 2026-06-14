package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcjl implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzcjl(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzcjl zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzcjl(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcjk((zzcix) this.zza.zzb(), (ScheduledExecutorService) this.zzb.zzb());
    }
}

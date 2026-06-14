package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcwh implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzcwh(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzcwh zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzcwh(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdgn((zzddf) this.zza.zzb(), (Executor) this.zzb.zzb());
    }
}

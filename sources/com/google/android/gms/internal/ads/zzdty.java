package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdty implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzdty(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzdty zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdty(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdtx((zzbdt) this.zza.zzb(), (zzfdq) this.zzb.zzb());
    }
}

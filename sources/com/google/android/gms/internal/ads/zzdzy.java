package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdzy implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzdzy(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzdzy zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdzy(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdzx(((zzcjv) this.zza).zza(), (zzdvi) this.zzb.zzb());
    }
}

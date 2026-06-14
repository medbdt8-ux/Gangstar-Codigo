package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdhu implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzdhu(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzdhu zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdhu(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdht((zzdsq) this.zza.zzb(), ((zzcuh) this.zzb).zza());
    }
}

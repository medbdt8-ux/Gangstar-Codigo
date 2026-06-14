package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdrg implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzdrg(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzdrg zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdrg(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdrf((zzczv) this.zza.zzb(), ((zzcuf) this.zzb).zza());
    }
}

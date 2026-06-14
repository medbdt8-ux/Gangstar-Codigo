package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzecd implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzecd(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzecd zzc(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzecd(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzecc zzb() {
        return new zzecc(((zzcjv) this.zza).zza(), (zzcaf) this.zzb.zzb());
    }
}

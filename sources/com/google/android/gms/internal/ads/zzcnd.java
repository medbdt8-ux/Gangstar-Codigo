package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcnd implements zzifh {
    private final zzifq zza;

    private zzcnd(zzcmu zzcmuVar, zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzcnd zzc(zzcmu zzcmuVar, zzifq zzifqVar) {
        return new zzcnd(zzcmuVar, zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfhj zzb() {
        zzfhj zzfhjVarZza = zzfhj.zza(((zzcjv) this.zza).zza());
        zzifp.zzb(zzfhjVarZza);
        return zzfhjVarZza;
    }
}

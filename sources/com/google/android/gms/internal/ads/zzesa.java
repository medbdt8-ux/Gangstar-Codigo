package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzesa implements zzifh {
    private final zzifq zza;

    private zzesa(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar2;
    }

    public static zzesa zzc(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzesa(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzery zzb() {
        return new zzery(zzfjn.zzc(), ((zzcjv) this.zza).zza());
    }
}

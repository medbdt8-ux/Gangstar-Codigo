package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzevg implements zzifh {
    private final zzifq zza;

    private zzevg(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar2;
    }

    public static zzevg zzc(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzevg(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeve zzb() {
        return new zzeve(zzfjn.zzc(), ((zzcyf) this.zza).zza());
    }
}

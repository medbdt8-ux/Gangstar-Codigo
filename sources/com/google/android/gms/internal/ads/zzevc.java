package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzevc implements zzifh {
    private final zzifq zza;

    private zzevc(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar2;
    }

    public static zzevc zzc(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzevc(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeva zzb() {
        return new zzeva(zzfjn.zzc(), ((zzcjv) this.zza).zza());
    }
}

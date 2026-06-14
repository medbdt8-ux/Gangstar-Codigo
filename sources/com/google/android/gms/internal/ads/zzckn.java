package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzckn implements zzifh {
    private final zzifq zza;

    private zzckn(zzcjp zzcjpVar, zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzckn zzc(zzcjp zzcjpVar, zzifq zzifqVar) {
        return new zzckn(zzcjpVar, zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcbn zzb() {
        return ((zzcbj) this.zza.zzb()).zzr();
    }
}

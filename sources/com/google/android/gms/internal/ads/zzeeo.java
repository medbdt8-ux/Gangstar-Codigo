package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeeo implements zzifh {
    private final zzifq zza;

    private zzeeo(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzeeo zzc(zzifq zzifqVar) {
        return new zzeeo(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeen zzb() {
        return new zzeen(((zzcjv) this.zza).zza());
    }
}

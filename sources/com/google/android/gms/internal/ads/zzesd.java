package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzesd implements zzifh {
    private final zzifq zza;

    private zzesd(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzesd zzc(zzifq zzifqVar) {
        return new zzesd(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzesb zzb() {
        return new zzesb(((zzcyf) this.zza).zza());
    }
}

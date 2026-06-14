package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfah implements zzifh {
    private final zzfaf zza;

    private zzfah(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzfah zzc(zzfaf zzfafVar) {
        return new zzfah(zzfafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Integer zzb() {
        return Integer.valueOf(this.zza.zzf());
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdlx implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzdlx(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzdlx zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdlx(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdlu(((zzcuf) this.zza).zza(), ((zzdko) this.zzb).zza());
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcpy implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzcpy(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzcpy zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzcpy(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcpx(((zzcjv) this.zza).zza(), (zzbar) this.zzb.zzb());
    }
}

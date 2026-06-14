package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcph implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzcph(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzcph zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzcph(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcpg(((zzcuf) this.zza).zza(), ((zzckn) this.zzb).zzb());
    }
}

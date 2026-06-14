package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcmy implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzcmy(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzcmy zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzcmy(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new com.google.android.gms.ads.internal.util.client.zzu(((zzcjv) this.zza).zza(), (String) this.zzb.zzb());
    }
}

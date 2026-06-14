package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcro implements zzifh {
    private final zzcrn zza;
    private final zzifq zzb;

    private zzcro(zzcrn zzcrnVar, zzifq zzifqVar) {
        this.zza = zzcrnVar;
        this.zzb = zzifqVar;
    }

    public static zzcro zza(zzcrn zzcrnVar, zzifq zzifqVar) {
        return new zzcro(zzcrnVar, zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return this.zza.zze(((zzift) this.zzb).zzb());
    }
}

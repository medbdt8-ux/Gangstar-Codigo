package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgje implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzgje(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzgje zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzgje(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzgjd((zzfxa) this.zza.zzb(), (zzfzn) this.zzb.zzb());
    }
}

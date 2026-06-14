package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfnu implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzfnu(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzfnu zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzfnu(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfnt((zzfnz) this.zza.zzb(), (zzfnm) this.zzb.zzb());
    }
}

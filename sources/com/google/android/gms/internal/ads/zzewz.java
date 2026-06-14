package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzewz implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzewz(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzewz zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzewz(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzewx((String) this.zza.zzb(), ((Integer) this.zzb.zzb()).intValue());
    }
}

package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzud implements zzwm {
    private final zzwm zza;
    private final zzgpe zzb;

    public zzud(zzwm zzwmVar, List list) {
        this.zza = zzwmVar;
        this.zzb = zzgpe.zzq(list);
    }

    public final zzgpe zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzg(long j10) {
        this.zza.zzg(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final long zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final long zzl() {
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final boolean zzm(zzkn zzknVar) {
        return this.zza.zzm(zzknVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final boolean zzn() {
        return this.zza.zzn();
    }
}

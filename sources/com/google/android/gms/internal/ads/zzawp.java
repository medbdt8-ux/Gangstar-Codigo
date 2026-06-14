package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzawp implements zzfsq {
    final /* synthetic */ zzfrs zza;

    zzawp(zzfrs zzfrsVar) {
        this.zza = zzfrsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfsq
    public final void zza(int i10, long j10) {
        this.zza.zzb(i10, System.currentTimeMillis() - j10);
    }

    @Override // com.google.android.gms.internal.ads.zzfsq
    public final void zzb(int i10, long j10, String str) {
        this.zza.zzf(i10, System.currentTimeMillis() - j10, str);
    }
}

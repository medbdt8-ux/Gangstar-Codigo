package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzbl implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbq zzb;

    zzbl(zzbq zzbqVar, int i10) {
        this.zzb = zzbqVar;
        this.zza = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzZ(((long) this.zza) * 1000);
    }
}

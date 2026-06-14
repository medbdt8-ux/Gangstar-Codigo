package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzif implements Runnable {
    final /* synthetic */ zzik zza;

    zzif(zzik zzikVar) {
        this.zza = zzikVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg = false;
        this.zza.zzd.zza();
    }
}

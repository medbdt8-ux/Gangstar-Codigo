package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzgh implements Runnable {
    final /* synthetic */ zzgq zza;

    zzgh(zzgq zzgqVar) {
        this.zza = zzgqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg.execute(new zzgo(this.zza, null));
    }
}

package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zziu implements Runnable {
    final /* synthetic */ zziv zza;

    zziu(zziv zzivVar) {
        this.zza = zzivVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zza.zzo == 1 || this.zza.zza.zzo == 2) {
            this.zza.zza.zzo = 4;
            zzhl.zza("Container load timed out after 5000ms.");
            while (!this.zza.zza.zzp.isEmpty()) {
                this.zza.zza.zzh.execute((Runnable) this.zza.zza.zzp.remove());
            }
        }
    }
}

package com.google.android.gms.internal.gtm;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes6.dex */
final class zzgg implements Runnable {
    final /* synthetic */ zzgq zza;

    zzgg(zzgq zzgqVar) {
        this.zza = zzgqVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        if (this.zza.zzm == 2) {
            this.zza.zzl.zze();
        }
    }
}

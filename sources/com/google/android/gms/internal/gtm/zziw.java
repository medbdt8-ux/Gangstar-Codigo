package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zziw implements Runnable {
    final /* synthetic */ zzix zza;

    zziw(zzix zzixVar) {
        this.zza = zzixVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhl.zzd("App's UI deactivated. Dispatching hits.");
        this.zza.zza.zzg.zza();
    }
}

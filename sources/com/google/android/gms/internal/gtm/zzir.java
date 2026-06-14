package com.google.android.gms.internal.gtm;

import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
final class zzir implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ zzis zzf;
    private boolean zzg = false;

    zzir(zzis zzisVar, String str, Bundle bundle, String str2, long j10, String str3) {
        this.zzf = zzisVar;
        this.zza = str;
        this.zzb = bundle;
        this.zzc = str2;
        this.zzd = j10;
        this.zze = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzf.zza.zzo == 3) {
            this.zzf.zza.zzg.zzb(this.zza, this.zzb, this.zzc, this.zzd, false);
            return;
        }
        if (this.zzf.zza.zzo == 1 || this.zzf.zza.zzo == 2) {
            if (this.zzg) {
                zzhl.zze("Invalid state - not expecting to see a deferred event during container loading.");
                return;
            }
            zzhl.zzd(String.format("Container not loaded yet: deferring event listener by enqueuing the event: name = %s, origin = %s, params = %s.", this.zza, this.zze, this.zzb));
            this.zzg = true;
            this.zzf.zza.zzp.add(this);
            return;
        }
        if (this.zzf.zza.zzo == 4) {
            zzhl.zzd(String.format("Container failed to load: skipping event listener by ignoring the event: name = %s, origin = %s, params = %s.", this.zza, this.zze, this.zzb));
            return;
        }
        int i10 = this.zzf.zza.zzo;
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("Unexpected state:");
        sb2.append(i10);
        zzgt.zzc(sb2.toString(), this.zzf.zza.zzd);
    }
}

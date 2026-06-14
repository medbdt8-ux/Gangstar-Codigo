package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
final class zzip implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ zziq zzf;
    private boolean zzg = false;

    zzip(zziq zziqVar, String str, Bundle bundle, String str2, long j10, String str3) {
        this.zzf = zziqVar;
        this.zza = str;
        this.zzb = bundle;
        this.zzc = str2;
        this.zzd = j10;
        this.zze = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzf.zza.zzo == 3) {
            this.zzf.zza.zzg.zzb(this.zza, this.zzb, this.zzc, this.zzd, true);
            return;
        }
        if (this.zzf.zza.zzo == 4) {
            zzhl.zzd(String.format("Container failed to load: skipping  event interceptor by logging event back to Firebase directly: name = %s, origin = %s, params = %s.", this.zza, this.zzc, this.zzb));
            try {
                this.zzf.zza.zze.zzc(this.zzc, this.zza, this.zzb, this.zzd);
                return;
            } catch (RemoteException e10) {
                zzgt.zzb("Error logging event on measurement proxy: ", e10, this.zzf.zza.zzd);
                return;
            }
        }
        if (this.zzf.zza.zzo != 1 && this.zzf.zza.zzo != 2) {
            int i10 = this.zzf.zza.zzo;
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Unexpected state:");
            sb2.append(i10);
            zzgt.zzc(sb2.toString(), this.zzf.zza.zzd);
            return;
        }
        if (this.zzg) {
            zzgt.zzc("Invalid state - not expecting to see a deferredevent during container loading.", this.zzf.zza.zzd);
            return;
        }
        zzhl.zzd(String.format("Container not loaded yet: deferring event interceptor by enqueuing the event: name = %s, origin = %s, params = %s.", this.zza, this.zze, this.zzb));
        this.zzg = true;
        this.zzf.zza.zzp.add(this);
    }
}

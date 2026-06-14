package com.google.android.gms.internal.gtm;

import android.os.RemoteException;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes6.dex */
final class zzgj implements Runnable {
    final /* synthetic */ zzgq zza;

    /* synthetic */ zzgj(zzgq zzgqVar, zzgi zzgiVar) {
        this.zza = zzgqVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        this.zza.zzm = 3;
        String str = this.zza.zzb;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 26);
        sb2.append("Container ");
        sb2.append(str);
        sb2.append(" loading failed.");
        zzhl.zze(sb2.toString());
        if (this.zza.zzn != null) {
            for (zzgx zzgxVar : this.zza.zzn) {
                if (zzgxVar.zzf()) {
                    try {
                        this.zza.zzi.zzc(MBridgeConstans.DYNAMIC_VIEW_WX_APP, zzgxVar.zzb(), zzgxVar.zza(), zzgxVar.currentTimeMillis());
                        String strZzb = zzgxVar.zzb();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb).length() + 50);
                        sb3.append("Logged event ");
                        sb3.append(strZzb);
                        sb3.append(" to Firebase (marked as passthrough).");
                        zzhl.zzd(sb3.toString());
                    } catch (RemoteException e10) {
                        zzgt.zzb("Error logging event with measurement proxy:", e10, this.zza.zza);
                    }
                } else {
                    String strZzb2 = zzgxVar.zzb();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(strZzb2).length() + 45);
                    sb4.append("Discarded event ");
                    sb4.append(strZzb2);
                    sb4.append(" (marked as non-passthrough).");
                    zzhl.zzd(sb4.toString());
                }
            }
            this.zza.zzn = null;
        }
    }
}

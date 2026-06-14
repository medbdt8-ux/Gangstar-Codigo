package com.google.android.gms.internal.gtm;

import android.os.RemoteException;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes6.dex */
final class zzgm implements Runnable {
    final /* synthetic */ zzgq zza;
    private final zzgx zzb;

    public zzgm(zzgq zzgqVar, zzgx zzgxVar) {
        this.zza = zzgqVar;
        this.zzb = zzgxVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        if (this.zza.zzm == 2) {
            String strValueOf = String.valueOf(this.zzb.zzb());
            zzhl.zzd(strValueOf.length() != 0 ? "Evaluating tags for event ".concat(strValueOf) : new String("Evaluating tags for event "));
            this.zza.zzl.zzf(this.zzb);
            return;
        }
        if (this.zza.zzm == 1) {
            this.zza.zzn.add(this.zzb);
            String strZzb = this.zzb.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb).length() + 30);
            sb2.append("Added event ");
            sb2.append(strZzb);
            sb2.append(" to pending queue.");
            zzhl.zzd(sb2.toString());
            return;
        }
        if (this.zza.zzm == 3) {
            String strZzb2 = this.zzb.zzb();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb2).length() + 61);
            sb3.append("Failed to evaluate tags for event ");
            sb3.append(strZzb2);
            sb3.append(" (container failed to load)");
            zzhl.zzd(sb3.toString());
            if (!this.zzb.zzf()) {
                String strValueOf2 = String.valueOf(this.zzb.zzb());
                zzhl.zzd(strValueOf2.length() != 0 ? "Discarded non-passthrough event ".concat(strValueOf2) : new String("Discarded non-passthrough event "));
                return;
            }
            try {
                this.zza.zzi.zzc(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb.zzb(), this.zzb.zza(), this.zzb.currentTimeMillis());
                String strZzb3 = this.zzb.zzb();
                StringBuilder sb4 = new StringBuilder(String.valueOf(strZzb3).length() + 38);
                sb4.append("Logged passthrough event ");
                sb4.append(strZzb3);
                sb4.append(" to Firebase.");
                zzhl.zzd(sb4.toString());
            } catch (RemoteException e10) {
                zzgt.zzb("Error logging event with measurement proxy:", e10, this.zza.zza);
            }
        }
    }
}

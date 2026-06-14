package com.google.android.gms.internal.gtm;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
final class zzjf implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhg zzd;
    final /* synthetic */ zzji zze;

    zzjf(zzji zzjiVar, String str, String str2, String str3, zzhg zzhgVar) {
        this.zze = zzjiVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzhgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        try {
            z10 = true;
            if (!this.zze.zza.containsKey(this.zza)) {
                this.zze.zza.put(this.zza, this.zze.zzc.zza(this.zza, this.zzb, this.zzc));
            }
        } catch (Exception e10) {
            zzgt.zzb("Fail to load container: ", e10, this.zze.zze);
            z10 = false;
        }
        try {
            zzhg zzhgVar = this.zzd;
            if (zzhgVar != null) {
                zzhgVar.zze(z10, this.zza);
            }
        } catch (RemoteException e11) {
            zzgt.zzb("Error relaying callback: ", e11, this.zze.zze);
        }
    }
}

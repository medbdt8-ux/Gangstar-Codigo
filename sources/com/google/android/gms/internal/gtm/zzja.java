package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzja implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzjc zzc;

    zzja(zzjc zzjcVar, boolean z10, String str) {
        this.zzc = zzjcVar;
        this.zza = z10;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zza.zzo != 2) {
            zzhl.zze("Container load callback completed after timeout");
            return;
        }
        if (this.zza) {
            this.zzc.zza.zzo = 3;
            String str = this.zzb;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 18);
            sb2.append("Container ");
            sb2.append(str);
            sb2.append(" loaded.");
            zzhl.zzd(sb2.toString());
        } else {
            this.zzc.zza.zzo = 4;
            String strValueOf = String.valueOf(this.zzb);
            zzhl.zza(strValueOf.length() != 0 ? "Error loading container:".concat(strValueOf) : new String("Error loading container:"));
        }
        while (!this.zzc.zza.zzp.isEmpty()) {
            this.zzc.zza.zzh.execute((Runnable) this.zzc.zza.zzp.remove());
        }
    }
}

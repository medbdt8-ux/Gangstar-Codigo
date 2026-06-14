package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
final class zzit implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzje zzc;

    zzit(zzje zzjeVar, String str, String str2, String str3) {
        this.zzc = zzjeVar;
        this.zza = str;
        this.zzb = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.zza;
        StringBuilder sb2 = new StringBuilder(str.length() + 28);
        sb2.append("Starting to load container ");
        sb2.append(str);
        sb2.append(".");
        zzhl.zzd(sb2.toString());
        if (this.zzc.zzo != 1) {
            zzgt.zzc("Unexpected state - container loading already initiated.", this.zzc.zzd);
        } else {
            this.zzc.zzo = 2;
            this.zzc.zzg.zzc(this.zza, this.zzb, null, new zzjc(this.zzc, null));
        }
    }
}

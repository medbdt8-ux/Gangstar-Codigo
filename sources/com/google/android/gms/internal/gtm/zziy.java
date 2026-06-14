package com.google.android.gms.internal.gtm;

import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
final class zziy implements Runnable {
    final /* synthetic */ Uri zza;
    final /* synthetic */ zzje zzb;

    zziy(zzje zzjeVar, Uri uri) {
        this.zzb = zzjeVar;
        this.zza = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
        sb2.append("Preview requested to uri ");
        sb2.append(strValueOf);
        zzhl.zzd(sb2.toString());
        synchronized (this.zzb.zzl) {
            try {
                if (this.zzb.zzo == 2) {
                    zzhl.zzd("Still initializing. Defer preview container loading.");
                    this.zzb.zzp.add(this);
                    return;
                }
                String str = (String) this.zzb.zzp(null).first;
                if (str == null) {
                    zzhl.zze("Preview failed (no container found)");
                    return;
                }
                if (!this.zzb.zzj.zzf(str, this.zza)) {
                    String strValueOf2 = String.valueOf(this.zza);
                    StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 73);
                    sb3.append("Cannot preview the app with the uri: ");
                    sb3.append(strValueOf2);
                    sb3.append(". Launching current version instead.");
                    zzhl.zze(sb3.toString());
                    return;
                }
                if (!this.zzb.zzq) {
                    String strValueOf3 = String.valueOf(this.zza);
                    StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
                    sb4.append("Deferring container loading for preview uri: ");
                    sb4.append(strValueOf3);
                    sb4.append("(Tag Manager has not been initialized).");
                    zzhl.zzd(sb4.toString());
                    return;
                }
                String strValueOf4 = String.valueOf(this.zza);
                StringBuilder sb5 = new StringBuilder(strValueOf4.length() + 36);
                sb5.append("Starting to load preview container: ");
                sb5.append(strValueOf4);
                zzhl.zzc(sb5.toString());
                if (!this.zzb.zzg.zze()) {
                    zzhl.zze("Failed to reset TagManager service for preview");
                    return;
                }
                this.zzb.zzq = false;
                this.zzb.zzo = 1;
                this.zzb.zzm(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

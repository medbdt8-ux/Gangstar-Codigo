package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeei {
    private final zzbxd zza;

    zzeei(zzbxd zzbxdVar) {
        this.zza = zzbxdVar;
    }

    public final void zza() {
        k0 k0VarZza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zziq)).booleanValue()) {
            zzcby.zzb(k0VarZza, "persistFlags");
        } else {
            zzcby.zza(k0VarZza, "persistFlags");
        }
    }
}

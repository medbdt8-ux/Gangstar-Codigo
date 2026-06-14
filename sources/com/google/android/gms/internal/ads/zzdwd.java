package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdwd implements zzifh {
    private final zzifq zza;

    private zzdwd(zzdvx zzdvxVar, zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
    }

    public static zzdwd zza(zzdvx zzdvxVar, zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdwd(zzdvxVar, zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setZzf = zzdvx.zzf((zzdwh) this.zza.zzb(), zzfjn.zzc());
        zzifp.zzb(setZzf);
        return setZzf;
    }
}

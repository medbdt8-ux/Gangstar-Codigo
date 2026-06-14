package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdix implements zzifh {
    private final zzdia zza;

    private zzdix(zzdia zzdiaVar) {
        this.zza = zzdiaVar;
    }

    public static zzdix zza(zzdia zzdiaVar) {
        return new zzdix(zzdiaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzc();
    }
}

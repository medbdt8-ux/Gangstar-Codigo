package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdiy implements zzifh {
    private final zzdia zza;

    private zzdiy(zzdia zzdiaVar) {
        this.zza = zzdiaVar;
    }

    public static zzdiy zzc(zzdia zzdiaVar) {
        return new zzdiy(zzdiaVar);
    }

    @Nullable
    public final zzcgy zza() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzb();
    }
}

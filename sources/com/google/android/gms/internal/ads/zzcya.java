package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcya implements zzifh {
    private final zzcxx zza;

    private zzcya(zzcxx zzcxxVar) {
        this.zza = zzcxxVar;
    }

    public static zzcya zzc(zzcxx zzcxxVar) {
        return new zzcya(zzcxxVar);
    }

    @Nullable
    public final Bundle zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}

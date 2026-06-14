package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbzj implements zzguf {
    final /* synthetic */ k0 zza;

    zzbzj(zzbzo zzbzoVar, k0 k0Var) {
        this.zza = k0Var;
        Objects.requireNonNull(zzbzoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zza(Throwable th) {
        zzbzo.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbzo.zzc.remove(this.zza);
    }
}

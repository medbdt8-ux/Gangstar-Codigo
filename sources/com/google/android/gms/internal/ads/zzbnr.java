package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbnr implements zzgtq {
    final /* synthetic */ zzbnj zza;

    zzbnr(zzbnv zzbnvVar, zzbnj zzbnjVar) {
        this.zza = zzbnjVar;
        Objects.requireNonNull(zzbnvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* bridge */ /* synthetic */ k0 zza(Object obj) throws Exception {
        zzcca zzccaVar = new zzcca();
        ((zzbnp) obj).zze(this.zza, new zzbnq(this, zzccaVar));
        return zzccaVar;
    }
}

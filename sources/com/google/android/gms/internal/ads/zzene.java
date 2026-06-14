package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzene implements zzdjl {
    final /* synthetic */ zzffu zza;

    zzene(zzenh zzenhVar, zzffu zzffuVar) {
        this.zza = zzffuVar;
        Objects.requireNonNull(zzenhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdjl
    public final void zza(boolean z10, Context context, @Nullable zzczb zzczbVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjl
    @Nullable
    public final zzffu zzb() {
        return this.zza;
    }
}

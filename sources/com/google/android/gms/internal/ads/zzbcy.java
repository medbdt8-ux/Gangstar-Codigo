package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbcy implements zzbbo {
    final /* synthetic */ zzbdb zza;

    zzbcy(zzbdb zzbdbVar) {
        Objects.requireNonNull(zzbdbVar);
        this.zza = zzbdbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbbo
    public final void zza(boolean z10) {
        if (z10) {
            this.zza.zzf();
        } else {
            this.zza.zzg();
        }
    }
}

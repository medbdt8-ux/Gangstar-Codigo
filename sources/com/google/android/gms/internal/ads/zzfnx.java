package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzfnx implements zzbbo {
    final /* synthetic */ zzfnz zza;

    zzfnx(zzfnz zzfnzVar) {
        Objects.requireNonNull(zzfnzVar);
        this.zza = zzfnzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbbo
    public final void zza(boolean z10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzy)).booleanValue()) {
            this.zza.zzj(z10);
        }
    }
}

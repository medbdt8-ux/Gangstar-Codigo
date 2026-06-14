package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzfpm implements Runnable {
    final /* synthetic */ float zza;
    final /* synthetic */ zzfpn zzb;

    zzfpm(zzfpn zzfpnVar, float f10) {
        this.zza = f10;
        Objects.requireNonNull(zzfpnVar);
        this.zzb = zzfpnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzg().zzf(this.zza);
    }
}

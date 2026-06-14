package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzayc implements Runnable {
    final /* synthetic */ zzayd zza;

    zzayc(zzayd zzaydVar) {
        Objects.requireNonNull(zzaydVar);
        this.zza = zzaydVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbeu.zza(this.zza.zza);
    }
}

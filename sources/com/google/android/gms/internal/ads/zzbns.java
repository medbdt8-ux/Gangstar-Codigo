package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbns implements Runnable {
    final /* synthetic */ zzbnv zza;

    zzbns(zzbnv zzbnvVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}

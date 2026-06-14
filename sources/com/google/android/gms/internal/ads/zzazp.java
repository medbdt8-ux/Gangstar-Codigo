package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzazp implements Runnable {
    final /* synthetic */ zzazq zza;

    zzazp(zzazq zzazqVar) {
        Objects.requireNonNull(zzazqVar);
        this.zza = zzazqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}

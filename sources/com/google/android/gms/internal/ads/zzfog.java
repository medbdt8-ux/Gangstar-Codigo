package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzfog implements Runnable {
    final /* synthetic */ zzfom zza;

    zzfog(zzfom zzfomVar) {
        Objects.requireNonNull(zzfomVar);
        this.zza = zzfomVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzq();
    }
}

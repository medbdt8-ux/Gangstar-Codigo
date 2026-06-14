package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgue extends zzguc implements k0 {
    protected zzgue() {
    }

    @Override // com.google.common.util.concurrent.k0
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzguc
    protected /* bridge */ /* synthetic */ Future zza() {
        throw null;
    }

    protected abstract k0 zzc();
}

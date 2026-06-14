package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class zzguh {
    private final boolean zza;
    private final zzgpe zzb;

    /* synthetic */ zzguh(boolean z10, zzgpe zzgpeVar, byte[] bArr) {
        this.zza = z10;
        this.zzb = zzgpeVar;
    }

    public final k0 zza(Callable callable, Executor executor) {
        return new zzgtw(this.zzb, this.zza, executor, callable);
    }
}

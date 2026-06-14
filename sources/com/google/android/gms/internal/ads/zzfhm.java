package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;
import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfhm {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzgus zzc;

    public zzfhm(Callable callable, zzgus zzgusVar) {
        this.zzb = callable;
        this.zzc = zzgusVar;
    }

    public final synchronized void zza(int i10) {
        Deque deque = this.zza;
        int size = i10 - deque.size();
        for (int i11 = 0; i11 < size; i11++) {
            deque.add(this.zzc.submit(this.zzb));
        }
    }

    @Nullable
    public final synchronized k0 zzb() {
        zza(1);
        return (k0) this.zza.poll();
    }

    public final synchronized void zzc(k0 k0Var) {
        this.zza.addFirst(k0Var);
    }
}

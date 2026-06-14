package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class zzequ {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzeqt zzb;

    public final void zza(boolean z10) {
        this.zza.set(true);
    }

    public final boolean zzb() {
        return this.zza.get();
    }

    final void zzc(zzeqt zzeqtVar) {
        this.zzb = zzeqtVar;
    }

    @Nullable
    final zzeqt zzd() {
        return this.zzb;
    }
}

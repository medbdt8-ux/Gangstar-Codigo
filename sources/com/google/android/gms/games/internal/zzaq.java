package com.google.android.gms.games.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class zzaq {
    private static final zzaq zza = new zzaq();
    private volatile boolean zzb = false;

    zzaq() {
    }

    public static zzaq zza() {
        return zza;
    }

    public final void zzb() {
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }
}

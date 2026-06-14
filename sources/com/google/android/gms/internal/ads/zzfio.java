package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfio implements zzfim {
    private final String zza;

    public zzfio(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfim
    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzfio) {
            return this.zza.equals(((zzfio) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfim
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}

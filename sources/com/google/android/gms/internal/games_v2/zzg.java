package com.google.android.gms.internal.games_v2;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzg {
    private int zza = 9;

    @Nullable
    private String zzb;

    private zzg() {
    }

    public final zzg zza(int i10) {
        this.zza = 9;
        return this;
    }

    public final zzg zzb(@Nullable String str) {
        this.zzb = str;
        return this;
    }

    public final zzi zzc() {
        return new zzi(this.zza, this.zzb, null);
    }

    /* synthetic */ zzg(zzf zzfVar) {
    }
}

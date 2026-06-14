package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzctq implements zzctr {
    private final Map zza;

    zzctq(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzctr
    @Nullable
    public final zzehk zza(int i10, String str) {
        return (zzehk) this.zza.get(str);
    }
}

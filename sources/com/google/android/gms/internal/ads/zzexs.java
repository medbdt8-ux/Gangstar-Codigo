package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzexs implements zzeya {
    private final boolean zza;

    zzexs(@Nullable zzfdq zzfdqVar) {
        this.zza = zzfdqVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return zzgui.zza(new zzexr(this.zza, null));
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 36;
    }
}

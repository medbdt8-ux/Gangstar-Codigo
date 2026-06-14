package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class zzewx implements zzeya {
    private final String zza;
    private final int zzb;

    zzewx(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return zzgui.zza(new zzewy(this.zza, this.zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 31;
    }
}

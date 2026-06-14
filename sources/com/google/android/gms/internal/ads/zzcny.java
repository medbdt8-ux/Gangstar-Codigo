package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcny implements zzcnu {
    private final com.google.android.gms.ads.internal.util.zzg zza;

    public zzcny(com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcnu
    public final void zza(Map map) {
        this.zza.zzd(Boolean.parseBoolean((String) map.get("content_vertical_opted_out")));
    }
}

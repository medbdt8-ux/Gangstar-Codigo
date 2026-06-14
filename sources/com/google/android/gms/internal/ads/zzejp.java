package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class zzejp implements zzehm {
    private final zzdsy zza;

    public zzejp(zzdsy zzdsyVar) {
        this.zza = zzdsyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzehm
    @Nullable
    public final zzehn zza(String str, JSONObject jSONObject) throws zzfgu {
        return new zzehn(this.zza.zza(str, jSONObject), new zzeiz(), str);
    }
}

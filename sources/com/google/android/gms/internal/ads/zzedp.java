package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzedp implements zzfjx {
    static final /* synthetic */ zzedp zza = new zzedp();

    private /* synthetic */ zzedp() {
    }

    @Override // com.google.android.gms.internal.ads.zzfjx
    public final /* synthetic */ Object zza(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        com.google.android.gms.ads.internal.util.zze.zza("Ad request signals:");
        com.google.android.gms.ads.internal.util.zze.zza(jSONObject.toString(2));
        return jSONObject;
    }
}

package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqj {
    private final Map<String, zzqs> zza;
    private final zzqs zzb;

    /* synthetic */ zzqj(Map map, zzqs zzqsVar, zzqi zzqiVar) {
        this.zza = Collections.unmodifiableMap(map);
        this.zzb = zzqsVar;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32 + strValueOf2.length());
        sb2.append("Properties: ");
        sb2.append(strValueOf);
        sb2.append(" pushAfterEvaluate: ");
        sb2.append(strValueOf2);
        return sb2.toString();
    }

    public final Map<String, zzqs> zza() {
        return this.zza;
    }
}

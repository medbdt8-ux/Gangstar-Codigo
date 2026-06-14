package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzku<K, V> {
    static <K, V> int zza(zzkt<K, V> zzktVar, K k10, V v10) {
        return zzjm.zza(zzktVar.zza, 1, k10) + zzjm.zza(zzktVar.zzc, 2, v10);
    }

    static <K, V> void zza(zzjc zzjcVar, zzkt<K, V> zzktVar, K k10, V v10) throws IOException {
        zzjm.zza(zzjcVar, zzktVar.zza, 1, k10);
        zzjm.zza(zzjcVar, zzktVar.zzc, 2, v10);
    }
}

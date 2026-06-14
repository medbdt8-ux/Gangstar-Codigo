package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
final class zzgqo extends zzgqs {
    final /* synthetic */ Comparator zza;

    zzgqo(Comparator comparator) {
        this.zza = comparator;
    }

    @Override // com.google.android.gms.internal.ads.zzgqs
    final Map zza() {
        return new TreeMap(this.zza);
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqa implements k {
    private static zzqa zza = new zzqa();
    private final k zzb = Suppliers.ofInstance(new zzqc());

    public static boolean zza() {
        return ((zzqd) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzqd) this.zzb.get();
    }
}

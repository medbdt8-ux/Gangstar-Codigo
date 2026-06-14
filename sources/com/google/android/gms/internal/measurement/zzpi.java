package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpi implements k {
    private static zzpi zza = new zzpi();
    private final k zzb = Suppliers.ofInstance(new zzpk());

    public static boolean zza() {
        return ((zzpl) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzpl) this.zzb.get();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpc implements k {
    private static zzpc zza = new zzpc();
    private final k zzb = Suppliers.ofInstance(new zzpe());

    public static boolean zza() {
        return ((zzpf) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzpf) this.zzb.get();
    }
}

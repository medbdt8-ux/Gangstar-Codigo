package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzns implements k {
    private static zzns zza = new zzns();
    private final k zzb = Suppliers.ofInstance(new zznu());

    public static boolean zza() {
        return ((zznv) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznv) zza.get()).zzb();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zznv) this.zzb.get();
    }
}

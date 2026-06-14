package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpt implements k {
    private static zzpt zza = new zzpt();
    private final k zzb = Suppliers.ofInstance(new zzpv());

    public static boolean zza() {
        return ((zzps) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzps) zza.get()).zzb();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzps) this.zzb.get();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpz implements k {
    private static zzpz zza = new zzpz();
    private final k zzb = Suppliers.ofInstance(new zzqb());

    public static boolean zza() {
        return ((zzpy) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpy) zza.get()).zzb();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzpy) this.zzb.get();
    }
}

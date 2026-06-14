package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzny implements k {
    private static zzny zza = new zzny();
    private final k zzb = Suppliers.ofInstance(new zzoa());

    public static boolean zza() {
        return ((zzob) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzob) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzob) zza.get()).zzc();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzob) this.zzb.get();
    }
}

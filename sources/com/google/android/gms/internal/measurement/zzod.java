package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzod implements k {
    private static zzod zza = new zzod();
    private final k zzb = Suppliers.ofInstance(new zzof());

    public static boolean zza() {
        return ((zzoc) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoc) zza.get()).zzb();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzoc) this.zzb.get();
    }
}

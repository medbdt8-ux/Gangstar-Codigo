package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzna implements k {
    private static zzna zza = new zzna();
    private final k zzb = Suppliers.ofInstance(new zznc());

    public static boolean zza() {
        return ((zznd) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zznd) this.zzb.get();
    }
}

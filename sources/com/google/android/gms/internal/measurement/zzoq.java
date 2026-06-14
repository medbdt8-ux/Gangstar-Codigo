package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzoq implements k {
    private static zzoq zza = new zzoq();
    private final k zzb = Suppliers.ofInstance(new zzos());

    public static boolean zza() {
        return ((zzot) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzot) this.zzb.get();
    }
}

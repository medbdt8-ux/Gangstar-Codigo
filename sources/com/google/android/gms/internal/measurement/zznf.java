package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zznf implements k {
    private static zznf zza = new zznf();
    private final k zzb = Suppliers.ofInstance(new zznh());

    public static boolean zza() {
        return ((zzne) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzne) this.zzb.get();
    }
}

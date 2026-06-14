package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqf implements k {
    private static zzqf zza = new zzqf();
    private final k zzb = Suppliers.ofInstance(new zzqg());

    public static boolean zza() {
        return ((zzqe) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzqe) this.zzb.get();
    }
}

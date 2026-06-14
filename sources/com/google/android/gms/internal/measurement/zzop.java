package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzop implements k {
    private static zzop zza = new zzop();
    private final k zzb = Suppliers.ofInstance(new zzor());

    public static boolean zza() {
        return ((zzoo) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzoo) this.zzb.get();
    }
}

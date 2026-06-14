package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzoj implements k {
    private static zzoj zza = new zzoj();
    private final k zzb = Suppliers.ofInstance(new zzol());

    public static boolean zza() {
        return ((zzoi) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzoi) this.zzb.get();
    }
}

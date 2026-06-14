package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzok implements k {
    private static zzok zza = new zzok();
    private final k zzb = Suppliers.ofInstance(new zzom());

    public static boolean zza() {
        return ((zzon) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzon) zza.get()).zzb();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzon) this.zzb.get();
    }
}

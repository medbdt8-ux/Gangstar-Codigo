package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzow implements k {
    private static zzow zza = new zzow();
    private final k zzb = Suppliers.ofInstance(new zzoy());

    public static boolean zza() {
        return ((zzoz) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoz) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzoz) zza.get()).zzc();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzoz) this.zzb.get();
    }
}

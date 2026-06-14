package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzov implements k {
    private static zzov zza = new zzov();
    private final k zzb = Suppliers.ofInstance(new zzox());

    public static boolean zza() {
        return ((zzou) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzou) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzou) zza.get()).zzc();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzou) this.zzb.get();
    }
}

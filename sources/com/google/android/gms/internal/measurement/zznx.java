package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zznx implements k {
    private static zznx zza = new zznx();
    private final k zzb = Suppliers.ofInstance(new zznz());

    public static boolean zza() {
        return ((zznw) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznw) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zznw) zza.get()).zzc();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zznw) this.zzb.get();
    }
}

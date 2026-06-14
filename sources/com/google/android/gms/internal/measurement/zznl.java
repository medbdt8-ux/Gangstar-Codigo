package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zznl implements k {
    private static zznl zza = new zznl();
    private final k zzb = Suppliers.ofInstance(new zznn());

    public static long zza() {
        return ((zznk) zza.get()).zza();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zznk) this.zzb.get();
    }
}

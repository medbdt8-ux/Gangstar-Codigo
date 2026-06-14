package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.k;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpu implements k {
    private static zzpu zza = new zzpu();
    private final k zzb = Suppliers.ofInstance(new zzpw());

    public static boolean zza() {
        return ((zzpx) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpx) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpx) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzpx) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzpx) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzpx) zza.get()).zzf();
    }

    @Override // com.google.common.base.k
    public final /* synthetic */ Object get() {
        return (zzpx) this.zzb.get();
    }
}

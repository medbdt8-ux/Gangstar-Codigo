package com.google.android.gms.internal.games_v2;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzga extends zzfz {
    static final zzfz zza = new zzga(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzga(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzfo.zza(i10, this.zzc, "index");
        Object obj = this.zzb[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfz, com.google.android.gms.internal.games_v2.zzfv
    final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final Object[] zze() {
        return this.zzb;
    }
}

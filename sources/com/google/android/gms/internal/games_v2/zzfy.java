package com.google.android.gms.internal.games_v2;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzfy extends zzfz {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzfz zzc;

    zzfy(zzfz zzfzVar, int i10, int i11) {
        this.zzc = zzfzVar;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzfo.zza(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfz, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfv
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.games_v2.zzfz
    /* JADX INFO: renamed from: zzf */
    public final zzfz subList(int i10, int i11) {
        zzfo.zzc(i10, i11, this.zzb);
        int i12 = this.zza;
        return this.zzc.subList(i10 + i12, i11 + i12);
    }
}

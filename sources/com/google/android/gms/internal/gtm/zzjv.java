package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzjv implements zzjt {
    protected abstract zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr);

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr != null);
        zzqw<?>[] zzqwVarArr2 = new zzqw[zzqwVarArr.length];
        for (int i10 = 0; i10 < zzqwVarArr.length; i10++) {
            Preconditions.checkArgument(zzqwVarArr[i10] != null);
            zzqw<?> zzqwVar = zzqwVarArr[i10];
            zzra zzraVar = zzra.zzb;
            Preconditions.checkArgument(zzqwVar != zzraVar);
            zzqw<?> zzqwVar2 = zzqwVarArr[i10];
            zzra zzraVar2 = zzra.zzc;
            Preconditions.checkArgument(zzqwVar2 != zzraVar2);
            zzqwVarArr2[i10] = zzri.zzc(zzibVar, zzqwVarArr[i10]);
            Preconditions.checkArgument(true);
            Preconditions.checkArgument(zzqwVarArr2[i10] != zzraVar);
            Preconditions.checkArgument(zzqwVarArr2[i10] != zzraVar2);
        }
        zzqw<?> zzqwVarZza = zza(zzibVar, zzqwVarArr2);
        Preconditions.checkState(zzqwVarZza != null);
        return zzqwVarZza;
    }
}

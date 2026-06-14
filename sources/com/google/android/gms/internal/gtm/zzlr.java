package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlr implements zzjt {
    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        zzqw<?> zzqwVarZzb = zzibVar.zzb(((zzrh) zzqwVarArr[0]).zzk());
        if (zzqwVarZzb instanceof zzrf) {
            throw new IllegalStateException("Illegal Statement type encountered in Get.");
        }
        if (!(zzqwVarZzb instanceof zzra) || zzqwVarZzb == zzra.zze || zzqwVarZzb == zzra.zzd) {
            return zzqwVarZzb;
        }
        throw new IllegalStateException("Illegal InternalType encountered in Get.");
    }
}

package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzks implements zzjt {
    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzqwVarZzc = zzri.zzc(zzibVar, zzqwVarArr[0]);
        return !zzju.zzg(zzqwVarZzc) ? zzqwVarZzc : zzri.zzc(zzibVar, zzqwVarArr[1]);
    }
}

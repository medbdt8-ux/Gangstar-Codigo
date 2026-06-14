package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkf extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length > 0);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        int size = zzrdVar.zzk().size();
        zzrdVar.zzm((r4 + size) - 1);
        for (int i10 = 1; i10 < zzqwVarArr.length; i10++) {
            zzrdVar.zzl(size, zzqwVarArr[i10]);
            size++;
        }
        return new zzqy(Double.valueOf(size));
    }
}

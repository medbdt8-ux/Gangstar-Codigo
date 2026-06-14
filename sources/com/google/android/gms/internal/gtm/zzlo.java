package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlo extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < zzqwVarArr.length - 1; i10 += 2) {
            String strZzd = zzju.zzd(zzqwVarArr[i10]);
            zzqw<?> zzqwVar = zzqwVarArr[i10 + 1];
            if ((zzqwVar instanceof zzra) && zzqwVar != zzra.zzd && zzqwVar != zzra.zze) {
                throw new IllegalStateException("Illegal InternalType found in CreateObject.");
            }
            map.put(strZzd, zzqwVar);
        }
        return new zzre(map);
    }
}

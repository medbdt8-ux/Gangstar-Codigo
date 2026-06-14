package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkc extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0 && length <= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        zzqw<?> zzqwVar = length < 2 ? zzra.zze : zzqwVarArr[1];
        List<zzqw<?>> listZzk = zzrdVar.zzk();
        int size = listZzk.size();
        int iAbs = size - 1;
        if (length == 3) {
            int iZza = (int) zzju.zza(zzqwVarArr[2]);
            iAbs = iZza < 0 ? size - Math.abs(iZza) : Math.min(iZza, iAbs);
        }
        while (true) {
            if (iAbs < 0) {
                iAbs = -1;
                break;
            }
            if (zzrdVar.zzn(iAbs) && zzju.zzh(zzqwVar, listZzk.get(iAbs))) {
                break;
            }
            iAbs--;
        }
        return new zzqy(Double.valueOf(iAbs));
    }
}

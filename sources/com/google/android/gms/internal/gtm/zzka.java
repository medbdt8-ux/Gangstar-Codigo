package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzka extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        int iMax = 0;
        Preconditions.checkArgument(length > 0 && length <= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        zzqw<?> zzqwVar = length < 2 ? zzra.zze : zzqwVarArr[1];
        zzqw<?> zzqwVar2 = length < 3 ? zzra.zze : zzqwVarArr[2];
        List<zzqw<?>> listZzk = zzrdVar.zzk();
        int size = listZzk.size();
        if (zzqwVar2 != zzra.zze) {
            int iZza = (int) zzju.zza(zzqwVar2);
            iMax = iZza < 0 ? Math.max(size - Math.abs(iZza), 0) : iZza;
        }
        while (true) {
            if (iMax >= size) {
                iMax = -1;
                break;
            }
            if (zzrdVar.zzn(iMax) && zzju.zzh(zzqwVar, listZzk.get(iMax))) {
                break;
            }
            iMax++;
        }
        return new zzqy(Double.valueOf(iMax));
    }
}

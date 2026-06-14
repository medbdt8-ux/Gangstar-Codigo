package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzma extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 3);
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzrd);
        Preconditions.checkArgument(zzqwVarArr[2] instanceof zzrd);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        List<zzqw<?>> listZzk = ((zzrd) zzqwVarArr[1]).zzk();
        List<zzqw<?>> listZzk2 = ((zzrd) zzqwVarArr[2]).zzk();
        Preconditions.checkArgument(listZzk2.size() <= listZzk.size() + 1);
        boolean z10 = false;
        for (int i10 = 0; i10 < listZzk.size(); i10++) {
            if (z10 || zzju.zzh(zzqwVar, zzri.zzc(zzibVar, listZzk.get(i10)))) {
                zzqw<?> zzqwVarZzc = zzri.zzc(zzibVar, listZzk2.get(i10));
                if (!(zzqwVarZzc instanceof zzra)) {
                    z10 = true;
                } else {
                    if (zzqwVarZzc == zzra.zzc || ((zzra) zzqwVarZzc).zzj()) {
                        return zzqwVarZzc;
                    }
                    if (zzqwVarZzc == zzra.zzb) {
                        return zzra.zze;
                    }
                }
            }
        }
        if (listZzk.size() < listZzk2.size()) {
            zzqw<?> zzqwVarZzc2 = zzri.zzc(zzibVar, listZzk2.get(listZzk2.size() - 1));
            if ((zzqwVarZzc2 instanceof zzra) && (zzqwVarZzc2 == zzra.zzc || ((zzra) zzqwVarZzc2).zzj())) {
                return zzqwVarZzc2;
            }
        }
        return zzra.zze;
    }
}

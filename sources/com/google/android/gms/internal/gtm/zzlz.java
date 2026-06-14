package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlz extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 3);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = zzqwVarArr[1];
        zzqw<?> zzqwVar3 = zzqwVarArr[2];
        Preconditions.checkArgument(zzqwVar != zzra.zzd);
        Preconditions.checkArgument(zzqwVar != zzra.zze);
        Preconditions.checkArgument(!zzri.zzi(zzqwVar));
        Preconditions.checkArgument(!zzri.zzi(zzqwVar2));
        Preconditions.checkArgument(!zzri.zzi(zzqwVar3));
        if (zzri.zzj(zzqwVar)) {
            return zzqwVar3;
        }
        String strZzd = zzju.zzd(zzqwVar2);
        if (zzqwVar instanceof zzre) {
            zzre zzreVar = (zzre) zzqwVar;
            if (!zzreVar.zzk()) {
                zzreVar.zzf(strZzd, zzqwVar3);
            }
            return zzqwVar3;
        }
        if (zzqwVar instanceof zzrd) {
            zzrd zzrdVar = (zzrd) zzqwVar;
            if ("length".equals(strZzd)) {
                double dZzb = zzju.zzb(zzqwVar3);
                Preconditions.checkArgument(!Double.isInfinite(dZzb) && dZzb == Math.floor(dZzb));
                zzrdVar.zzm((int) dZzb);
                return zzqwVar3;
            }
            double dZzb2 = zzju.zzb(zzqwVar2);
            if (!Double.isInfinite(dZzb2) && dZzb2 >= 0.0d) {
                int i10 = (int) dZzb2;
                if (strZzd.equals(Integer.toString(i10))) {
                    zzrdVar.zzl(i10, zzqwVar3);
                    return zzqwVar3;
                }
            }
        }
        zzqwVar.zzf(strZzd, zzqwVar3);
        return zzqwVar3;
    }
}

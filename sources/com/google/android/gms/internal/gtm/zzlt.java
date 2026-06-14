package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlt extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVarZzi;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = zzqwVarArr[1];
        boolean z10 = zzqwVar instanceof zzrh;
        Preconditions.checkArgument(z10 || !zzri.zzj(zzqwVar));
        Preconditions.checkArgument(!zzri.zzi(zzqwVar));
        Preconditions.checkArgument(true ^ zzri.zzi(zzqwVar2));
        String strZzd = zzju.zzd(zzqwVar2);
        if (zzqwVar instanceof zzrd) {
            zzrd zzrdVar = (zzrd) zzqwVar;
            if ("length".equals(strZzd)) {
                return new zzqy(Double.valueOf(zzrdVar.zzk().size()));
            }
            double dZzb = zzju.zzb(zzqwVar2);
            if (dZzb == Math.floor(dZzb)) {
                int i10 = (int) dZzb;
                if (strZzd.equals(Integer.toString(i10)) && (zzqwVarZzi = zzrdVar.zzi(i10)) != zzra.zze) {
                    return zzqwVarZzi;
                }
            }
        } else if (z10) {
            zzrh zzrhVar = (zzrh) zzqwVar;
            if ("length".equals(strZzd)) {
                return new zzqy(Double.valueOf(zzrhVar.zzk().length()));
            }
            double dZzb2 = zzju.zzb(zzqwVar2);
            if (dZzb2 == Math.floor(dZzb2)) {
                int i11 = (int) dZzb2;
                if (strZzd.equals(Integer.toString(i11))) {
                    return zzrhVar.zzi(i11);
                }
            }
            return zzra.zze;
        }
        return zzqwVar.zzb(strZzd);
    }
}

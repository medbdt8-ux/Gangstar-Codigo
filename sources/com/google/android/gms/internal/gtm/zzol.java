package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzol extends zzjv {
    private static final zzqy zza = new zzqy(Double.valueOf(0.0d));
    private static final zzqy zzb = new zzqy(Double.valueOf(2.147483647E9d));

    private static final boolean zzb(zzqw<?> zzqwVar) {
        return (zzqwVar instanceof zzqy) && !Double.isNaN(((zzqy) zzqwVar).zzi().doubleValue());
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        zzqw<?> zzqwVar = length > 0 ? zzqwVarArr[0] : zza;
        zzqw<?> zzqwVar2 = length > 1 ? zzqwVarArr[1] : zzb;
        double dDoubleValue = 2.147483647E9d;
        double dDoubleValue2 = 0.0d;
        if (zzb(zzqwVar) && zzb(zzqwVar2) && zzju.zzf(zzqwVar, zzqwVar2)) {
            dDoubleValue2 = ((zzqy) zzqwVar).zzi().doubleValue();
            dDoubleValue = ((zzqy) zzqwVar2).zzi().doubleValue();
        }
        return new zzqy(Double.valueOf(Math.round((Math.random() * (dDoubleValue - dDoubleValue2)) + dDoubleValue2)));
    }
}

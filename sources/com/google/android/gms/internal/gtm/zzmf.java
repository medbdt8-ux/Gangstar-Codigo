package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmf extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        double dZzb = zzju.zzb(zzqwVarArr[0]);
        double dZzb2 = zzju.zzb(zzqwVarArr[1]);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        if (Double.isInfinite(dZzb) && Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        boolean z10 = (((double) Double.compare(dZzb, 0.0d)) < 0.0d) ^ (((double) Double.compare(dZzb2, 0.0d)) < 0.0d);
        if (Double.isInfinite(dZzb) && !Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(true != z10 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY));
        }
        if (!Double.isInfinite(dZzb) && Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(0.0d));
        }
        if (dZzb == 0.0d) {
            return dZzb2 == 0.0d ? new zzqy(Double.valueOf(Double.NaN)) : new zzqy(Double.valueOf(0.0d));
        }
        if (Double.isInfinite(dZzb) || dZzb == 0.0d || dZzb2 != 0.0d) {
            return new zzqy(Double.valueOf(dZzb / dZzb2));
        }
        return new zzqy(Double.valueOf(true != z10 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY));
    }
}

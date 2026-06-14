package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmg extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        double dZzb = zzju.zzb(zzqwVarArr[0]);
        double dZzb2 = zzju.zzb(zzqwVarArr[1]);
        return (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) ? new zzqy(Double.valueOf(Double.NaN)) : (Double.isInfinite(dZzb) || dZzb2 == 0.0d) ? new zzqy(Double.valueOf(Double.NaN)) : (Double.isInfinite(dZzb) || !Double.isInfinite(dZzb2)) ? (dZzb != 0.0d || dZzb2 == 0.0d || Double.isInfinite(dZzb2)) ? new zzqy(Double.valueOf(dZzb % dZzb2)) : new zzqy(Double.valueOf(dZzb)) : new zzqy(Double.valueOf(dZzb));
    }
}

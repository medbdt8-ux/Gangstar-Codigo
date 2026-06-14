package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzox extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        try {
            double dZzb = zzju.zzb(zzqwVarArr[0]);
            double dZzb2 = zzju.zzb(zzqwVarArr[1]);
            return (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) ? new zzqx(Boolean.FALSE) : new zzqx(Boolean.valueOf(zzb(dZzb, dZzb2)));
        } catch (IllegalArgumentException unused) {
            return new zzqx(Boolean.FALSE);
        }
    }

    protected abstract boolean zzb(double d10, double d11);
}

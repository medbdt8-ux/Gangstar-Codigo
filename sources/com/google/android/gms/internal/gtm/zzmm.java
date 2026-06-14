package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmm extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z10 = true;
        } else if (length == 3) {
            z10 = true;
            length = 3;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        String strZzd = zzju.zzd(zzqwVarArr[1]);
        double dZza = Double.POSITIVE_INFINITY;
        if (length == 3 && !Double.isNaN(zzju.zzb(zzqwVarArr[2]))) {
            dZza = zzju.zza(zzqwVarArr[2]);
        }
        return new zzqy(Double.valueOf(strZzk.lastIndexOf(strZzd, (int) Math.min(Math.max(dZza, 0.0d), strZzk.length()))));
    }
}

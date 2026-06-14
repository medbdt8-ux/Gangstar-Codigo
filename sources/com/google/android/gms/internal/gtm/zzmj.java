package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmj extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z10 = true;
        } else if (length == 2) {
            z10 = true;
            length = 2;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        int iZza = length == 2 ? (int) zzju.zza(zzqwVarArr[1]) : 0;
        return (iZza < 0 || iZza >= strZzk.length()) ? new zzrh("") : new zzrh(String.valueOf(strZzk.charAt(iZza)));
    }
}

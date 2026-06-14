package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmq extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0 && length <= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        double dZza = length < 2 ? 0.0d : zzju.zza(zzqwVarArr[1]);
        double length2 = strZzk.length();
        if (length == 3 && (zzqwVar = zzqwVarArr[2]) != zzra.zze) {
            length2 = zzju.zza(zzqwVar);
        }
        int iMax = (int) (dZza < 0.0d ? Math.max(((double) strZzk.length()) + dZza, 0.0d) : Math.min(dZza, strZzk.length()));
        return new zzrh(strZzk.substring(iMax, Math.max(0, ((int) (length2 < 0.0d ? Math.max(((double) strZzk.length()) + length2, 0.0d) : Math.min(length2, strZzk.length()))) - iMax) + iMax));
    }
}

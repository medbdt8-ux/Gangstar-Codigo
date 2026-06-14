package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzms extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0 && length <= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        int iZza = (int) zzju.zza(length < 2 ? zzra.zze : zzqwVarArr[1]);
        int length2 = strZzk.length();
        if (length == 3 && (zzqwVar = zzqwVarArr[2]) != zzra.zze) {
            length2 = (int) zzju.zza(zzri.zzc(zzibVar, zzqwVar));
        }
        int iMin = Math.min(Math.max(iZza, 0), strZzk.length());
        int iMin2 = Math.min(Math.max(length2, 0), strZzk.length());
        return new zzrh(strZzk.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
    }
}

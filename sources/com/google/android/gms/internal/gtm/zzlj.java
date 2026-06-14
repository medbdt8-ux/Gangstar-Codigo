package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlj extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        if (zzibVar.zzf(strZzk)) {
            zzibVar.zze(strZzk, zzqwVarArr[1]);
            return zzqwVarArr[1];
        }
        String strValueOf = String.valueOf(strZzk);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Attempting to assign to undefined variable ".concat(strValueOf) : new String("Attempting to assign to undefined variable "));
    }
}

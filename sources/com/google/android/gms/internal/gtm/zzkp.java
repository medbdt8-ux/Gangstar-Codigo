package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkp extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        zzqz zzqzVar;
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z10 = true;
        } else if (length == 2) {
            length = 2;
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        if (length == 2) {
            Preconditions.checkArgument(zzqwVarArr[1] instanceof zzqz);
            zzqzVar = (zzqz) zzqwVarArr[1];
        } else {
            zzqzVar = new zzqz(new zzko(null));
        }
        Collections.sort(zzrdVar.zzk(), new zzkm(this, zzqzVar, zzibVar));
        return zzqwVarArr[0];
    }
}

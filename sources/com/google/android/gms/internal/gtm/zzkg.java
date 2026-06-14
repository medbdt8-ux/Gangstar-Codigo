package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkg extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        zzqw<?> zzqwVarZzi;
        int i10;
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z10 = true;
        } else if (length == 3) {
            length = 3;
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzqz);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        zzqz zzqzVar = (zzqz) zzqwVarArr[1];
        List<zzqw<?>> listZzk = zzrdVar.zzk();
        int size = listZzk.size();
        if (length == 3) {
            zzqwVarZzi = zzqwVarArr[2];
            i10 = 0;
        } else {
            Preconditions.checkState(size > 0);
            zzqwVarZzi = zzrdVar.zzi(0);
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i10 = 1;
                    break;
                }
                if (zzrdVar.zzn(i11)) {
                    zzqwVarZzi = zzrdVar.zzi(i11);
                    i10 = i11 + 1;
                    break;
                }
                i11++;
            }
            Preconditions.checkState(i11 < size);
        }
        while (i10 < size && i10 < zzrdVar.zzk().size()) {
            if (zzrdVar.zzn(i10)) {
                zzqwVarZzi = zzqzVar.zzi().zzd(zzibVar, zzqwVarZzi, listZzk.get(i10), new zzqy(Double.valueOf(i10)), zzrdVar);
            }
            i10++;
        }
        return zzqwVarZzi;
    }
}

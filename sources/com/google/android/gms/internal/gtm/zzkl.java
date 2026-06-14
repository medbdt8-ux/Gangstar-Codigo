package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkl extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzqz);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        zzqz zzqzVar = (zzqz) zzqwVarArr[1];
        List<zzqw<?>> listZzk = zzrdVar.zzk();
        int size = listZzk.size();
        boolean zZzg = false;
        for (int i10 = 0; !zZzg && i10 < size && i10 < zzrdVar.zzk().size(); i10++) {
            if (zzrdVar.zzn(i10)) {
                zZzg = zzju.zzg(zzqzVar.zzi().zzd(zzibVar, listZzk.get(i10), new zzqy(Double.valueOf(i10)), zzrdVar));
            }
        }
        return new zzqx(Boolean.valueOf(zZzg));
    }
}

package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzjy extends zzjv {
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
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size && i10 < zzrdVar.zzk().size(); i10++) {
            if (zzrdVar.zzn(i10) && zzju.zzg(zzqzVar.zzi().zzd(zzibVar, listZzk.get(i10), new zzqy(Double.valueOf(i10)), zzrdVar))) {
                arrayList.add(listZzk.get(i10));
            }
        }
        return new zzrd(arrayList);
    }
}

package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class zzjw extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length > 0);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        ArrayList arrayList = new ArrayList();
        Iterator<zzqw<?>> it = zzrdVar.zzk().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        for (int i10 = 1; i10 < zzqwVarArr.length; i10++) {
            zzqw<?> zzqwVar = zzqwVarArr[i10];
            if (zzqwVar instanceof zzrd) {
                Iterator<zzqw<?>> it2 = ((zzrd) zzqwVar).zzk().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            } else {
                arrayList.add(zzqwVar);
            }
        }
        return new zzrd(arrayList);
    }
}

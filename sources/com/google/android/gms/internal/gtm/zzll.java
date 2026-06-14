package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class zzll extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        Iterator<zzqw<?>> it = ((zzrd) zzqwVarArr[0]).zzk().iterator();
        while (it.hasNext()) {
            zzqw<?> zzqwVarZzc = zzri.zzc(zzibVar, it.next());
            if ((zzqwVarZzc instanceof zzra) && (zzqwVarZzc == zzra.zzb || zzqwVarZzc == zzra.zzc || ((zzra) zzqwVarZzc).zzj())) {
                return zzqwVarZzc;
            }
        }
        return zzra.zze;
    }
}

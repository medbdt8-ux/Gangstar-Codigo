package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzke extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        List<zzqw<?>> listZzk = ((zzrd) zzqwVarArr[0]).zzk();
        return !listZzk.isEmpty() ? listZzk.remove(listZzk.size() - 1) : zzra.zze;
    }
}

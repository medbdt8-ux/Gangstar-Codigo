package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlq extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    public final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length == 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        Preconditions.checkArgument(zzibVar.zzf(strZzk));
        zzqw<?> zzqwVar = zzqwVarArr[1];
        Preconditions.checkNotNull(zzqwVar);
        zzqw<?> zzqwVar2 = zzqwVarArr[2];
        Preconditions.checkArgument(zzqwVar2 instanceof zzrd);
        List<zzqw<?>> listZzk = ((zzrd) zzqwVar2).zzk();
        Iterator<zzqw<?>> itZze = zzqwVar.zze();
        while (itZze.hasNext()) {
            zzibVar.zze(strZzk, itZze.next());
            zzra zzraVarZzf = zzri.zzf(zzibVar, listZzk);
            if (zzraVarZzf == zzra.zzb) {
                return zzra.zze;
            }
            if (zzraVarZzf.zzj()) {
                return zzraVarZzf;
            }
        }
        return zzra.zze;
    }
}

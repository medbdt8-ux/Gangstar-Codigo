package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzli extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 3);
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzrh);
        Preconditions.checkArgument(zzqwVarArr[2] instanceof zzrd);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        String strZzk = ((zzrh) zzqwVarArr[1]).zzk();
        List<zzqw<?>> listZzk = ((zzrd) zzqwVarArr[2]).zzk();
        if (zzqwVar.zzh(strZzk)) {
            zzqw<?> zzqwVarZzb = zzqwVar.zzb(strZzk);
            if (zzqwVarZzb instanceof zzqz) {
                return ((zzqz) zzqwVarZzb).zzi().zzd(zzibVar, (zzqw[]) listZzk.toArray(new zzqw[listZzk.size()]));
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzk).length() + 35);
            sb2.append("Apply TypeError: ");
            sb2.append(strZzk);
            sb2.append(" is not a function");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzqwVar.zzg(strZzk)) {
            zzjt zzjtVarZza = zzqwVar.zza(strZzk);
            listZzk.add(0, zzqwVar);
            return zzjtVarZza.zzd(zzibVar, (zzqw[]) listZzk.toArray(new zzqw[listZzk.size()]));
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(strZzk).length() + 40);
        sb3.append("Apply TypeError: object has no ");
        sb3.append(strZzk);
        sb3.append(" property");
        throw new IllegalArgumentException(sb3.toString());
    }
}

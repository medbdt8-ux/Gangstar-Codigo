package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzkz extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        boolean z10 = false;
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzrhVar = zzqwVarArr[0];
        zzqw<?> zzrhVar2 = zzqwVarArr[1];
        if ((zzrhVar instanceof zzre) || (zzrhVar instanceof zzrd) || (zzrhVar instanceof zzqz)) {
            zzrhVar = new zzrh(zzju.zzd(zzrhVar));
        }
        if ((zzrhVar2 instanceof zzre) || (zzrhVar2 instanceof zzrd) || (zzrhVar2 instanceof zzqz)) {
            zzrhVar2 = new zzrh(zzju.zzd(zzrhVar2));
        }
        if (((zzrhVar instanceof zzrh) && (zzrhVar2 instanceof zzrh)) || (!Double.isNaN(zzju.zzb(zzrhVar)) && !Double.isNaN(zzju.zzb(zzrhVar2)))) {
            z10 = !zzju.zzf(zzrhVar2, zzrhVar);
        }
        return new zzqx(Boolean.valueOf(z10));
    }
}

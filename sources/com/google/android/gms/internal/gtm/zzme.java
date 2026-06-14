package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzme extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzrhVar = zzqwVarArr[0];
        zzqw<?> zzrhVar2 = zzqwVarArr[1];
        if (((zzrhVar instanceof zzra) && zzrhVar != zzra.zze && zzrhVar != zzra.zzd) || ((zzrhVar2 instanceof zzra) && zzrhVar2 != zzra.zze && zzrhVar2 != zzra.zzd)) {
            throw new IllegalArgumentException("Illegal InternalType passed to Add.");
        }
        if ((zzrhVar instanceof zzre) || (zzrhVar instanceof zzrd) || (zzrhVar instanceof zzqz)) {
            zzrhVar = new zzrh(zzju.zzd(zzrhVar));
        }
        if ((zzrhVar2 instanceof zzre) || (zzrhVar2 instanceof zzrd) || (zzrhVar2 instanceof zzqz)) {
            zzrhVar2 = new zzrh(zzju.zzd(zzrhVar2));
        }
        if (!(zzrhVar instanceof zzrh) && !(zzrhVar2 instanceof zzrh)) {
            return new zzqy(Double.valueOf(zzju.zzc(zzrhVar, zzrhVar2)));
        }
        String strValueOf = String.valueOf(zzju.zzd(zzrhVar));
        String strValueOf2 = String.valueOf(zzju.zzd(zzrhVar2));
        return new zzrh(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }
}

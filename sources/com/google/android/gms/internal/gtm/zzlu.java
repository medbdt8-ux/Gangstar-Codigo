package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlu extends zzjv {
    public static final zzlu zza = new zzlu();

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = zzqwVarArr[1];
        Preconditions.checkArgument(!zzri.zzi(zzqwVar));
        Preconditions.checkArgument(true ^ zzri.zzi(zzqwVar2));
        String strZzd = zzju.zzd(zzqwVar2);
        if (zzqwVar instanceof zzrd) {
            if ("length".equals(strZzd)) {
                return new zzqx(Boolean.TRUE);
            }
            double dZzb = zzju.zzb(zzqwVar2);
            if (dZzb == Math.floor(dZzb)) {
                int i10 = (int) dZzb;
                if (strZzd.equals(Integer.toString(i10)) && i10 >= 0 && i10 < ((zzrd) zzqwVar).zzk().size()) {
                    return new zzqx(Boolean.TRUE);
                }
            }
        } else if (zzqwVar instanceof zzrh) {
            if ("length".equals(strZzd)) {
                return new zzqx(Boolean.TRUE);
            }
            double dZzb2 = zzju.zzb(zzqwVar2);
            if (dZzb2 == Math.floor(dZzb2)) {
                int i11 = (int) dZzb2;
                if (strZzd.equals(Integer.toString(i11)) && i11 >= 0 && i11 < ((zzrh) zzqwVar).zzk().length()) {
                    return new zzqx(Boolean.TRUE);
                }
            }
            return new zzqx(Boolean.FALSE);
        }
        return new zzqx(Boolean.valueOf(zzqwVar.zzh(strZzd)));
    }
}

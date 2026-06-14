package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zznl extends zzjv {
    private final Context zza;
    private final zzhy zzb;

    public zznl(Context context, zzhy zzhyVar) {
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzb = zzhyVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length != 0) {
            zzqw<?> zzqwVar2 = zzqwVarArr[0];
            zzra zzraVar = zzra.zze;
            if (zzqwVar2 != zzraVar) {
                Object obj = this.zzb.zza().zzd().get("_ldl");
                if (obj == null) {
                    return new zzrh("");
                }
                zzqw<?> zzqwVarZzb = zzri.zzb(obj);
                if (!(zzqwVarZzb instanceof zzrh)) {
                    return new zzrh("");
                }
                String strZzk = ((zzrh) zzqwVarZzb).zzk();
                if (!zzhk.zza(strZzk, "conv").equals(zzju.zzd(zzqwVarArr[0]))) {
                    return new zzrh("");
                }
                String strZzd = null;
                if (length > 1 && (zzqwVar = zzqwVarArr[1]) != zzraVar) {
                    strZzd = zzju.zzd(zzqwVar);
                }
                String strZza = zzhk.zza(strZzk, strZzd);
                return strZza != null ? new zzrh(strZza) : new zzrh("");
            }
        }
        return new zzrh("");
    }
}

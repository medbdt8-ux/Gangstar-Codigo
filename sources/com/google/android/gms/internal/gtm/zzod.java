package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzod implements zzjt {
    private final Context zza;

    public zzod(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
    }

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        Preconditions.checkArgument(zzqwVarArr != null);
        String strZzd = null;
        if (zzqwVarArr.length > 0 && (zzqwVar = zzqwVarArr[0]) != zzra.zze) {
            strZzd = zzju.zzd(zzri.zzc(zzibVar, zzqwVar));
        }
        String strZzb = zzhk.zzb(this.zza, strZzd);
        return strZzb != null ? new zzrh(strZzb) : zzra.zze;
    }
}

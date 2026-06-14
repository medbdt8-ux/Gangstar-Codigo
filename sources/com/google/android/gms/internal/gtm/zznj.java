package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zznj implements zzjt {
    private final zzge zza;

    public zznj(Context context) {
        this.zza = zzge.zzb(context);
    }

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 0);
        String strZzc = this.zza.zzc();
        return strZzc == null ? zzra.zze : new zzrh(strZzc);
    }
}

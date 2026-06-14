package com.google.android.gms.internal.gtm;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzlh extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(!(zzqwVarArr[0] instanceof zzrf));
        Preconditions.checkArgument(true ^ zzri.zzi(zzqwVarArr[0]));
        zzqw<?> zzqwVar = zzqwVarArr[0];
        return new zzrh(zzqwVar == zzra.zze ? AdError.UNDEFINED_DOMAIN : zzqwVar instanceof zzqx ? TypedValues.Custom.S_BOOLEAN : zzqwVar instanceof zzqy ? "number" : zzqwVar instanceof zzrh ? TypedValues.Custom.S_STRING : zzqwVar instanceof zzqz ? "function" : "object");
    }
}

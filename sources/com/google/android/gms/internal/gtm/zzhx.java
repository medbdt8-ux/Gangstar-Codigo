package com.google.android.gms.internal.gtm;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzhx implements zzne {
    final /* synthetic */ zzhz zza;

    /* synthetic */ zzhx(zzhz zzhzVar, zzhw zzhwVar) {
        this.zza = zzhzVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzne
    public final Object zza(String str, Map<String, Object> map) {
        try {
            return this.zza.zze.zzb(str, map);
        } catch (RemoteException e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            zzhl.zza(strValueOf.length() != 0 ? "Error calling customEvaluator proxy:".concat(strValueOf) : new String("Error calling customEvaluator proxy:"));
            return null;
        }
    }
}

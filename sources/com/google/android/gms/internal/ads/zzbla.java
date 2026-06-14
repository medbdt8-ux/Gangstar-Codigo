package com.google.android.gms.internal.ads;

import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzbla implements zzblx {
    zzbla() {
    }

    @Override // com.google.android.gms.internal.ads.zzblx
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcgy zzcgyVar = (zzcgy) obj;
        try {
            String str = (String) map.get("enabled");
            zzblx zzblxVar = zzblw.zza;
            if (!zzglm.zze("true", str) && !zzglm.zze(TJAdUnitConstants.String.FALSE, str)) {
                return;
            }
            zzfwu.zza(zzcgyVar.getContext()).zzd(Boolean.parseBoolean(str));
        } catch (IOException e10) {
            com.google.android.gms.ads.internal.zzt.zzh().zzg(e10, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}

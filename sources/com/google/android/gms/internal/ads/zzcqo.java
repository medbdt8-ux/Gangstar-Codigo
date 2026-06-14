package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.singular.sdk.internal.Constants;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcqo {
    private final zzdvi zza;
    private final zzfgf zzb;

    zzcqo(zzdvi zzdviVar, zzfgf zzfgfVar) {
        this.zza = zzdviVar;
        this.zzb = zzfgfVar;
    }

    public final void zza(long j10, int i10) {
        zzdvh zzdvhVarZza = this.zza.zza();
        zzdvhVarZza.zza(this.zzb.zzb.zzb);
        zzdvhVarZza.zzc("action", "ad_closed");
        zzdvhVarZza.zzc("show_time", String.valueOf(j10));
        zzdvhVarZza.zzc("ad_format", "app_open_ad");
        int i11 = i10 - 1;
        zzdvhVarZza.zzc("acr", i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY : CampaignEx.KEY_ACTIVITY_PATH_AND_NAME : "cb" : "cc" : "bb" : "h");
        zzdvhVarZza.zzd();
    }
}

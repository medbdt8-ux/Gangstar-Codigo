package com.google.android.gms.internal.ads;

import com.singular.sdk.internal.Constants;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbmg implements zzguf {
    final /* synthetic */ Map zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zza zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbmk zzd;

    zzbmg(zzbmk zzbmkVar, Map map, com.google.android.gms.ads.internal.client.zza zzaVar, String str) {
        this.zza = map;
        this.zzb = zzaVar;
        this.zzc = str;
        Objects.requireNonNull(zzbmkVar);
        this.zzd = zzbmkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.zzt.zzh().zzg(th, "OpenGmsgHandler.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = (String) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzlc)).booleanValue()) {
            this.zza.put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, str);
        }
        this.zzd.zzf(str, this.zzb, this.zza, this.zzc);
    }
}

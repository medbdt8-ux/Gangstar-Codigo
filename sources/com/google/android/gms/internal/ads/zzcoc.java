package com.google.android.gms.internal.ads;

import androidx.privacysandbox.ads.adservices.topics.GetTopicsResponse;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzcoc implements zzgtq {
    static final /* synthetic */ zzcoc zza = new zzcoc();

    private /* synthetic */ zzcoc() {
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* synthetic */ k0 zza(Object obj) {
        Throwable th = (Throwable) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzlv)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "GetTopicsApiWithRecordObservationActionHandlerUnsampled");
        } else {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "GetTopicsApiWithRecordObservationActionHandler");
        }
        return zzgui.zza(new GetTopicsResponse(zzgpe.zzi()));
    }
}

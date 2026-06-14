package com.google.android.gms.tagmanager;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzbn extends zzco {
    final /* synthetic */ AppMeasurement zza;

    zzbn(AppMeasurement appMeasurement) {
        this.zza = appMeasurement;
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final Map<String, Object> zzb() {
        return this.zza.getUserProperties(true);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzc(String str, String str2, Bundle bundle, long j10) {
        this.zza.logEventInternalNoInterceptor(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzd(zzcj zzcjVar) {
        this.zza.registerOnMeasurementEventListener(new zzbm(this, zzcjVar));
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zze(zzcm zzcmVar) {
        this.zza.setEventInterceptor(new zzbl(this, zzcmVar));
    }
}

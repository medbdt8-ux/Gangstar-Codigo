package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.common.util.concurrent.k0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfac implements zzeya {
    final ScheduledExecutorService zza;

    public zzfac(zzbvm zzbvmVar, ScheduledExecutorService scheduledExecutorService, Context context) {
        this.zza = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        return zzgui.zzk(zzgui.zzi(zzgui.zza(new Bundle()), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzeM)).longValue(), TimeUnit.MILLISECONDS, this.zza), zzfab.zza, zzcbv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 49;
    }
}

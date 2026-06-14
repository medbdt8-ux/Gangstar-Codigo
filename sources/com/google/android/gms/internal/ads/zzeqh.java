package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeqh implements zzeya {
    private final k0 zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    zzeqh(k0 k0Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = k0Var;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        k0 k0Var = this.zza;
        zzeqg zzeqgVar = zzeqg.zza;
        Executor executor = this.zzb;
        k0 k0VarZzj = zzgui.zzj(k0Var, zzeqgVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzny)).intValue() > 0) {
            k0VarZzj = zzgui.zzi(k0VarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgui.zzh(k0VarZzj, Throwable.class, zzeqf.zza, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 6;
    }
}

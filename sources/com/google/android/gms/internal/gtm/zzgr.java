package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
public final class zzgr {
    private final Context zza;
    private final zzpl zzb;
    private final ExecutorService zzc;
    private final ScheduledExecutorService zzd;
    private final com.google.android.gms.tagmanager.zzcp zze;
    private final com.google.android.gms.tagmanager.zzcg zzf;

    public zzgr(Context context, com.google.android.gms.tagmanager.zzcp zzcpVar, com.google.android.gms.tagmanager.zzcg zzcgVar) {
        zzpl zzplVar = new zzpl(context);
        ExecutorService executorServiceZza = zzjk.zza(context);
        ScheduledExecutorService scheduledExecutorService = zzjm.zza;
        this.zza = ((Context) Preconditions.checkNotNull(context)).getApplicationContext();
        this.zze = (com.google.android.gms.tagmanager.zzcp) Preconditions.checkNotNull(zzcpVar);
        this.zzf = (com.google.android.gms.tagmanager.zzcg) Preconditions.checkNotNull(zzcgVar);
        this.zzb = (zzpl) Preconditions.checkNotNull(zzplVar);
        this.zzc = (ExecutorService) Preconditions.checkNotNull(executorServiceZza);
        this.zzd = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService);
    }

    public final zzgq zza(String str, @Nullable String str2, @Nullable String str3) {
        return new zzgq(this.zza, str, str2, str3, new zzia(this.zza, this.zze, this.zzf, str), this.zzb, this.zzc, this.zzd, this.zze, DefaultClock.getInstance(), new zzgs(this.zza, str));
    }
}

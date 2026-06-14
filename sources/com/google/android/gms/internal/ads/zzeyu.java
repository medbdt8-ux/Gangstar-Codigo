package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.k0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeyu implements zzeya {
    private final com.google.android.gms.ads.internal.util.zzg zza;
    private final Context zzb;
    private final zzgus zzc;
    private final ScheduledExecutorService zzd;
    private final zzehi zze;
    private final zzfgn zzf;
    private final VersionInfoParcel zzg;

    zzeyu(com.google.android.gms.ads.internal.util.zzg zzgVar, Context context, zzgus zzgusVar, ScheduledExecutorService scheduledExecutorService, zzehi zzehiVar, zzfgn zzfgnVar, VersionInfoParcel versionInfoParcel) {
        this.zza = zzgVar;
        this.zzb = context;
        this.zzc = zzgusVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzehiVar;
        this.zzf = zzfgnVar;
        this.zzg = versionInfoParcel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        if (java.util.Arrays.asList(r0.split(",")).contains(r5.zzb.getPackageName()) == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    @Override // com.google.android.gms.internal.ads.zzeya
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.util.concurrent.k0 zza() {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeyu.zza():com.google.common.util.concurrent.k0");
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 56;
    }

    final /* synthetic */ k0 zzc(final Throwable th) {
        this.zzc.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeys
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzlv)).booleanValue();
                Throwable th2 = th;
                if (zBooleanValue) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzi(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(th2, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        return zzgui.zza(th instanceof SecurityException ? new zzeyv("", 2, null) : th instanceof IllegalStateException ? new zzeyv("", 3, null) : th instanceof IllegalArgumentException ? new zzeyv("", 4, null) : th instanceof TimeoutException ? new zzeyv("", 5, null) : new zzeyv("", 0, null));
    }
}

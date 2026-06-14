package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes6.dex */
final class zziz implements Runnable {
    private final /* synthetic */ zzon zza;
    private final /* synthetic */ zzo zzb;
    private final /* synthetic */ zzic zzc;

    zziz(zzic zzicVar, zzon zzonVar, zzo zzoVar) {
        this.zza = zzonVar;
        this.zzb = zzoVar;
        this.zzc = zzicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzr();
        if (this.zza.zza() == null) {
            this.zzc.zza.zza(this.zza.zza, this.zzb);
        } else {
            this.zzc.zza.zza(this.zza, this.zzb);
        }
    }
}

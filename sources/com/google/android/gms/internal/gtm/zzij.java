package com.google.android.gms.internal.gtm;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes6.dex */
final class zzij implements zzig {
    final /* synthetic */ zzik zza;
    private final Handler zzb;

    /* synthetic */ zzij(zzik zzikVar, zzii zziiVar) {
        this.zza = zzikVar;
        this.zzb = new zzga(zzikVar.zzc.getMainLooper(), new zzih(this));
    }

    private final Message zzd() {
        return this.zzb.obtainMessage(1, zzik.zza);
    }

    @Override // com.google.android.gms.internal.gtm.zzig
    public final void zza() {
        this.zzb.removeMessages(1, zzik.zza);
    }

    @Override // com.google.android.gms.internal.gtm.zzig
    public final void zzb() {
        this.zzb.removeMessages(1, zzik.zza);
        this.zzb.sendMessage(zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zzig
    public final void zzc(long j10) {
        this.zzb.removeMessages(1, zzik.zza);
        this.zzb.sendMessageDelayed(zzd(), 1800000L);
    }
}

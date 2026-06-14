package com.google.android.gms.internal.gtm;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes6.dex */
final class zzih implements Handler.Callback {
    final /* synthetic */ zzij zza;

    zzih(zzij zzijVar) {
        this.zza = zzijVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1 && zzik.zza.equals(message.obj)) {
            this.zza.zza.zzi();
            if (!this.zza.zza.zzn()) {
                this.zza.zzc(1800000L);
            }
        }
        return true;
    }
}

package com.google.android.gms.internal.location;

import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes6.dex */
final class zzh implements zzbg<zzam> {
    final /* synthetic */ zzi zza;

    zzh(zzi zziVar) {
        this.zza = zziVar;
    }

    public final zzam zza() throws DeadObjectException {
        return (zzam) this.zza.getService();
    }
}

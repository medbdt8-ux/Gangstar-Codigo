package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
final class zziq extends com.google.android.gms.tagmanager.zzcl {
    final /* synthetic */ zzje zza;

    zziq(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // com.google.android.gms.tagmanager.zzcm
    public final void zze(String str, String str2, Bundle bundle, long j10) throws RemoteException {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 4);
        sb2.append(str);
        sb2.append("+gtm");
        this.zza.zzh.execute(new zzip(this, str2, bundle, sb2.toString(), j10, str));
    }
}

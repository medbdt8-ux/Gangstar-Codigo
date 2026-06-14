package com.google.android.gms.internal.gtm;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
final class zzjc extends zzhf {
    final /* synthetic */ zzje zza;

    @Override // com.google.android.gms.internal.gtm.zzhg
    public final void zze(boolean z10, String str) throws RemoteException {
        this.zza.zzh.execute(new zzja(this, z10, str));
    }
}

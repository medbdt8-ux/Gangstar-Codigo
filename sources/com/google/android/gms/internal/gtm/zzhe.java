package com.google.android.gms.internal.gtm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhe extends zzas implements zzhg {
    zzhe(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback");
    }

    @Override // com.google.android.gms.internal.gtm.zzhg
    public final void zze(boolean z10, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzau.zzc(parcelZza, z10);
        parcelZza.writeString(str);
        zzm(1, parcelZza);
    }
}

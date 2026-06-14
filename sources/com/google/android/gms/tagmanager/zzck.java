package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.gtm.zzas;
import com.google.android.gms.internal.gtm.zzau;

/* JADX INFO: loaded from: classes6.dex */
public final class zzck extends zzas implements zzcm {
    zzck(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.IMeasurementInterceptor");
    }

    @Override // com.google.android.gms.tagmanager.zzcm
    public final void zze(String str, String str2, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzau.zzd(parcelZza, bundle);
        parcelZza.writeLong(j10);
        zzl(2, parcelZza);
    }
}

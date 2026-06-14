package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.gtm.zzas;
import com.google.android.gms.internal.gtm.zzau;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcn extends zzas implements zzcp {
    zzcn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.IMeasurementProxy");
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final Map zzb() throws RemoteException {
        Parcel parcelZzk = zzk(11, zza());
        HashMap mapZzb = zzau.zzb(parcelZzk);
        parcelZzk.recycle();
        return mapZzb;
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzc(String str, String str2, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzau.zzd(parcelZza, bundle);
        parcelZza.writeLong(j10);
        zzl(2, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzd(zzcj zzcjVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzau.zze(parcelZza, zzcjVar);
        zzl(22, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zze(zzcm zzcmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzau.zze(parcelZza, zzcmVar);
        zzl(21, parcelZza);
    }
}

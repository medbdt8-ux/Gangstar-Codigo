package com.google.android.gms.tagmanager;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzas;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzhi;
import com.google.android.gms.internal.gtm.zzhj;

/* JADX INFO: loaded from: classes6.dex */
public final class zzct extends zzas implements zzcv {
    zzct(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ITagManagerServiceProvider");
    }

    @Override // com.google.android.gms.tagmanager.zzcv
    public final zzhj getService(IObjectWrapper iObjectWrapper, zzcp zzcpVar, zzcg zzcgVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzau.zze(parcelZza, iObjectWrapper);
        zzau.zze(parcelZza, zzcpVar);
        zzau.zze(parcelZza, zzcgVar);
        Parcel parcelZzk = zzk(1, parcelZza);
        zzhj zzhjVarZzb = zzhi.zzb(parcelZzk.readStrongBinder());
        parcelZzk.recycle();
        return zzhjVarZzb;
    }
}

package com.google.android.gms.tagmanager;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.gtm.zzat;
import com.google.android.gms.internal.gtm.zzau;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcf extends zzat implements zzcg {
    public zzcf() {
        super("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
    }

    @Override // com.google.android.gms.internal.gtm.zzat
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzc(parcel.readString(), zzau.zzb(parcel));
            parcel2.writeNoException();
        } else {
            if (i10 != 2) {
                return false;
            }
            String strZzb = zzb(parcel.readString(), zzau.zzb(parcel));
            parcel2.writeNoException();
            parcel2.writeString(strZzb);
        }
        return true;
    }
}

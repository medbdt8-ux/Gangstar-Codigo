package com.google.android.gms.tagmanager;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzat;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzhj;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcu extends zzat implements zzcv {
    public zzcu() {
        super("com.google.android.gms.tagmanager.ITagManagerServiceProvider");
    }

    public static zzcv asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.ITagManagerServiceProvider");
        return iInterfaceQueryLocalInterface instanceof zzcv ? (zzcv) iInterfaceQueryLocalInterface : new zzct(iBinder);
    }

    @Override // com.google.android.gms.internal.gtm.zzat
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zzcp zzcnVar;
        if (i10 != 1) {
            return false;
        }
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        IBinder strongBinder = parcel.readStrongBinder();
        zzcg zzceVar = null;
        if (strongBinder == null) {
            zzcnVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementProxy");
            zzcnVar = iInterfaceQueryLocalInterface instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface : new zzcn(strongBinder);
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
            zzceVar = iInterfaceQueryLocalInterface2 instanceof zzcg ? (zzcg) iInterfaceQueryLocalInterface2 : new zzce(strongBinder2);
        }
        zzhj service = getService(iObjectWrapperAsInterface, zzcnVar, zzceVar);
        parcel2.writeNoException();
        zzau.zze(parcel2, service);
        return true;
    }
}

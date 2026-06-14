package com.google.android.gms.tagmanager;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzat;
import com.google.android.gms.internal.gtm.zzau;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcr extends zzat implements zzcs {
    public zzcr() {
        super("com.google.android.gms.tagmanager.ITagManagerApi");
    }

    public static zzcs asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.ITagManagerApi");
        return iInterfaceQueryLocalInterface instanceof zzcs ? (zzcs) iInterfaceQueryLocalInterface : new zzcq(iBinder);
    }

    @Override // com.google.android.gms.internal.gtm.zzat
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zzcp zzcnVar;
        zzcp zzcnVar2;
        zzcg zzceVar = null;
        if (i10 == 1) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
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
            initialize(iObjectWrapperAsInterface, zzcnVar, zzceVar);
        } else if (i10 == 2) {
            preview((Intent) zzau.zza(parcel, Intent.CREATOR), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
        } else {
            if (i10 != 3) {
                return false;
            }
            Intent intent = (Intent) zzau.zza(parcel, Intent.CREATOR);
            IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 == null) {
                zzcnVar2 = null;
            } else {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementProxy");
                zzcnVar2 = iInterfaceQueryLocalInterface3 instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface3 : new zzcn(strongBinder3);
            }
            IBinder strongBinder4 = parcel.readStrongBinder();
            if (strongBinder4 != null) {
                IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
                zzceVar = iInterfaceQueryLocalInterface4 instanceof zzcg ? (zzcg) iInterfaceQueryLocalInterface4 : new zzce(strongBinder4);
            }
            previewIntent(intent, iObjectWrapperAsInterface2, iObjectWrapperAsInterface3, zzcnVar2, zzceVar);
        }
        parcel2.writeNoException();
        return true;
    }
}

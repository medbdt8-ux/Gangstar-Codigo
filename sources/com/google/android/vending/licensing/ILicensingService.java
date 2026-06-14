package com.google.android.vending.licensing;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.vending.licensing.ILicenseResultListener;

/* JADX INFO: loaded from: classes5.dex */
public interface ILicensingService extends IInterface {

    public static abstract class Stub extends Binder implements ILicensingService {

        private static class a implements ILicensingService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f25936a;

            a(IBinder iBinder) {
                this.f25936a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25936a;
            }

            @Override // com.google.android.vending.licensing.ILicensingService
            public void checkLicense(long j10, String str, ILicenseResultListener iLicenseResultListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                    parcelObtain.writeLong(j10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iLicenseResultListener != null ? iLicenseResultListener.asBinder() : null);
                    this.f25936a.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return "com.android.vending.licensing.ILicensingService";
            }
        }

        public Stub() {
            attachInterface(this, "com.android.vending.licensing.ILicensingService");
        }

        public static ILicensingService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.licensing.ILicensingService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILicensingService)) ? new a(iBinder) : (ILicensingService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.google.android.vending.licensing.ILicensingService
        public abstract /* synthetic */ void checkLicense(long j10, String str, ILicenseResultListener iLicenseResultListener) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface("com.android.vending.licensing.ILicensingService");
                checkLicense(parcel.readLong(), parcel.readString(), ILicenseResultListener.Stub.asInterface(parcel.readStrongBinder()));
                return true;
            }
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel2.writeString("com.android.vending.licensing.ILicensingService");
            return true;
        }
    }

    void checkLicense(long j10, String str, ILicenseResultListener iLicenseResultListener) throws RemoteException;
}

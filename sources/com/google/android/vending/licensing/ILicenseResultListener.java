package com.google.android.vending.licensing;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public interface ILicenseResultListener extends IInterface {

    public static abstract class Stub extends Binder implements ILicenseResultListener {

        private static class a implements ILicenseResultListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f25935a;

            a(IBinder iBinder) {
                this.f25935a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25935a;
            }

            public String getInterfaceDescriptor() {
                return "com.android.vending.licensing.ILicenseResultListener";
            }

            @Override // com.google.android.vending.licensing.ILicenseResultListener
            public void verifyLicense(int i10, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicenseResultListener");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f25935a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.android.vending.licensing.ILicenseResultListener");
        }

        public static ILicenseResultListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.licensing.ILicenseResultListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILicenseResultListener)) ? new a(iBinder) : (ILicenseResultListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface("com.android.vending.licensing.ILicenseResultListener");
                verifyLicense(parcel.readInt(), parcel.readString(), parcel.readString());
                return true;
            }
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel2.writeString("com.android.vending.licensing.ILicenseResultListener");
            return true;
        }

        @Override // com.google.android.vending.licensing.ILicenseResultListener
        public abstract /* synthetic */ void verifyLicense(int i10, String str, String str2) throws RemoteException;
    }

    void verifyLicense(int i10, String str, String str2) throws RemoteException;
}

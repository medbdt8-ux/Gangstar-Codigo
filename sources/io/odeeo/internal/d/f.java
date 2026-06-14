package io.odeeo.internal.d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import io.odeeo.internal.w0.h1;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends Binder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f70959b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1<Bundle> f70960a;

    static {
        f70959b = io.odeeo.internal.s0.g0.f74881a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public f(List<Bundle> list) {
        this.f70960a = h1.copyOf((Collection) list);
    }

    public static h1<Bundle> getList(IBinder iBinder) {
        int i10;
        h1.a aVarBuilder = h1.builder();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            aVarBuilder.add((Bundle) io.odeeo.internal.s0.a.checkNotNull(parcelObtain2.readBundle()));
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarBuilder.build();
    }

    @Override // android.os.Binder
    public boolean onTransact(int i10, Parcel parcel, @Nullable Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f70960a.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < f70959b) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.f70960a.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}

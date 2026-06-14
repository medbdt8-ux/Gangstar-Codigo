package io.bidmachine.media3.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class BundleListRetriever extends Binder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f57220b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f57221a;

    static {
        f57220b = Util.f58026a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BundleListRetriever(List<Bundle> list) {
        this.f57221a = ImmutableList.copyOf((Collection) list);
    }

    static ImmutableList a(IBinder iBinder) {
        int i10;
        ImmutableList.a aVarBuilder = ImmutableList.builder();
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
                            aVarBuilder.add(Assertions.checkNotNull(parcelObtain2.readBundle()));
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

    public static ImmutableList<Bundle> getList(IBinder iBinder) {
        return iBinder instanceof BundleListRetriever ? ((BundleListRetriever) iBinder).f57221a : a(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    protected boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f57221a.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < f57220b) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f57221a.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}

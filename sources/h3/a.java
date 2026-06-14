package h3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f54998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f54999b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(IBinder iBinder, String str) {
        this.f54998a = iBinder;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f54999b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f54998a;
    }

    protected final void b(int i10, Parcel parcel) {
        try {
            this.f54998a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}

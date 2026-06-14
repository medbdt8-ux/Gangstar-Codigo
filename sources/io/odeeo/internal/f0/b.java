package io.odeeo.internal.f0;

import android.os.Bundle;
import android.os.Parcel;
import io.odeeo.internal.w0.h1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class b {
    public h1<a> decode(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return io.odeeo.internal.s0.c.fromBundleList(a.f71876s, (ArrayList) io.odeeo.internal.s0.a.checkNotNull(bundle.getParcelableArrayList("c")));
    }
}

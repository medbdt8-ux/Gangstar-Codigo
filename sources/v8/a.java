package v8;

import android.os.Bundle;
import android.os.Parcel;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public d decode(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new d(BundleCollectionUtil.fromBundleList(new io.bidmachine.media3.common.text.a(), (ArrayList) Assertions.checkNotNull(bundle.getParcelableArrayList("c"))), j10, bundle.getLong("d"));
    }
}

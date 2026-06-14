package j6;

import android.content.Context;
import b6.c;
import b6.d;
import b6.e;
import b6.f;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;

/* JADX INFO: loaded from: classes8.dex */
public class b extends e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h6.a f77332a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f77333a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f77333a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77333a[UnityAdFormat.REWARDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(h6.a aVar) {
        this.f77332a = aVar;
    }

    public AdFormat getAdFormat(UnityAdFormat unityAdFormat) {
        int i10 = a.f77333a[unityAdFormat.ordinal()];
        return i10 != 1 ? i10 != 2 ? AdFormat.INTERSTITIAL : AdFormat.REWARDED : AdFormat.BANNER;
    }

    @Override // b6.e, b6.c
    public void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar) {
        QueryInfo.generate(context, getAdFormat(unityAdFormat), this.f77332a.buildAdRequest(), new j6.a(str, new d(aVar, fVar)));
    }

    @Override // b6.e, b6.c
    public void getSCARSignalForHB(Context context, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar) {
        getSCARSignal(context, getAdKey(unityAdFormat), unityAdFormat, aVar, fVar);
    }
}

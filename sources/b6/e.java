package b6;

import android.content.Context;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements c {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4906a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f4906a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4906a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4906a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b6.b f4907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f f4908b;

        public b(b6.b bVar, f fVar) {
            this.f4907a = bVar;
            this.f4908b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map<String, String> signalsMap = this.f4908b.getSignalsMap();
            if (signalsMap.size() > 0) {
                this.f4907a.onSignalsCollected(new JSONObject(signalsMap).toString());
            } else if (this.f4908b.getErrorMessage() == null) {
                this.f4907a.onSignalsCollected("");
            } else {
                this.f4907a.onSignalsCollectionFailed(this.f4908b.getErrorMessage());
            }
        }
    }

    public String getAdKey(UnityAdFormat unityAdFormat) {
        int i10 = a.f4906a[unityAdFormat.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : "gmaScarBiddingRewardedSignal" : "gmaScarBiddingInterstitialSignal" : "gmaScarBiddingBannerSignal";
    }

    @Override // b6.c
    public void getSCARBiddingSignals(Context context, List<UnityAdFormat> list, b6.b bVar) {
        com.unity3d.scar.adapter.common.a aVar = new com.unity3d.scar.adapter.common.a();
        f fVar = new f();
        for (UnityAdFormat unityAdFormat : list) {
            aVar.enter();
            getSCARSignalForHB(context, unityAdFormat, aVar, fVar);
        }
        aVar.notify(new b(bVar, fVar));
    }

    @Override // b6.c
    public void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, b6.b bVar) {
        com.unity3d.scar.adapter.common.a aVar = new com.unity3d.scar.adapter.common.a();
        f fVar = new f();
        aVar.enter();
        getSCARSignal(context, str, unityAdFormat, aVar, fVar);
        aVar.notify(new b(bVar, fVar));
    }

    @Override // b6.c
    public abstract /* synthetic */ void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar);

    @Override // b6.c
    public abstract /* synthetic */ void getSCARSignalForHB(Context context, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar);

    public void onOperationNotSupported(String str, com.unity3d.scar.adapter.common.a aVar, f fVar) {
        fVar.setErrorMessage(String.format("Operation Not supported: %s.", str));
        aVar.leave();
    }

    @Override // b6.c
    public void getSCARBiddingSignals(Context context, boolean z10, b6.b bVar) {
        com.unity3d.scar.adapter.common.a aVar = new com.unity3d.scar.adapter.common.a();
        f fVar = new f();
        aVar.enter();
        getSCARSignalForHB(context, UnityAdFormat.INTERSTITIAL, aVar, fVar);
        aVar.enter();
        getSCARSignalForHB(context, UnityAdFormat.REWARDED, aVar, fVar);
        if (z10) {
            aVar.enter();
            getSCARSignalForHB(context, UnityAdFormat.BANNER, aVar, fVar);
        }
        aVar.notify(new b(bVar, fVar));
    }
}

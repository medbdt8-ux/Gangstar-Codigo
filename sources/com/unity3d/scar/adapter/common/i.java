package com.unity3d.scar.adapter.common;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b6.c f54034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map f54035b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a6.b f54036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f54037d;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f54038a;

        a(Activity activity) {
            this.f54038a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f54036c.show(this.f54038a);
        }
    }

    public i(b bVar) {
        this.f54037d = bVar;
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void getSCARBiddingSignals(Context context, List<UnityAdFormat> list, b6.b bVar) {
        this.f54034a.getSCARBiddingSignals(context, list, bVar);
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, b6.b bVar) {
        this.f54034a.getSCARSignal(context, str, unityAdFormat, bVar);
    }

    @Override // com.unity3d.scar.adapter.common.d
    public abstract /* synthetic */ void loadBannerAd(Context context, RelativeLayout relativeLayout, a6.d dVar, int i10, int i11, e eVar);

    @Override // com.unity3d.scar.adapter.common.d
    public abstract /* synthetic */ void loadInterstitialAd(Context context, a6.d dVar, f fVar);

    @Override // com.unity3d.scar.adapter.common.d
    public abstract /* synthetic */ void loadRewardedAd(Context context, a6.d dVar, g gVar);

    @Override // com.unity3d.scar.adapter.common.d
    public void show(Activity activity, String str, String str2) {
        a6.b bVar = (a6.b) this.f54035b.get(str2);
        if (bVar != null) {
            this.f54036c = bVar;
            Utils.runOnUiThread(new a(activity));
            return;
        }
        this.f54037d.handleError(GMAAdsError.NoAdsError(str2, str, "Could not find ad for placement '" + str2 + "'."));
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void getSCARBiddingSignals(Context context, boolean z10, b6.b bVar) {
        this.f54034a.getSCARBiddingSignals(context, z10, bVar);
    }
}

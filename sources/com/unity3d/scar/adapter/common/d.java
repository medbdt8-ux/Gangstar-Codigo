package com.unity3d.scar.adapter.common;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    void getSCARBiddingSignals(Context context, List<UnityAdFormat> list, b6.b bVar);

    void getSCARBiddingSignals(Context context, boolean z10, b6.b bVar);

    void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, b6.b bVar);

    void loadBannerAd(Context context, RelativeLayout relativeLayout, a6.d dVar, int i10, int i11, e eVar);

    void loadInterstitialAd(Context context, a6.d dVar, f fVar);

    void loadRewardedAd(Context context, a6.d dVar, g gVar);

    void show(Activity activity, String str, String str2);
}

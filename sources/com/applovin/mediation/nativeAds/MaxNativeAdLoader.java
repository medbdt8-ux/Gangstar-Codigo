package com.applovin.mediation.nativeAds;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MaxNativeAdLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxNativeAdLoaderImpl f10238a;

    public MaxNativeAdLoader(String str) {
        this(str, k.o());
    }

    public void a(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        this.f10238a.logApiCall("a()");
        this.f10238a.registerClickableViews(list, viewGroup, maxAd);
    }

    public void b(MaxAd maxAd) {
        this.f10238a.logApiCall("b()");
        this.f10238a.handleNativeAdViewRendered(maxAd);
    }

    public void destroy() {
        this.f10238a.logApiCall("destroy()");
        this.f10238a.destroy();
    }

    public String getAdUnitId() {
        return this.f10238a.getAdUnitId();
    }

    public String getPlacement() {
        this.f10238a.logApiCall("getPlacement()");
        return this.f10238a.getPlacement();
    }

    public void loadAd() {
        loadAd(null);
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        this.f10238a.logApiCall("render(adView=" + maxNativeAdView + ", ad=" + maxAd + ")");
        return this.f10238a.render(maxNativeAdView, maxAd);
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f10238a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f10238a.setAdReviewListener(maxAdReviewListener);
    }

    public void setCustomData(String str) {
        this.f10238a.logApiCall("setCustomData(value=" + str + ")");
        this.f10238a.setCustomData(str);
    }

    public void setExtraParameter(String str, String str2) {
        this.f10238a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f10238a.setExtraParameter(str, str2);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f10238a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f10238a.setLocalExtraParameter(str, obj);
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        this.f10238a.logApiCall("setNativeAdListener(listener=" + maxNativeAdListener + ")");
        this.f10238a.setNativeAdListener(maxNativeAdListener);
    }

    public void setPlacement(String str) {
        this.f10238a.logApiCall("setPlacement(placement=" + str + ")");
        this.f10238a.setPlacement(str);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f10238a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f10238a.setRevenueListener(maxAdRevenueListener);
    }

    @Deprecated
    public MaxNativeAdLoader(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        this.f10238a.logApiCall("loadAd(adView=" + maxNativeAdView + ")");
        this.f10238a.loadAd(maxNativeAdView);
    }

    @Deprecated
    public MaxNativeAdLoader(String str, AppLovinSdk appLovinSdk, Context context) {
        com.applovin.impl.mediation.ads.a.logApiCall("MaxNativeAdLoader", "MaxNativeAdLoader(adUnitId=" + str + ", sdk=" + appLovinSdk + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (appLovinSdk == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            if (context != null) {
                this.f10238a = new MaxNativeAdLoaderImpl(str, appLovinSdk.a());
                return;
            }
            throw new IllegalArgumentException("No context specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy(MaxAd maxAd) {
        this.f10238a.logApiCall("destroy(nativeAd=" + maxAd + ")");
        this.f10238a.destroy(maxAd);
    }
}

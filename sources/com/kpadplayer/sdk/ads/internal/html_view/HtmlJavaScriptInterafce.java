package com.kpadplayer.sdk.ads.internal.html_view;

import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes7.dex */
public interface HtmlJavaScriptInterafce {
    @JavascriptInterface
    void BidResponse(String str);

    @JavascriptInterface
    void FinishBidSession();

    @JavascriptInterface
    void forwardToGooglePlay(String str, String str2, String str3, String str4, String str5, String str6);

    @JavascriptInterface
    void getLocalParameter(String str, String str2);

    @JavascriptInterface
    void getParentalLockStatus(String str);

    @JavascriptInterface
    void notifyAdFailedToStart(int i10, String str);

    @JavascriptInterface
    void notifyAdImpression();

    @JavascriptInterface
    void notifyAdStarted();

    @JavascriptInterface
    void onAdStateChanged(int i10);

    @JavascriptInterface
    void onDone();

    @JavascriptInterface
    void onInitWebViewWithProperties(String str);

    @JavascriptInterface
    void onInvokeCloseClick();

    @JavascriptInterface
    void onInvokeMaximize();

    @JavascriptInterface
    void onInvokeParentalClick();

    @JavascriptInterface
    void onRewarded();

    @JavascriptInterface
    void onRewardedVideoStarted();

    @JavascriptInterface
    void onSendConversionEvent(String str, String str2, String str3, String str4, String str5, String str6);

    @JavascriptInterface
    void onSendImpressionEvent(String str, String str2, String str3, String str4);

    @JavascriptInterface
    void onStoreLocalParameter(String str, String str2, String str3);

    @JavascriptInterface
    void onViewReady();

    @JavascriptInterface
    void onViewReady2();

    @JavascriptInterface
    void setBlockClick(boolean z10);

    @JavascriptInterface
    void setDeviceOrientation(int i10);

    @JavascriptInterface
    void setForceGdpr(int i10);

    @JavascriptInterface
    void simulateClick(String str, int i10);

    @JavascriptInterface
    void toggleLoadingState(String str);

    @JavascriptInterface
    void toggleWidgetState(boolean z10);
}

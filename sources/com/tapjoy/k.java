package com.tapjoy;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends TJJSBridgeDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJAdUnit f53497a;

    public k(TJAdUnit tJAdUnit) {
        this.f53497a = tJAdUnit;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean dismiss() {
        this.f53497a.f52957b.finish();
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean fireContentReady() {
        this.f53497a.fireContentReady();
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Context getContext() {
        TJAdUnit tJAdUnit = this.f53497a;
        TJAdUnitActivity tJAdUnitActivity = tJAdUnit.f52957b;
        if (tJAdUnitActivity != null) {
            return tJAdUnitActivity;
        }
        TJWebView tJWebView = tJAdUnit.f52960e;
        if (tJWebView != null) {
            return tJWebView.getContext();
        }
        return null;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Map getOrientation() {
        HashMap map = new HashMap();
        Context context = getContext();
        if (context == null) {
            return map;
        }
        TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
        int screenWidth = tJDeviceUtils.getScreenWidth(context);
        int screenHeight = tJDeviceUtils.getScreenHeight(context);
        map.put("orientation", tJDeviceUtils.getOrientationString(screenWidth, screenHeight));
        map.put("width", Integer.valueOf(screenWidth));
        map.put("height", Integer.valueOf(screenHeight));
        map.put("rotation", Integer.valueOf(tJDeviceUtils.getScreenRotation(context, screenWidth, screenHeight)));
        return map;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final int getStatusBarHeight() {
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        return TJDeviceUtils.INSTANCE.getStatusBarHeight(context);
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void getTextZoom(TJTaskHandler tJTaskHandler) {
        TapjoyUtil.runOnMainThread(new f(this, tJTaskHandler));
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final WebView getWebView() {
        return this.f53497a.f52960e;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setBackgroundColor(String str, TJTaskHandler tJTaskHandler) {
        TapjoyUtil.runOnMainThread(new h(this, str, tJTaskHandler));
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setCloseButtonClickable(boolean z10) {
        TapjoyUtil.runOnMainThread(new j(this, z10));
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setCloseButtonVisible(boolean z10) {
        TapjoyUtil.runOnMainThread(new i(this, z10));
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean setOrientation(int i10) {
        TJAdUnitActivity tJAdUnitActivity = this.f53497a.f52957b;
        if (tJAdUnitActivity == null) {
            return true;
        }
        tJAdUnitActivity.setRequestedOrientation(i10);
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setTextZoom(float f10) {
        TapjoyUtil.runOnMainThread(new g(this, f10));
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setupSdkBeacons(com.tapjoy.internal.g0 g0Var) {
        TJAdUnit tJAdUnit = this.f53497a;
        tJAdUnit.f52966k = g0Var;
        if (g0Var == null || !tJAdUnit.f52961f || TextUtils.isEmpty(g0Var.f53311c) || g0Var.f53314f) {
            return;
        }
        g0Var.f53314f = true;
        new com.tapjoy.internal.e0(g0Var, new HashMap(g0Var.f53310b)).start();
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void shouldClose(boolean z10) {
        TJAdUnitActivity tJAdUnitActivity;
        if (!z10 || (tJAdUnitActivity = this.f53497a.f52957b) == null) {
            return;
        }
        tJAdUnitActivity.finish();
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean unsetOrientation() {
        TJAdUnitActivity tJAdUnitActivity = this.f53497a.f52957b;
        if (tJAdUnitActivity == null) {
            return true;
        }
        tJAdUnitActivity.setRequestedOrientation(-1);
        return true;
    }
}

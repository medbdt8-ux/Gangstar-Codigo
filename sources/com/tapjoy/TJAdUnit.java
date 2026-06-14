package com.tapjoy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes8.dex */
public class TJAdUnit {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJAdUnitWebViewListener f52956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJAdUnitActivity f52957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJAdUnitJSBridge f52958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f52959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TJWebView f52960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f52962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f52963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f52964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.tapjoy.internal.g0 f52966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TapjoyCache f52967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f52968m = new d(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f52969n = new e(this);

    public interface TJAdUnitWebViewListener {
        void onClosed();

        void onContentReady();
    }

    public void closeRequested(boolean z10) {
        this.f52958c.closeRequested(Boolean.valueOf(z10));
    }

    @VisibleForTesting
    public void destroy() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f52958c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.destroy();
        }
        View view = this.f52959d;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f52959d);
            }
            this.f52959d = null;
        }
        TJWebView tJWebView = this.f52960e;
        if (tJWebView != null) {
            tJWebView.destroy();
            this.f52960e = null;
        }
        this.f52964i = false;
        this.f52961f = false;
        setAdUnitActivity(null);
        TJAdUnitWebViewListener tJAdUnitWebViewListener = this.f52956a;
        if (tJAdUnitWebViewListener != null) {
            tJAdUnitWebViewListener.onClosed();
        }
        resetContentLoadState();
    }

    public void fireContentReady() {
        TJAdUnitWebViewListener tJAdUnitWebViewListener = this.f52956a;
        if (tJAdUnitWebViewListener != null) {
            tJAdUnitWebViewListener.onContentReady();
        }
    }

    public View getBackgroundView() {
        return this.f52959d;
    }

    public boolean getCloseRequested() {
        return this.f52958c.closeRequested;
    }

    public com.tapjoy.internal.g0 getSdkBeacon() {
        return this.f52966k;
    }

    public TJWebView getWebView() {
        return this.f52960e;
    }

    public boolean hasCalledLoad() {
        return this.f52962g;
    }

    public void invokeBridgeCallback(String str, Object... objArr) {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f52958c;
        if (tJAdUnitJSBridge == null || str == null) {
            return;
        }
        tJAdUnitJSBridge.invokeJSCallback(str, objArr);
    }

    public boolean isPrerendered() {
        return this.f52963h;
    }

    public void load(TJPlacementData tJPlacementData, boolean z10, Context context) {
        this.f52962g = false;
        TapjoyUtil.runOnMainThread(new c(this, context, tJPlacementData, z10));
    }

    public void notifyOrientationChanged() {
        TJAdUnitActivity tJAdUnitActivity;
        if (this.f52958c == null || (tJAdUnitActivity = this.f52957b) == null) {
            return;
        }
        TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
        int screenWidth = tJDeviceUtils.getScreenWidth(tJAdUnitActivity);
        int screenHeight = tJDeviceUtils.getScreenHeight(this.f52957b);
        this.f52958c.notifyOrientationChanged(tJDeviceUtils.getOrientationString(screenWidth, screenHeight), screenWidth, screenHeight);
    }

    public void notifyThemeChanged() {
        TJAdUnitActivity tJAdUnitActivity;
        if (this.f52958c == null || (tJAdUnitActivity = this.f52957b) == null) {
            return;
        }
        this.f52958c.notifyThemeChanged((tJAdUnitActivity.getResources().getConfiguration().uiMode & 48) == 32 ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT);
    }

    public void pause() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f52958c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.setEnabled(false);
            this.f52958c.pause();
        }
    }

    public boolean preload(TJPlacementData tJPlacementData, Context context) {
        if (this.f52962g || !tJPlacementData.isPrerenderingRequested() || !TJPlacementManager.canPreRenderPlacement() || TapjoyConnectCore.getInstance().isViewOpen()) {
            fireContentReady();
            return false;
        }
        TapjoyLog.i("Pre-rendering ad unit for placement: " + tJPlacementData.getPlacementName());
        TJPlacementManager.incrementPlacementPreRenderCount();
        load(tJPlacementData, true, context);
        return true;
    }

    public void resetContentLoadState() {
        this.f52962g = false;
        this.f52965j = false;
        this.f52963h = false;
    }

    public void resume() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f52958c;
        if (tJAdUnitJSBridge == null) {
            TJAdUnitActivity tJAdUnitActivity = this.f52957b;
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.finish();
                TapjoyLog.w("Failed to resume TJAdUnit. TJAdUnitBridge is null.");
                return;
            }
            return;
        }
        if (tJAdUnitJSBridge.didLaunchOtherActivity) {
            TapjoyLog.d("onResume bridge.didLaunchOtherActivity callbackID: " + this.f52958c.otherActivityCallbackID);
            TJAdUnitJSBridge tJAdUnitJSBridge2 = this.f52958c;
            tJAdUnitJSBridge2.invokeJSCallback(tJAdUnitJSBridge2.otherActivityCallbackID, Boolean.TRUE);
            this.f52958c.didLaunchOtherActivity = false;
        }
        this.f52958c.setEnabled(true);
        this.f52958c.resume();
    }

    public void setAdUnitActivity(TJAdUnitActivity tJAdUnitActivity) {
        this.f52957b = tJAdUnitActivity;
    }

    public void setVisible(boolean z10) {
        TJAdUnitJSBridge tJAdUnitJSBridge;
        TJAdUnitActivity tJAdUnitActivity;
        if (this.f52958c != null && (tJAdUnitActivity = this.f52957b) != null) {
            TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
            int screenWidth = tJDeviceUtils.getScreenWidth(tJAdUnitActivity);
            int screenHeight = tJDeviceUtils.getScreenHeight(this.f52957b);
            this.f52958c.notifyOrientationChanged(tJDeviceUtils.getOrientationString(screenWidth, screenHeight), screenWidth, screenHeight);
        }
        this.f52961f = z10;
        if (z10 && this.f52965j && (tJAdUnitJSBridge = this.f52958c) != null) {
            tJAdUnitJSBridge.display();
        }
    }

    public void setWebViewListener(TJAdUnitWebViewListener tJAdUnitWebViewListener) {
        this.f52956a = tJAdUnitWebViewListener;
    }
}

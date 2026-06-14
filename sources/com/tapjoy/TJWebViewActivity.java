package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class TJWebViewActivity extends TJActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f53157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TJWebView f53158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TJAdUnitJSBridge f53159g;

    public class BridgeDelegate extends TJJSBridgeDelegate {
        public BridgeDelegate() {
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean dismiss() {
            super.dismiss();
            TJWebViewActivity.this.finish();
            return true;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean fireContentReady() {
            super.fireContentReady();
            TJWebViewActivity.this.setProgressSpinnerVisibility(false);
            return true;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public Context getContext() {
            return TJWebViewActivity.this;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public Map<String, Object> getOrientation() {
            HashMap map = new HashMap();
            TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
            int screenWidth = tJDeviceUtils.getScreenWidth(TJWebViewActivity.this);
            int screenHeight = tJDeviceUtils.getScreenHeight(TJWebViewActivity.this);
            map.put("orientation", tJDeviceUtils.getOrientationString(screenWidth, screenHeight));
            map.put("width", Integer.valueOf(screenWidth));
            map.put("height", Integer.valueOf(screenHeight));
            return map;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public int getStatusBarHeight() {
            Context context = getContext();
            if (context == null) {
                return 0;
            }
            return TJDeviceUtils.INSTANCE.getStatusBarHeight(context);
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void getTextZoom(TJTaskHandler<Float> tJTaskHandler) {
            TapjoyUtil.runOnMainThread(new o0(this, tJTaskHandler));
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public WebView getWebView() {
            return TJWebViewActivity.this.f53158f;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void setBackgroundColor(String str, TJTaskHandler<Boolean> tJTaskHandler) {
            TapjoyUtil.runOnMainThread(new l0(this, str, tJTaskHandler));
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void setCloseButtonClickable(boolean z10) {
            super.setCloseButtonClickable(z10);
            TapjoyUtil.runOnMainThread(new n0(this, z10));
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void setCloseButtonVisible(boolean z10) {
            super.setCloseButtonVisible(z10);
            TapjoyUtil.runOnMainThread(new m0(this, z10));
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean setOrientation(int i10) {
            TJWebViewActivity.this.setRequestedOrientation(i10);
            return true;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void setTextZoom(float f10) {
            TapjoyUtil.runOnMainThread(new p0(this, f10));
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public void shouldClose(boolean z10) {
            if (z10) {
                TJWebViewActivity.this.finish();
            }
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean unsetOrientation() {
            TJWebViewActivity.this.setRequestedOrientation(-1);
            return true;
        }
    }

    @Override // com.tapjoy.TJActivity
    public final void a() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53159g;
        if (tJAdUnitJSBridge == null || tJAdUnitJSBridge.closeRequested) {
            return;
        }
        TapjoyLog.d(TJAdUnitConstants.String.CLOSE_REQUESTED);
        this.f53159g.closeRequested(Boolean.FALSE);
        new Handler(getMainLooper()).postDelayed(new k0(this), 1000L);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f53159g != null) {
            TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
            int screenWidth = tJDeviceUtils.getScreenWidth(this);
            int screenHeight = tJDeviceUtils.getScreenHeight(this);
            this.f53159g.notifyOrientationChanged(tJDeviceUtils.getOrientationString(screenWidth, screenHeight), screenWidth, screenHeight);
            this.f53159g.notifyThemeChanged((getResources().getConfiguration().uiMode & 48) == 32 ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT);
        }
    }

    @Override // com.tapjoy.TJActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        boolean zBooleanValue;
        Bundle extras;
        super.onCreate(bundle);
        setRequestedOrientation(TJDeviceUtils.INSTANCE.getScreenOrientation(this));
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            str = null;
            str2 = null;
            zBooleanValue = false;
        } else {
            String str3 = extras.containsKey("url") ? (String) intent.getExtras().get("url") : null;
            zBooleanValue = extras.containsKey(TJAdUnitConstants.String.REUSE_HTML) ? ((Boolean) intent.getExtras().get(TJAdUnitConstants.String.REUSE_HTML)).booleanValue() : false;
            str2 = extras.containsKey(TJAdUnitConstants.String.HTML) ? (String) intent.getExtras().get(TJAdUnitConstants.String.HTML) : null;
            str = str3;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View view = new View(this);
        this.f53157e = view;
        view.setBackgroundColor(0);
        this.f52952a.addView(this.f53157e, -1, -1);
        TJWebView tJWebView = new TJWebView(this);
        this.f53158f = tJWebView;
        tJWebView.setWebViewClient(new q0(this));
        this.f53159g = new TJAdUnitJSBridge(new BridgeDelegate());
        if (zBooleanValue) {
            this.f53158f.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
        } else {
            this.f53158f.loadUrl(str);
        }
        this.f52952a.addView(this.f53158f, -1, -1);
        this.f52952a.addView(this.f52955d);
        this.f52952a.addView(this.f52954c);
        setContentView(this.f52952a, layoutParams);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.f52952a.removeAllViews();
        TJWebView tJWebView = this.f53158f;
        if (tJWebView != null) {
            tJWebView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.f53158f.destroy();
            this.f53158f = null;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53159g;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.destroy();
            this.f53159g = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        TJWebView tJWebView = this.f53158f;
        if (tJWebView != null) {
            tJWebView.onPause();
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53159g;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.setEnabled(false);
            this.f53159g.pause();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        TJWebView tJWebView = this.f53158f;
        if (tJWebView != null) {
            tJWebView.onResume();
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53159g;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.setEnabled(true);
            this.f53159g.resume();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle, @Nullable PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
    }
}

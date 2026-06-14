package com.kpadplayer.sdk.ads.internal.html_view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ironsource.D5;
import com.kpadplayer.general.IViewVisibilityEventListener;
import com.kpadplayer.general.ViewVisibilityEventListener;
import com.kpadplayer.general.utils.ConstantDef;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HtmlFiveWebView extends WebView {
    private static final String TAG = "HtmlFiveWebView";
    private ViewVisibilityEventListener mViewVisibilityEventListener;
    private WebViewVisibilityListener mWebViewIVisibilityListener;

    public interface WebViewVisibilityListener {
        void onWebViewBecameVisible(boolean z10);
    }

    public HtmlFiveWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getSettings().setMixedContentMode(0);
    }

    private void initWebView(Context context) {
        if (this.mViewVisibilityEventListener == null) {
            ViewVisibilityEventListener viewVisibilityEventListener = new ViewVisibilityEventListener(this);
            this.mViewVisibilityEventListener = viewVisibilityEventListener;
            viewVisibilityEventListener.setViewVisibilityEventListener(new IViewVisibilityEventListener() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlFiveWebView.1
                @Override // com.kpadplayer.general.IViewVisibilityEventListener
                public void onViewBecameVisible(boolean z10) {
                    if (HtmlFiveWebView.this.mWebViewIVisibilityListener != null) {
                        HtmlFiveWebView.this.mWebViewIVisibilityListener.onWebViewBecameVisible(z10);
                    }
                }
            });
        }
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        WebView.setWebContentsDebuggingEnabled(ConstantDef.DGM);
        setDrawingCacheBackgroundColor(0);
        setBackgroundColor(Color.argb(1, 0, 0, 0));
        setFocusableInTouchMode(true);
        setFocusable(true);
        setBackground(null);
        getRootView().setBackground(null);
        getSettings().setDatabaseEnabled(true);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setDisplayZoomControls(false);
        getSettings().setGeolocationDatabasePath(context.getFilesDir().toString());
        getSettings().setAllowContentAccess(false);
        getSettings().setDefaultTextEncodingName(D5.N);
        getSettings().setGeolocationEnabled(true);
        getSettings().setSupportMultipleWindows(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        getSettings().setBlockNetworkImage(false);
        applyProperties(new JSONObject());
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setSupportZoom(false);
        getSettings().setAllowFileAccessFromFileURLs(true);
        getSettings().setAllowUniversalAccessFromFileURLs(true);
        getSettings().setSaveFormData(false);
        getSettings().setLoadWithOverviewMode(false);
        getSettings().setUseWideViewPort(false);
        getSettings().setCacheMode(2);
        setLayerType(2, null);
        getSettings().setMixedContentMode(0);
    }

    private void initWorkingSettingsForVideoInWebView() {
        getSettings().setJavaScriptEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        getSettings().setMixedContentMode(0);
        setDrawingCacheBackgroundColor(0);
        setBackgroundColor(Color.argb(1, 0, 0, 0));
        setFocusableInTouchMode(true);
        setFocusable(true);
        getSettings().setDatabaseEnabled(true);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setDisplayZoomControls(false);
        getSettings().setGeolocationDatabasePath(getContext().getFilesDir().toString());
        getSettings().setAllowContentAccess(false);
        getSettings().setDefaultTextEncodingName(D5.N);
        getSettings().setGeolocationEnabled(true);
        getSettings().setSupportMultipleWindows(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        getSettings().setBlockNetworkImage(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setSupportZoom(false);
        getSettings().setAllowFileAccessFromFileURLs(true);
        getSettings().setAllowUniversalAccessFromFileURLs(true);
        getSettings().setSaveFormData(false);
        getSettings().setLoadWithOverviewMode(false);
        getSettings().setUseWideViewPort(false);
        getSettings().setCacheMode(2);
        setLayerType(2, null);
        getSettings().setMixedContentMode(0);
        getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        WebView.setWebContentsDebuggingEnabled(ConstantDef.DGM);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
    }

    public void applyProperties(JSONObject jSONObject) {
        if (jSONObject != null) {
            getSettings().setMediaPlaybackRequiresUserGesture(jSONObject.optBoolean("setMediaPlaybackRequiersGesture", false));
            getSettings().setDomStorageEnabled(jSONObject.optBoolean("setDomStorageEnabled", true));
            getSettings().setAllowFileAccess(jSONObject.optBoolean("setAllowFileAccess", true));
            getSettings().setSupportZoom(jSONObject.optBoolean("setZoomSupport", false));
            getSettings().setAllowFileAccessFromFileURLs(jSONObject.optBoolean("setAllowFileAccessFromFileUrls", true));
            getSettings().setAllowUniversalAccessFromFileURLs(jSONObject.optBoolean("setAllowUniversalAccessFromFileURLs", true));
            if (jSONObject.optBoolean("setHardwareAcceleration", true)) {
                setLayerType(2, null);
            } else {
                setLayerType(1, null);
            }
            getSettings().setSaveFormData(jSONObject.optBoolean("setSaveFormData", false));
            getSettings().setLoadWithOverviewMode(jSONObject.optBoolean("setLoadWithOverviewMode", false));
            getSettings().setUseWideViewPort(jSONObject.optBoolean("setUseWideViewPort", false));
            getSettings().setCacheMode(jSONObject.optInt("setCacheMode", 2));
            if (jSONObject.has("setBackgroundColor")) {
                try {
                    setBackgroundColor(Color.argb(1, 0, 0, 0));
                } catch (Exception unused) {
                }
            }
        }
        setBackgroundColor(Color.argb(1, 0, 0, 0));
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
    }

    public void setWebViewVisibilityListener(WebViewVisibilityListener webViewVisibilityListener) {
        this.mWebViewIVisibilityListener = webViewVisibilityListener;
    }

    public synchronized void stopAndReleaseWebView() {
        loadUrl("");
        stopLoading();
        clearHistory();
        removeAllViews();
        destroyDrawingCache();
    }

    public HtmlFiveWebView(Context context) {
        super(context);
        try {
            initWebView(context);
        } catch (Exception e10) {
            Log.d(TAG, "HtmlFiveWebView | Constructor | Exception: " + e10.getLocalizedMessage());
        }
        getSettings().setMixedContentMode(0);
    }

    public HtmlFiveWebView(Context context, boolean z10) {
        super(context);
        initWorkingSettingsForVideoInWebView();
    }
}

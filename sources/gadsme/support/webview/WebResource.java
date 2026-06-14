package gadsme.support.webview;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import gadsme.support.Audio;
import gadsme.support.Native;
import gadsme.support.resource.RenderBitmapResource;
import gadsme.support.resource.Resource;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class WebResource extends Resource implements RenderBitmapResource {
    private static String sGadsmeBridgeJavascript;
    private static String sGadsmeBridgeJavascriptAddon;
    private Activity mActivity;
    private Bitmap mBitmap;
    private AtomicBoolean mBitmapBusy;
    private Bitmap.Config mBitmapConfig;
    private boolean mBitmapReady;
    private Canvas mCanvas;
    private int mContentHeight;
    private int mContentWidth;
    private float mCurrentAudioVolume;
    private int mCurrentLoadRequestId;
    private String mCurrentOrientation;
    private boolean mDestroyed;
    private AtomicBoolean mDidFetchBitmapPixels;
    private boolean mDidRequestBitmapRender;
    private double mExplicitDrawInterval;
    private Runnable mExplicitDrawRunnable;
    private AtomicBoolean mGadsmeBridgeInserted;
    private Handler mHandler;
    private boolean mHardwareAccelerated;
    private boolean mHasPageError;
    private boolean mHasTargetUrlError;
    private boolean mHasVisitedClick;
    private boolean mHasWebViewError;
    private int mHeight;
    private boolean mIsClicked;
    private boolean mIsClicking;
    private boolean mIsLoaded;
    private Listener mListener;
    private String mLoadedContent;
    private String mLoadedUrl;
    private float mMraidAdHeight;
    private float mMraidAdWidth;
    private float mMraidExposedPercentage;
    private int mMraidScreenHeight;
    private int mMraidScreenWidth;
    private boolean mMraidStateReady;
    private String mMraidVisibleRectangle;
    private int mNextLoadRequestId;
    private OrientationEventListener mOrientationListener;
    private boolean mOrientationLocked;
    private boolean mOrientationMonitoringStarted;
    private boolean mPageLoading;
    private ViewGroup mParent;
    private Runnable mPostFetchPixelsRunnable;
    private Runnable mPostRenderWebViewRunnable;
    private boolean mPostRenderWebViewScheduled;
    private Runnable mRequestBitmapRenderRunnable;
    private int mTargetBitmapFormat;
    private String mTargetContent;
    private String mTargetUrl;
    private boolean mVerticalFlip;
    private Runnable mVolumeMonitoringRunnable;
    private boolean mVolumeMonitoringStarted;
    private WebResourceWebView mWebView;
    private boolean mWebViewDestroyed;
    private AtomicBoolean mWebViewVisible;
    private int mWidth;

    public interface Listener {
        void onBitmapReady(Bitmap.Config config, int i10, int i11);

        void onDestroyWebView();

        void onError(String str, int i10);

        void onImpression(String str);

        void onPageClick(String str);

        void onPageLoaded();

        void onReset();

        void onWarning(String str);
    }

    public class MraidBridge {
        private MraidBridge() {
        }

        @JavascriptInterface
        public void boot() {
            WebResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.webview.WebResource.MraidBridge.1
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    if (WebResource.this.mMraidStateReady) {
                        return;
                    }
                    WebResource.this.mMraidStateReady = true;
                    WebResource.this.mraidSetScreenMetrics();
                    WebResource.this.startAudioVolumeMonitoring();
                    WebResource.this.startOrientationMonitoring();
                    if (Native.GADSME_SDK_VERSION != null) {
                        str = "window.gadsmebridge.setHostSDKVersion('" + Native.GADSME_SDK_VERSION + "'); ";
                    } else {
                        str = "";
                    }
                    String str2 = str + "window.gadsmebridge.setState('default'); window.gadsmebridge.notifyReadyEvent(); ";
                    if (WebResource.this.mWebView != null) {
                        WebResource.this.mWebView.evaluateJavascript(str2, null);
                    }
                }
            });
        }

        @JavascriptInterface
        public void consoleLog(String str) {
            Log.d("GADSME", "console.log: " + str);
        }

        @JavascriptInterface
        public void impression(final String str) {
            WebResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.webview.WebResource.MraidBridge.2
                @Override // java.lang.Runnable
                public void run() {
                    WebResource.this.mListener.onImpression(str);
                }
            });
        }

        @JavascriptInterface
        public void runCommand(final String str, final String str2) {
            WebResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.webview.WebResource.MraidBridge.3
                @Override // java.lang.Runnable
                public void run() {
                    String string;
                    try {
                        JSONArray jSONArray = new JSONArray(str2);
                        if (WebResource.this.mIsClicked && "open".equals(str) && jSONArray.length() >= 2 && "url".equals(jSONArray.getString(0)) && (string = jSONArray.getString(1)) != null) {
                            WebResource.this.openClickUrl(string);
                        }
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            });
        }
    }

    public class WebResourceWebView extends WebView {
        public WebResourceWebView(Context context) {
            super(context);
        }

        @SuppressLint({"WrongCall"})
        public void explicitDraw() {
            if (WebResource.this.mCanvas != null) {
                super.onDraw(WebResource.this.mCanvas);
            }
        }

        @Override // android.webkit.WebView, android.view.View
        public void onDraw(Canvas canvas) {
            if (WebResource.this.mCanvas == null) {
                super.onDraw(canvas);
            } else {
                super.onDraw(WebResource.this.mCanvas);
                WebResource.this.schedulePostRenderWebViewRunnable();
            }
        }

        @Override // android.view.View
        public boolean onFilterTouchEventForSecurity(MotionEvent motionEvent) {
            return WebResource.this.mIsClicking;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
            return null;
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (WebResource.this.mIsClicking) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    public WebResource(int i10, Activity activity, boolean z10, int i11, int i12, double d10) {
        this(i10, activity, z10, i11, i12, d10, null);
    }

    private int findHtmlHeadIndex(String str) {
        int length = str.length();
        int i10 = 0;
        boolean z10 = false;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (z10) {
                if (cCharAt == '-' && str.substring(i10, Math.min(i10 + 3, length)).equals("-->")) {
                    i10 += 2;
                    z10 = false;
                }
            } else if (cCharAt != '<') {
                continue;
            } else if (str.substring(i10, Math.min(i10 + 4, length)).equals("<!--")) {
                i10 += 3;
                z10 = true;
            } else if (str.substring(i10, Math.min(i10 + 5, length)).toLowerCase().equals("<head")) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private WebViewClient getWebViewClient() {
        return new WebViewClient() { // from class: gadsme.support.webview.WebResource.8
            private boolean handleRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (renderProcessGoneDetail.didCrash()) {
                        WebResource.this.mWebViewVisible.set(false);
                        WebResource.this.mWebViewDestroyed = true;
                        WebResource.this.mIsLoaded = false;
                        WebResource.this.mPageLoading = false;
                        if (WebResource.this.mParent != null) {
                            WebResource.this.mParent.removeView(webView);
                        }
                        webView.destroy();
                        WebResource.this.mWebView = null;
                        if (WebResource.this.mListener != null) {
                            WebResource.this.mListener.onDestroyWebView();
                        }
                    } else {
                        WebResource.this.mHasPageError = true;
                        WebResource.this.mIsLoaded = false;
                        WebResource.this.mPageLoading = false;
                        webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                        if (WebResource.this.mListener != null) {
                            WebResource.this.mListener.onError("Render process is gone, page cleared", 3);
                        }
                    }
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (WebResource.this.mIsLoaded || WebResource.this.mHasTargetUrlError || !WebResource.this.mPageLoading) {
                    return;
                }
                WebResource.this.mPageLoading = false;
                WebResource.this.mIsLoaded = true;
                WebResource webResource = WebResource.this;
                webResource.mLoadedContent = webResource.mTargetContent;
                WebResource webResource2 = WebResource.this;
                webResource2.mLoadedUrl = webResource2.mTargetUrl;
                if (WebResource.this.mListener != null) {
                    WebResource.this.mListener.onPageLoaded();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                super.onReceivedError(webView, i10, str, str2);
                if (WebResource.this.mPageLoading) {
                    WebResource.this.mHasPageError = true;
                    if (WebResource.this.mTargetUrl == null || !WebResource.this.mTargetUrl.equals(str2)) {
                        return;
                    }
                    WebResource.this.mPageLoading = false;
                    WebResource.this.mHasTargetUrlError = true;
                    if (WebResource.this.mListener != null) {
                        WebResource.this.mListener.onError("Failed to load target url: " + WebResource.this.mTargetUrl, 1);
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return Build.VERSION.SDK_INT >= 26 ? handleRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (WebResource.sGadsmeBridgeJavascript != null && webResourceRequest.getUrl().toString().endsWith("mraid.js")) {
                    if (WebResource.this.mGadsmeBridgeInserted.getAndSet(true)) {
                        return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream("".getBytes(StandardCharsets.UTF_8)));
                    }
                    String str = WebResource.sGadsmeBridgeJavascript;
                    if (WebResource.sGadsmeBridgeJavascriptAddon != null) {
                        str = WebResource.sGadsmeBridgeJavascriptAddon + " " + str;
                    }
                    return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8)));
                }
                if (WebResource.sGadsmeBridgeJavascriptAddon != null && ((webResourceRequest.getUrl().toString().toLowerCase().endsWith(".html") || webResourceRequest.getUrl().toString().toLowerCase().endsWith(".htm")) && webResourceRequest.getMethod().toUpperCase().equals("GET"))) {
                    try {
                        URL url = new URL(webResourceRequest.getUrl().toString());
                        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                        for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                        }
                        url.getProtocol();
                        url.getHost();
                        httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                        HashMap map = new HashMap();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            if (entry2.getKey() != null && !entry2.getValue().isEmpty()) {
                                map.put(entry2.getKey(), entry2.getValue().get(0));
                            }
                        }
                        String contentType = httpURLConnection.getContentType();
                        String contentEncoding = httpURLConnection.getContentEncoding();
                        StringBuilder sb2 = new StringBuilder(8192);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"), 8192);
                        char[] cArr = new char[4096];
                        while (true) {
                            int i10 = bufferedReader.read(cArr);
                            if (i10 == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, i10);
                        }
                        bufferedReader.close();
                        return new WebResourceResponse(contentType != null ? contentType.split(";")[0] : "text/html", httpURLConnection.getContentEncoding(), 200, "OK", map, new ByteArrayInputStream(WebResource.this.insertGadsmeBridgeAddonInHtml(sb2.toString()).getBytes(contentEncoding != null ? contentEncoding : "UTF-8")));
                    } catch (Throwable unused) {
                    }
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                Uri url = webResourceRequest.getUrl();
                String string = url != null ? url.toString() : null;
                if (string != null && WebResource.this.mIsClicked && WebResource.this.mIsLoaded) {
                    return WebResource.this.openClickUrl(string);
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str != null && WebResource.this.mIsClicked && WebResource.this.mIsLoaded) {
                    return WebResource.this.openClickUrl(str);
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                Uri url;
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (WebResource.this.mPageLoading) {
                    WebResource.this.mHasPageError = true;
                    if (WebResource.this.mTargetUrl == null || (url = webResourceRequest.getUrl()) == null || !WebResource.this.mTargetUrl.equals(url.toString())) {
                        return;
                    }
                    WebResource.this.mPageLoading = false;
                    WebResource.this.mHasTargetUrlError = true;
                    if (WebResource.this.mListener != null) {
                        WebResource.this.mListener.onError("Failed to load target url: " + WebResource.this.mTargetUrl, 1);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String insertGadsmeBridgeAddonInHtml(String str) {
        int iFindHtmlHeadIndex;
        int iIndexOf;
        String str2 = sGadsmeBridgeJavascriptAddon;
        if (str2 == null || (iFindHtmlHeadIndex = findHtmlHeadIndex(str)) == -1 || (iIndexOf = str.indexOf(62, iFindHtmlHeadIndex)) == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = iIndexOf + 1;
        sb2.append(str.substring(0, i10));
        sb2.append("<script type=\"text/javascript\">");
        sb2.append(str2);
        sb2.append("</script>");
        sb2.append(str.substring(i10));
        return sb2.toString();
    }

    private String insertGadsmeBridgeJavascriptInHtml(String str) {
        int iFindHtmlHeadIndex;
        int iIndexOf;
        if (sGadsmeBridgeJavascript == null || (iFindHtmlHeadIndex = findHtmlHeadIndex(str)) == -1 || (iIndexOf = str.indexOf(62, iFindHtmlHeadIndex)) == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = iIndexOf + 1;
        sb2.append(str.substring(0, i10));
        sb2.append("<script type=\"text/javascript\">");
        sb2.append(sGadsmeBridgeJavascript);
        sb2.append("</script>");
        sb2.append(str.substring(i10));
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mraidBindScreenMetrics() {
        mraidSetScreenMetrics();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: gadsme.support.webview.WebResource.9
            @Override // java.lang.Runnable
            public void run() {
                if (WebResource.this.mDestroyed) {
                    return;
                }
                WebResource.this.mraidBindScreenMetrics();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mraidSetScreenMetrics() {
        if (!this.mMraidStateReady || this.mWebView == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int iCeil = displayMetrics.heightPixels;
        int iCeil2 = displayMetrics.widthPixels;
        if (iCeil > 0 && iCeil2 > 0) {
            float fMax = Math.max(this.mContentWidth / iCeil, this.mContentHeight / iCeil2);
            iCeil = (int) Math.ceil(r1 * fMax);
            iCeil2 = (int) Math.ceil(r0 * fMax);
            if (this.mMraidScreenWidth != iCeil || this.mMraidScreenHeight != iCeil2) {
                this.mMraidScreenWidth = iCeil;
                this.mMraidScreenHeight = iCeil2;
                this.mWebView.evaluateJavascript("window.gadsmebridge.setScreenSize(" + iCeil + "," + iCeil2 + "); window.gadsmebridge.setMaxSize(" + iCeil + "," + iCeil2 + ");", null);
            }
        }
        int i10 = this.mContentWidth;
        if (i10 <= 0 || this.mHeight <= 0) {
            return;
        }
        int iRound = this.mContentHeight;
        if (iRound > 0 && (i10 * iRound) / (iCeil * iCeil2) < 0.016d) {
            float f10 = iCeil * iCeil2 * 0.016f;
            float f11 = i10;
            float f12 = iRound;
            float f13 = f10 / (f11 * f12);
            int iRound2 = Math.round(f11 * f13);
            iRound = Math.round(f12 * f13);
            i10 = iRound2;
        }
        if (i10 == this.mMraidAdWidth && iRound == this.mMraidAdHeight) {
            return;
        }
        this.mMraidAdWidth = this.mContentWidth;
        this.mMraidAdHeight = this.mContentHeight;
        this.mMraidVisibleRectangle = "{x:0,y:0,width:" + this.mMraidAdWidth + ",height:" + this.mMraidAdHeight + "}";
        this.mWebView.evaluateJavascript("window.gadsmebridge.setDefaultPosition(0,0," + this.mMraidAdWidth + "," + this.mMraidAdHeight + "); window.gadsmebridge.setCurrentPosition(0,0," + this.mMraidAdWidth + "," + this.mMraidAdHeight + ");", null);
        mraidSetExposure(this.mMraidExposedPercentage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openClickUrl(String str) {
        if (this.mWebView == null || str == null || !this.mIsClicked || !this.mIsLoaded) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://") && !str.startsWith("market://")) {
            return false;
        }
        if (!this.mHasVisitedClick) {
            this.mHasVisitedClick = true;
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onPageClick(str);
            }
        }
        return true;
    }

    public static void setGadsmeBridgeJavascript(String str) {
        sGadsmeBridgeJavascript = str;
    }

    public static void setGadsmeBridgeJavascriptAddon(String str) {
        sGadsmeBridgeJavascriptAddon = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAudioVolumeMonitoring() {
        if (this.mVolumeMonitoringStarted) {
            return;
        }
        this.mVolumeMonitoringStarted = true;
        Runnable runnable = new Runnable() { // from class: gadsme.support.webview.WebResource.4
            @Override // java.lang.Runnable
            public void run() {
                if (WebResource.this.mDestroyed || !WebResource.this.mVolumeMonitoringStarted) {
                    return;
                }
                WebResource.this.updateAudioVolume((float) Audio.sLastResolvedAudioVolume);
                WebResource.this.mHandler.postDelayed(WebResource.this.mVolumeMonitoringRunnable, 970L);
            }
        };
        this.mVolumeMonitoringRunnable = runnable;
        runnable.run();
    }

    private void startClickTimeFrame() {
        this.mIsClicking = true;
        this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.webview.WebResource.7
            @Override // java.lang.Runnable
            public void run() {
                WebResource.this.mIsClicking = false;
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startOrientationMonitoring() {
        if (this.mOrientationMonitoringStarted) {
            return;
        }
        this.mOrientationMonitoringStarted = true;
        updateOrientation();
        OrientationEventListener orientationEventListener = new OrientationEventListener(this.mActivity) { // from class: gadsme.support.webview.WebResource.5
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i10) {
                WebResource.this.updateOrientation();
            }
        };
        this.mOrientationListener = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            this.mOrientationListener.enable();
        }
    }

    private void stopAudioVolumeMonitoring() {
        this.mVolumeMonitoringStarted = false;
        Runnable runnable = this.mVolumeMonitoringRunnable;
        if (runnable != null) {
            this.mHandler.removeCallbacks(runnable);
            this.mVolumeMonitoringRunnable = null;
        }
    }

    private void stopOrientationMonitoring() {
        this.mOrientationMonitoringStarted = false;
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.mOrientationListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAudioVolume(float f10) {
        WebResourceWebView webResourceWebView;
        if (!this.mMraidStateReady || (webResourceWebView = this.mWebView) == null) {
            return;
        }
        this.mCurrentAudioVolume = f10;
        webResourceWebView.evaluateJavascript("window.gadsmebridge.setAudioVolume(" + f10 + ");", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOrientation() {
        int rotation = this.mActivity.getWindowManager().getDefaultDisplay().getRotation();
        String str = (rotation == 0 || rotation == 2) ? "portrait" : "landscape";
        boolean z10 = false;
        try {
            if (Settings.System.getInt(this.mActivity.getContentResolver(), "accelerometer_rotation", 1) == 0) {
                z10 = true;
            }
        } catch (Exception unused) {
        }
        if (this.mCurrentOrientation.equals(str) && this.mOrientationLocked == z10) {
            return;
        }
        this.mCurrentOrientation = str;
        this.mOrientationLocked = z10;
        if (!this.mMraidStateReady || this.mWebView == null) {
            return;
        }
        this.mWebView.evaluateJavascript("window.gadsmebridge.setAppOrientation('" + str + "', " + z10 + ");", null);
    }

    public boolean canFetchBitmap() {
        return (this.mWebViewVisible.get() || this.mDidFetchBitmapPixels.get()) ? false : true;
    }

    public void click(int i10, int i11) {
        if (this.mWebView != null) {
            this.mIsClicked = true;
            this.mHasVisitedClick = false;
            startClickTimeFrame();
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jUptimeMillis2 = SystemClock.uptimeMillis() + 100;
            float f10 = i10;
            float f11 = i11;
            this.mWebView.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 0, f10, f11, 0));
            this.mWebView.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 1, f10, f11, 0));
        }
    }

    public void destroy() {
        if (this.mDestroyed) {
            return;
        }
        mraidNotifyUnload();
        this.mDestroyed = true;
        stopAudioVolumeMonitoring();
        stopOrientationMonitoring();
        Resource.removeInstance(this.mResourceId);
        this.mPageLoading = false;
        this.mIsLoaded = false;
        this.mWebViewVisible.set(false);
        WebResourceWebView webResourceWebView = this.mWebView;
        if (webResourceWebView != null) {
            ViewGroup viewGroup = this.mParent;
            if (viewGroup != null) {
                viewGroup.removeView(webResourceWebView);
            }
            this.mWebView.destroy();
            this.mWebView = null;
        }
        destroyBitmap();
    }

    public void destroyBitmap() {
        if (this.mBitmap == null) {
            return;
        }
        if (this.mBitmapBusy.get()) {
            this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.webview.WebResource.10
                @Override // java.lang.Runnable
                public void run() {
                    WebResource.this.destroyBitmap();
                }
            }, 100L);
        } else {
            this.mBitmap.recycle();
            this.mBitmap = null;
        }
    }

    public int getContentHeight() {
        return this.mContentHeight;
    }

    public int getContentWidth() {
        return this.mContentWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public int getTargetBitmapFormat() {
        return this.mTargetBitmapFormat;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public Bitmap initBitmap(Bitmap.Config config, int i10) {
        this.mTargetBitmapFormat = i10;
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        this.mBitmapConfig = config;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mWidth, this.mHeight, config);
        this.mBitmap = bitmapCreateBitmap;
        return bitmapCreateBitmap;
    }

    public void initPostFetchPixelsRunnable() {
        this.mPostFetchPixelsRunnable = new Runnable() { // from class: gadsme.support.webview.WebResource.3
            @Override // java.lang.Runnable
            public void run() {
                if (WebResource.this.mDestroyed) {
                    return;
                }
                WebResource.this.onPostFetchPixels();
            }
        };
    }

    public void initPostRenderWebViewRunnable() {
        this.mPostRenderWebViewScheduled = false;
        this.mPostRenderWebViewRunnable = new Runnable() { // from class: gadsme.support.webview.WebResource.2
            @Override // java.lang.Runnable
            public void run() {
                if (WebResource.this.mDestroyed) {
                    return;
                }
                WebResource.this.mPostRenderWebViewScheduled = false;
                WebResource.this.onPostRenderWebView();
            }
        };
    }

    public void initRequestBitmapRenderRunnable() {
        this.mRequestBitmapRenderRunnable = new Runnable() { // from class: gadsme.support.webview.WebResource.1
            @Override // java.lang.Runnable
            public void run() {
                WebResource.this.requestBitmapRender();
            }
        };
    }

    public void initWebView() {
        try {
            WebResourceWebView webResourceWebView = new WebResourceWebView(this.mActivity);
            this.mWebView = webResourceWebView;
            if (this.mHardwareAccelerated) {
                webResourceWebView.setLayerType(2, null);
            }
            this.mWebView.setInitialScale(100);
            this.mWebView.setHorizontalScrollBarEnabled(false);
            this.mWebView.setVerticalScrollBarEnabled(false);
            this.mWebView.setWebViewClient(getWebViewClient());
            this.mWebView.setFilterTouchesWhenObscured(true);
            this.mWebView.addJavascriptInterface(new MraidBridge(), "GadsmeNativeBridgeAndroid");
            WebSettings settings = this.mWebView.getSettings();
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(false);
            settings.setJavaScriptEnabled(true);
            settings.setMixedContentMode(0);
            this.mMraidStateReady = false;
            mraidBindScreenMetrics();
            CookieManager.getInstance().setAcceptCookie(true);
            settings.setMixedContentMode(0);
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.mWebView, true);
            if (this.mExplicitDrawInterval > 0.0d) {
                this.mParent.addView(this.mWebView);
                Runnable runnable = new Runnable() { // from class: gadsme.support.webview.WebResource.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (WebResource.this.mIsLoaded && WebResource.this.mWebView != null) {
                            WebResource.this.mWebView.explicitDraw();
                        }
                        WebResource.this.mHandler.postDelayed(WebResource.this.mExplicitDrawRunnable, Math.round(WebResource.this.mExplicitDrawInterval * 1000.0d));
                    }
                };
                this.mExplicitDrawRunnable = runnable;
                this.mHandler.postDelayed(runnable, Math.round(this.mExplicitDrawInterval * 1000.0d));
            } else {
                this.mParent.addView(this.mWebView);
            }
            if (this.mCanvas == null && this.mBitmap != null) {
                this.mCanvas = new Canvas(this.mBitmap);
            }
            this.mWebViewVisible.set(true);
            this.mWebViewDestroyed = false;
        } catch (Throwable unused) {
            this.mHasWebViewError = true;
            this.mWebView = null;
            this.mListener.onError("Failed to initialize webview", 3);
        }
    }

    public void load(String str, String str2, int i10, int i11, Listener listener) {
        if (str2 != null) {
            loadContent(str2, i10, i11, listener);
        } else {
            loadUrl(str, i10, i11, listener);
        }
    }

    public void loadContent(String str, int i10, int i11, Listener listener) {
        loadInternal(null, str, i10, i11, listener);
    }

    public void loadInternal(String str, String str2, int i10, int i11, Listener listener) {
        if (this.mDestroyed) {
            return;
        }
        reset();
        int i12 = this.mNextLoadRequestId;
        this.mNextLoadRequestId = i12 + 1;
        this.mCurrentLoadRequestId = i12;
        this.mListener = listener;
        if (this.mHasWebViewError) {
            if (listener != null) {
                listener.onError("Cannot load content because web resource has errors", 3);
                return;
            }
            return;
        }
        if (this.mWebView == null) {
            initWebView();
        }
        if (this.mHasWebViewError || this.mWebView == null) {
            return;
        }
        this.mTargetContent = str2;
        this.mTargetUrl = str;
        this.mContentWidth = i10;
        this.mContentHeight = i11;
        this.mPageLoading = true;
        Rect rect = new Rect(0, 0, this.mContentWidth, this.mContentHeight);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        layoutParams.setMargins(rect.left, rect.top, 0, 0);
        this.mWebView.setLayoutParams(layoutParams);
        this.mWebView.measure(View.MeasureSpec.makeMeasureSpec(this.mContentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mContentHeight, 1073741824));
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setScale(this.mWidth / this.mContentWidth, this.mHeight / this.mContentHeight);
        if (this.mVerticalFlip) {
            float f10 = this.mWidth * 0.5f;
            matrix.postScale(1.0f, -1.0f, f10, f10);
        }
        this.mCanvas.setMatrix(matrix);
        if (str2 == null) {
            this.mWebView.setVisibility(0);
            this.mWebView.loadUrl(str);
            return;
        }
        if (!this.mGadsmeBridgeInserted.get() && sGadsmeBridgeJavascript != null) {
            this.mGadsmeBridgeInserted.set(true);
            str2 = insertGadsmeBridgeJavascriptInHtml(str2);
        }
        this.mWebView.setVisibility(0);
        this.mWebView.loadDataWithBaseURL(null, str2, "text/html; charset=utf-8", "UTF-8", null);
    }

    public void loadUrl(String str, int i10, int i11, Listener listener) {
        loadInternal(str, null, i10, i11, listener);
    }

    public void mraidNotifyUnload() {
        WebResourceWebView webResourceWebView;
        if (this.mDestroyed || !this.mMraidStateReady || (webResourceWebView = this.mWebView) == null) {
            return;
        }
        webResourceWebView.evaluateJavascript("window.gadsmebridge.notifyUnloadEvent();", null);
    }

    public void mraidSetExposure(float f10) {
        if (this.mDestroyed || !this.mMraidStateReady || this.mWebView == null) {
            return;
        }
        this.mMraidExposedPercentage = f10;
        String str = this.mMraidVisibleRectangle;
        if (str == null) {
            str = "null";
        }
        this.mWebView.evaluateJavascript(String.format("window.gadsmebridge.setExposure(%f, %s, %s);", Float.valueOf(f10), str, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI), null);
    }

    public void onPostFetchPixels() {
        requestBitmapRender();
    }

    public void onPostRenderWebView() {
        this.mDidRequestBitmapRender = false;
        this.mDidFetchBitmapPixels.set(false);
        setWebViewVisibility(false);
        if (this.mBitmap == null || this.mBitmapReady) {
            return;
        }
        this.mBitmapReady = true;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onBitmapReady(this.mBitmapConfig, this.mWidth, this.mHeight);
        }
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void requestBitmapRender() {
        if (this.mBitmap != null) {
            this.mDidRequestBitmapRender = true;
            setWebViewVisibility(true);
        }
    }

    public void reset() {
        if (this.mIsLoaded && this.mMraidStateReady) {
            mraidNotifyUnload();
        }
        if (this.mVolumeMonitoringStarted) {
            stopAudioVolumeMonitoring();
        }
        if (this.mOrientationMonitoringStarted) {
            stopOrientationMonitoring();
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onReset();
            this.mListener = null;
        }
        this.mPageLoading = false;
        this.mTargetUrl = null;
        this.mTargetContent = null;
        this.mHasPageError = false;
        this.mHasTargetUrlError = false;
        this.mIsClicked = false;
        this.mIsLoaded = false;
        this.mHasVisitedClick = false;
        this.mMraidScreenWidth = 0;
        this.mMraidScreenHeight = 0;
        this.mMraidAdWidth = 0.0f;
        this.mMraidAdHeight = 0.0f;
        this.mMraidStateReady = false;
        this.mGadsmeBridgeInserted.set(false);
        this.mCurrentLoadRequestId = -1;
    }

    public void schedulePostFetchPixelsRunnable() {
        this.mHandler.post(this.mPostFetchPixelsRunnable);
    }

    public void schedulePostRenderWebViewRunnable() {
        if (this.mPostRenderWebViewScheduled) {
            return;
        }
        this.mPostRenderWebViewScheduled = true;
        this.mHandler.post(this.mPostRenderWebViewRunnable);
    }

    public void setWebViewVisibility(boolean z10) {
        WebResourceWebView webResourceWebView;
        if (this.mDestroyed || this.mWebViewVisible.getAndSet(z10) == z10 || (webResourceWebView = this.mWebView) == null) {
            return;
        }
        webResourceWebView.setVisibility(z10 ? 0 : 4);
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public Bitmap tryLockBitmap() {
        if (!canFetchBitmap() || this.mBitmapBusy.getAndSet(true)) {
            return null;
        }
        return this.mBitmap;
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void unlockBitmap(boolean z10) {
        if (z10) {
            this.mDidFetchBitmapPixels.set(true);
            this.mBitmapBusy.set(false);
            schedulePostFetchPixelsRunnable();
        }
    }

    public WebResource(int i10, Activity activity, boolean z10, int i11, int i12, double d10, ViewGroup viewGroup) {
        super(i10);
        this.mNextLoadRequestId = 1;
        this.mMraidStateReady = false;
        this.mHasPageError = false;
        this.mHasTargetUrlError = false;
        this.mHasWebViewError = false;
        this.mHardwareAccelerated = false;
        this.mIsClicked = false;
        this.mIsClicking = false;
        this.mIsLoaded = false;
        this.mHasVisitedClick = false;
        this.mWebViewDestroyed = false;
        this.mListener = null;
        this.mExplicitDrawInterval = -1.0d;
        this.mExplicitDrawRunnable = null;
        this.mMraidAdWidth = 0.0f;
        this.mMraidAdHeight = 0.0f;
        this.mMraidScreenWidth = 0;
        this.mMraidScreenHeight = 0;
        this.mMraidExposedPercentage = 0.0f;
        this.mMraidVisibleRectangle = null;
        this.mCurrentAudioVolume = 1.0f;
        this.mCurrentOrientation = "portrait";
        this.mOrientationLocked = false;
        this.mVolumeMonitoringStarted = false;
        this.mOrientationMonitoringStarted = false;
        this.mVolumeMonitoringRunnable = null;
        this.mOrientationListener = null;
        this.mTargetBitmapFormat = 0;
        this.mDestroyed = false;
        this.mActivity = activity;
        this.mWidth = i11;
        this.mHeight = i12;
        this.mContentWidth = 0;
        this.mContentHeight = 0;
        this.mTargetContent = null;
        this.mTargetUrl = null;
        this.mLoadedContent = null;
        this.mLoadedUrl = null;
        this.mWebView = null;
        this.mWebViewVisible = new AtomicBoolean(false);
        this.mDidFetchBitmapPixels = new AtomicBoolean(false);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mIsClicked = false;
        this.mIsLoaded = false;
        this.mHasVisitedClick = false;
        this.mListener = null;
        this.mHasWebViewError = false;
        this.mCurrentLoadRequestId = -1;
        this.mPageLoading = false;
        this.mHasPageError = false;
        this.mHasTargetUrlError = false;
        this.mGadsmeBridgeInserted = new AtomicBoolean(false);
        this.mWebViewDestroyed = false;
        this.mDestroyed = false;
        this.mVerticalFlip = false;
        this.mDidRequestBitmapRender = false;
        this.mExplicitDrawRunnable = null;
        this.mExplicitDrawInterval = d10;
        this.mHardwareAccelerated = z10;
        this.mParent = viewGroup == null ? (ViewGroup) activity.getWindow().getDecorView().getRootView() : viewGroup;
        this.mCanvas = null;
        this.mBitmap = null;
        this.mBitmapBusy = new AtomicBoolean(false);
        this.mBitmapReady = false;
        initRequestBitmapRenderRunnable();
        initPostRenderWebViewRunnable();
        initPostFetchPixelsRunnable();
    }
}

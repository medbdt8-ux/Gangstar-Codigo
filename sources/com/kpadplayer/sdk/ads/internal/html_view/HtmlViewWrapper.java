package com.kpadplayer.sdk.ads.internal.html_view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.ironsource.D5;
import com.kpadplayer.general.ContentExecutionHandler;
import com.kpadplayer.general.cache.CacheWebViewFactory;
import com.kpadplayer.general.enums.ContentType;
import com.kpadplayer.general.loading_progress_view.LoadingProgressView;
import com.kpadplayer.general.parentalLock.ParentalLockDialog;
import com.kpadplayer.general.structure.ContentItem;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.ScreenUtils;
import com.kpadplayer.general.utils.SdkCookieManager;
import com.kpadplayer.general.utils.StorageLife;
import com.kpadplayer.general.utils.Utils;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlFiveWebView;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.kpadplayer.sdk.server.APIManager;
import com.kpadplayer.sdk.utils.TestUtils;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HtmlViewWrapper extends RelativeLayout implements HtmlJavaScriptInterafce {
    private static final String JS_OBJECT_NAME = "KidozAndroid";
    protected static final float LOADING_PROGRESS_DEFAULT_RATIO = 0.35f;
    protected static final int ON_AD_FAILED_TO_LOAD = 9;
    protected static final int ON_AD_FAILED_TO_START = 12;
    protected static final int ON_AD_IMPRESSION = 13;
    protected static final int ON_AD_LOADED = 5;
    protected static final int ON_AD_STARTED = 11;
    protected static final int ON_AD_STATE_CHANGE = 8;
    protected static final int ON_CLOSE = 3;
    protected static final int ON_LOAD_FINISHED = 0;
    protected static final int ON_LOAD_STARTED = 1;
    protected static final int ON_REWARDED = 6;
    protected static final int ON_REWARDED_STARTED = 7;
    protected static final int ON_VIEW_READY = 2;
    protected static final int ON_VIEW_READY_2 = 10;
    protected static final String TAG = "HtmlViewWrapper";
    private final APIManager apiManager;
    private boolean blockClick;
    private boolean isRequestingBid;
    protected AdState mAdState;
    protected boolean mAllowClickHandling;
    private boolean mAllowJSResize;
    private BannerInvokeUrlInterface mBannerInvokeUrlInterface;
    private BannerLoadJSInterface mBannerLoadJSInterface;
    private BannerShowJSInterface mBannerShowJSInterface;
    protected ContentItem mContentItem;
    protected Handler mEventHandler;
    protected Handler mExecutionHandler;
    protected String mHtmlPageUrl;
    protected IOnHtmlWebViewInterface mHtmlWeViewListener;
    protected SoftReference<Context> mInFocusActivityContext;
    protected boolean mIsShowClose;
    private String mLastOverloadUrl;
    protected LoadingProgressView mLoadingProgressView;
    private int mPreviousOrientation;
    protected IOnInitFinishedListener mSdkInitListener;
    protected String mStyleId;
    public HtmlFiveWebView mWebView;
    protected String mWidgetType;
    public boolean webViewInitialized;

    /* JADX INFO: renamed from: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper$25, reason: invalid class name */
    static /* synthetic */ class AnonymousClass25 {
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$general$enums$ContentType;
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$sdk$ads$AdType;

        static {
            int[] iArr = new int[ContentType.values().length];
            $SwitchMap$com$kpadplayer$general$enums$ContentType = iArr;
            try {
                iArr[ContentType.PROMOTED_PLAY_APPLICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$ContentType[ContentType.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AdType.values().length];
            $SwitchMap$com$kpadplayer$sdk$ads$AdType = iArr2;
            try {
                iArr2[AdType.Interstitial.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kpadplayer$sdk$ads$AdType[AdType.Rewarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kpadplayer$sdk$ads$AdType[AdType.Banner.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum AdState {
        AD_PLAYING,
        AD_STOPED
    }

    public interface BannerInvokeUrlInterface {
        void onResponse(String str);
    }

    public interface BannerLoadJSInterface {
        void onError(KPError kPError);

        void onSuccess();
    }

    public interface BannerShowJSInterface {
        void onError(int i10, String str);

        void onImpression();

        void onSuccess();
    }

    public interface BidManagerCallback {
        void onBidResponse(String str);

        void onError(int i10, String str);

        void onFinishWebBidSession();

        void onReady();
    }

    public interface IOnInitFinishedListener {
        void onInitFinished();
    }

    public HtmlViewWrapper(Context context, APIManager aPIManager, boolean z10) {
        super(context);
        this.mWidgetType = "";
        this.mAllowClickHandling = true;
        this.mLastOverloadUrl = "";
        this.mIsShowClose = true;
        this.mAdState = AdState.AD_STOPED;
        this.mAllowJSResize = false;
        this.blockClick = false;
        this.webViewInitialized = false;
        this.isRequestingBid = false;
        this.mExecutionHandler = new Handler(Looper.getMainLooper());
        this.apiManager = aPIManager;
        try {
            initView(z10);
            this.webViewInitialized = true;
        } catch (Exception unused) {
        }
    }

    private void initHandler() {
        this.mEventHandler = new Handler(Looper.getMainLooper()) { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                HtmlViewWrapper.this.onHandleLocalUiThreadedEvents(message);
            }
        };
    }

    private void initProgressLoadingView() {
        this.mLoadingProgressView = new LoadingProgressView(getContext());
        Point screenSize = Utils.getScreenSize(getContext());
        int iMin = (int) (Math.min(screenSize.x, screenSize.y) * LOADING_PROGRESS_DEFAULT_RATIO);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iMin, iMin);
        layoutParams.addRule(13);
        addView(this.mLoadingProgressView, layoutParams);
    }

    private void initView(boolean z10) throws Exception {
        initHandler();
        initWebView(z10);
        initProgressLoadingView();
    }

    private void initWebView(boolean z10) throws Exception {
        try {
            this.mWebView = new HtmlFiveWebView(getContext());
            if (z10) {
                clearCache();
            }
            this.mWebView.setWebViewVisibilityListener(new HtmlFiveWebView.WebViewVisibilityListener() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.2
                @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlFiveWebView.WebViewVisibilityListener
                public void onWebViewBecameVisible(boolean z11) {
                    if (z11) {
                        HtmlViewWrapper.this.invokeJSfunction("javascript:focus()");
                    } else {
                        HtmlViewWrapper.this.invokeJSfunction("javascript:blur()");
                    }
                }
            });
            applyJavaScriptInterfaces();
            this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.3
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView webView, String str) {
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    HtmlViewWrapper.this.mEventHandler.sendEmptyMessage(0);
                    if (HtmlViewWrapper.this.mAllowJSResize) {
                        KPLogger.d("HtmlViewWrapper | onPageFinished | calling js.resize");
                        HtmlViewWrapper.this.mWebView.loadUrl("javascript:KidozAndroid.resize(document.body.getBoundingClientRect().width, document.body.getBoundingClientRect().height)");
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    HtmlViewWrapper.this.mEventHandler.sendEmptyMessage(1);
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i10, String str, String str2) {
                    KPLogger.d("HtmlViewWrapper | onReceivedError: " + i10 + ", description: " + str);
                    HtmlViewWrapper.this.onAdFailedToLoad(i10, str);
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    if (webView == null || !webView.equals(HtmlViewWrapper.this.mWebView)) {
                        return false;
                    }
                    Log.e(HtmlViewWrapper.TAG, "WebView called onRenderProcessGone");
                    HtmlViewWrapper.this.mHtmlWeViewListener.onErrorReceived("WebView called onRenderProcessGone");
                    HtmlViewWrapper.this.destroy();
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    return (TestUtils.isMultiEnv() || !str.startsWith("http://")) ? super.shouldInterceptRequest(webView, str) : new WebResourceResponse(null, null, null);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (HtmlViewWrapper.this.blockClick) {
                        return true;
                    }
                    if (!TestUtils.isMultiEnv() && str.startsWith("http://")) {
                        return true;
                    }
                    HtmlViewWrapper.this.mLastOverloadUrl = str;
                    KPLogger.d("HtmlViewWrapper | shouldOverrideUrlLoading | url: " + str);
                    ContentItem contentItem = HtmlViewWrapper.this.mContentItem;
                    return (contentItem == null || contentItem.getContentType() == null || HtmlViewWrapper.this.mContentItem.getContentType() != ContentType.ROVIO_ITEM) ? HtmlViewWrapper.this.handleOverrideUrlLoading(webView, str) : super.shouldOverrideUrlLoading(webView, str);
                }
            });
            addView(this.mWebView, new RelativeLayout.LayoutParams(-1, -1));
        } catch (Throwable th) {
            String str = "Failed to init WebView " + th.getMessage();
            String str2 = TAG;
            Log.e(str2, "**************************************************************");
            Log.e(str2, str);
            Log.e(str2, "**************************************************************");
            throw new Exception(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$invokeSetDeviceOrientation$0(int i10) {
        SoftReference<Context> softReference = this.mInFocusActivityContext;
        if (softReference == null || softReference.get() == null || !(this.mInFocusActivityContext.get() instanceof Activity)) {
            return;
        }
        if (i10 == 0) {
            i10 = 6;
        }
        ((Activity) this.mInFocusActivityContext.get()).setRequestedOrientation(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAdFailedToStart$2(int i10, String str) {
        this.mBannerShowJSInterface.onError(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAdImpression$3() {
        this.mBannerShowJSInterface.onImpression();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAdStarted$1() {
        this.mBannerShowJSInterface.onSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdFailedToLoad(final int i10, final String str) {
        if (this.isRequestingBid) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.23
                @Override // java.lang.Runnable
                public void run() {
                    HtmlViewWrapper.this.mHtmlWeViewListener.onBidRequestError(new KPError(i10, str));
                }
            });
            return;
        }
        if (this.mBannerLoadJSInterface != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.24
                @Override // java.lang.Runnable
                public void run() {
                    HtmlViewWrapper.this.mBannerLoadJSInterface.onError(new KPError(i10, str));
                }
            });
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        messageObtain.arg1 = i10;
        messageObtain.obj = str;
        this.mEventHandler.sendMessage(messageObtain);
    }

    private void onGetDonePlayback() {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.13
            @Override // java.lang.Runnable
            public void run() {
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface = HtmlViewWrapper.this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface != null) {
                    iOnHtmlWebViewInterface.onDonePlayBack();
                }
            }
        });
    }

    private void onGetParentalLockState(final String str) {
        if (str != null) {
            final boolean zIsParentalLockActive = ParentalLockDialog.isParentalLockActive(getContext());
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.14
                @Override // java.lang.Runnable
                public void run() {
                    HtmlViewWrapper.this.invokeJSfunction("javascript:" + str + "('" + zIsParentalLockActive + "');");
                }
            });
        }
    }

    private void setAndApplyExternalProperties(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        HtmlFiveWebView htmlFiveWebView;
        if (jSONObject != null) {
            if (jSONObject.has("webview_properties") && !jSONObject.isNull("webview_properties") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("webview_properties")) != null && (htmlFiveWebView = this.mWebView) != null) {
                htmlFiveWebView.applyProperties(jSONObjectOptJSONObject);
            }
            this.mIsShowClose = jSONObject.optBoolean("showClose", false);
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void BidResponse(String str) {
        this.isRequestingBid = false;
        this.mHtmlWeViewListener.onBidResponse(str);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void FinishBidSession() {
        this.mHtmlWeViewListener.onFinishBidSession();
    }

    @SuppressLint({"JavascriptInterface"})
    protected void applyJavaScriptInterfaces() {
        this.mWebView.addJavascriptInterface(this, JS_OBJECT_NAME);
    }

    public void clearCache() {
        HtmlFiveWebView htmlFiveWebView = this.mWebView;
        if (htmlFiveWebView != null) {
            htmlFiveWebView.clearCache(true);
            this.mWebView.clearHistory();
        }
    }

    public void clearHtmlView() {
        this.mWebView.loadUrl("");
    }

    public void confirmLoss(double d10, int i10) {
        invokeJSfunction("javascript:confirmLoss(" + d10 + "," + i10 + ");");
    }

    public void confirmWin(double d10) {
        invokeJSfunction("javascript:confirmWin(" + d10 + ");");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void destroy() {
        try {
            this.mWebView.setWebViewVisibilityListener(null);
            removeView(this.mWebView);
            this.mWebView.destroy();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void forwardToGooglePlay(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.blockClick) {
            return;
        }
        onForwardToGooglePlay(str, str2, str3, str4, str5, str6);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void getLocalParameter(String str, String str2) {
        try {
            onGetLocalParam(str, str2);
        } catch (Exception e10) {
            Log.d(TAG, "HtmlViewWrapper | onStoreLocalParameter | error: " + e10.getLocalizedMessage());
        }
    }

    @JavascriptInterface
    public String getParams() {
        return this.apiManager.getWebViewParameters(this.mWidgetType);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void getParentalLockStatus(String str) {
        try {
            onGetParentalLockState(str);
        } catch (Exception e10) {
            Log.d(TAG, "HtmlViewWrapper | onStoreLocalParameter | error: " + e10.getLocalizedMessage());
        }
    }

    public String getWidgetType() {
        return this.mWidgetType;
    }

    protected boolean handleOverrideUrlLoading(WebView webView, String str) {
        openGooglePlayStore(str);
        return true;
    }

    public void hideBanner() {
        invokeJSfunction("javascript:hideBanner();");
    }

    public void hideLoadingProgressView() {
        LoadingProgressView loadingProgressView = this.mLoadingProgressView;
        if (loadingProgressView != null) {
            loadingProgressView.stopLoadingAnimation();
        }
    }

    protected void invokeInitiateWebViewProperties(final String str) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HtmlViewWrapper.this.mWebView.applyProperties(new JSONObject(str));
                } catch (JSONException unused) {
                }
            }
        });
    }

    public void invokeJSfunction(final String str) {
        try {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.20
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HtmlFiveWebView htmlFiveWebView = HtmlViewWrapper.this.mWebView;
                        if (htmlFiveWebView != null) {
                            htmlFiveWebView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.20.1
                                @Override // android.webkit.ValueCallback
                                public void onReceiveValue(String str2) {
                                    KPLogger.d("HtmlViewWrapper invokeJSfunction (" + str + ") | evaluateJS return value = " + str2);
                                }
                            });
                        }
                    } catch (Exception unused) {
                        HtmlFiveWebView htmlFiveWebView2 = HtmlViewWrapper.this.mWebView;
                        if (htmlFiveWebView2 != null) {
                            htmlFiveWebView2.loadUrl(str);
                        }
                    }
                }
            });
        } catch (Exception e10) {
            KPLogger.d("HtmlViewWrapper | invokeJS exception: " + e10.getLocalizedMessage());
        }
    }

    protected void invokeMaximizedClick() {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.8
            @Override // java.lang.Runnable
            public void run() {
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface = HtmlViewWrapper.this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface != null) {
                    iOnHtmlWebViewInterface.onOpenMaximized();
                }
            }
        });
    }

    protected void invokeOnImpressionServed(String str, String str2, String str3, final String str4) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Integer.parseInt(str4);
                } catch (Exception e10) {
                    KPLogger.e(HtmlViewWrapper.TAG, "Error when trying to parse positionIndex: " + e10.getMessage());
                }
            }
        });
    }

    protected void invokeOnSimulateClick(final String str, final int i10) {
        if (str != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.6
                @Override // java.lang.Runnable
                public void run() {
                    ContentItem contentItem = null;
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        if (jSONArray.length() > 1) {
                            JSONArray jSONArray2 = jSONArray.getJSONArray(0);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (jSONArray2 != null && jSONArray2.length() > 0) {
                                for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                                    linkedHashMap.put(jSONArray2.getString(i11), Integer.valueOf(i11));
                                }
                            }
                            if (!linkedHashMap.isEmpty() && jSONArray.getJSONArray(1) != null) {
                                contentItem = new ContentItem(jSONArray.getJSONArray(1), linkedHashMap);
                            }
                        }
                    } catch (JSONException e10) {
                        String localizedMessage = e10.getLocalizedMessage();
                        if (!TextUtils.isEmpty(localizedMessage)) {
                            KPLogger.e(localizedMessage);
                        }
                    }
                    ContentItem contentItem2 = contentItem;
                    if (contentItem2 != null) {
                        HtmlViewWrapper htmlViewWrapper = HtmlViewWrapper.this;
                        if (htmlViewWrapper.mAllowClickHandling) {
                            htmlViewWrapper.mAllowClickHandling = false;
                            SoftReference<Context> softReference = htmlViewWrapper.mInFocusActivityContext;
                            if (softReference == null || softReference.get() == null) {
                                return;
                            }
                            Context context = HtmlViewWrapper.this.mInFocusActivityContext.get();
                            HtmlViewWrapper htmlViewWrapper2 = HtmlViewWrapper.this;
                            ContentExecutionHandler.handleContentItemClick(context, contentItem2, htmlViewWrapper2.mWidgetType, htmlViewWrapper2.mStyleId, i10, true, new ContentExecutionHandler.IOnHandleClickListener() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.6.1
                                @Override // com.kpadplayer.general.ContentExecutionHandler.IOnHandleClickListener
                                public void onRestoreClick() {
                                    HtmlViewWrapper.this.mAllowClickHandling = true;
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    protected void invokeParentalClick() {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.7
            @Override // java.lang.Runnable
            public void run() {
                HtmlViewWrapper.this.startParentalLockDialog();
            }
        });
    }

    protected void invokeSetDeviceOrientation(final int i10) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f40055a.lambda$invokeSetDeviceOrientation$0(i10);
            }
        });
    }

    public void invokeUrl(String str, BannerInvokeUrlInterface bannerInvokeUrlInterface) {
        this.mBannerInvokeUrlInterface = bannerInvokeUrlInterface;
        invokeJSfunction("javascript:" + str);
    }

    public boolean isShowClose() {
        return this.mIsShowClose;
    }

    public void loadBanner(JSONObject jSONObject, BannerLoadJSInterface bannerLoadJSInterface) {
        this.mBannerLoadJSInterface = bannerLoadJSInterface;
        invokeJSfunction("javascript:loadBanner(" + jSONObject + ");");
    }

    public void loadContent(String str, String str2) {
        invokeJSfunction("javascript:loadContent('" + str + "','" + str2 + "');");
    }

    public void loadFromRtb(String str) {
        invokeJSfunction("javascript:loadFromBid(" + str + ");");
    }

    public void loadHtml(String str) {
        HtmlFiveWebView htmlFiveWebView;
        setBlockClick(false);
        try {
            CacheWebViewFactory cacheWebViewFactory = CacheWebViewFactory.getInstance();
            if (cacheWebViewFactory.hasCache(str)) {
                HtmlFiveWebView htmlFiveWebView2 = this.mWebView;
                if (htmlFiveWebView2 != null) {
                    htmlFiveWebView2.loadDataWithBaseURL(cacheWebViewFactory.getCache(str).getWebUrl(), cacheWebViewFactory.getCache(str).getWebViewContent(), "text/html", D5.N, null);
                    return;
                }
                return;
            }
            cacheWebViewFactory.addCacheAsync(str, str, null);
            this.mLastOverloadUrl = "";
            this.mHtmlPageUrl = str;
            if ((!TestUtils.isMultiEnv() && str.startsWith("http://")) || this.mHtmlPageUrl == null || (htmlFiveWebView = this.mWebView) == null) {
                return;
            }
            htmlFiveWebView.loadUrl(str);
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void notifyAdFailedToLoad(int i10, String str) {
        onAdFailedToLoad(i10, str);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void notifyAdFailedToStart(final int i10, final String str) {
        if (this.mBannerShowJSInterface != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40052a.lambda$notifyAdFailedToStart$2(i10, str);
                }
            });
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.arg1 = i10;
        messageObtain.obj = str;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void notifyAdImpression() {
        if (this.mBannerShowJSInterface != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40051a.lambda$notifyAdImpression$3();
                }
            });
        } else {
            this.mEventHandler.sendEmptyMessage(13);
        }
    }

    @JavascriptInterface
    public void notifyAdLoaded(boolean z10) {
        if (this.mBannerLoadJSInterface != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.19
                @Override // java.lang.Runnable
                public void run() {
                    HtmlViewWrapper.this.mBannerLoadJSInterface.onSuccess();
                }
            });
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.arg1 = z10 ? 1 : 0;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void notifyAdStarted() {
        if (this.mBannerShowJSInterface != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40050a.lambda$notifyAdStarted$1();
                }
            });
        } else {
            this.mEventHandler.sendEmptyMessage(11);
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onAdStateChanged(int i10) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        messageObtain.arg1 = i10;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onDone() {
        try {
            onGetDonePlayback();
        } catch (Exception e10) {
            Log.d(TAG, "HtmlViewWrapper | onStoreLocalParameter | error: " + e10.getLocalizedMessage());
        }
    }

    protected void onForwardToGooglePlay(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        if (!TestUtils.isMultiEnv() && str3.startsWith("http://")) {
            return;
        }
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.15
            @Override // java.lang.Runnable
            public void run() {
                int i10;
                try {
                    i10 = Integer.parseInt(str6);
                } catch (Exception e10) {
                    KPLogger.e(HtmlViewWrapper.TAG, "Error when trying to parse item index: " + e10.getMessage());
                    i10 = 0;
                }
                int i11 = i10;
                ContentItem contentItem = new ContentItem();
                contentItem.setId(str2);
                contentItem.setName("");
                contentItem.setData(str3);
                contentItem.setContentType(ContentType.PROMOTED_PLAY_APPLICATION);
                contentItem.setAdvertiserID(str);
                contentItem.setIsPromoted(true);
                SoftReference<Context> softReference = HtmlViewWrapper.this.mInFocusActivityContext;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                ContentExecutionHandler.handleContentItemClick(HtmlViewWrapper.this.mInFocusActivityContext.get(), contentItem, str4, str5, i11, false, null);
            }
        });
    }

    protected void onGetLocalParam(final String str, final String str2) {
        final String strLoadData = SdkCookieManager.loadData(getContext(), this.mWidgetType, this.mHtmlPageUrl, str2);
        if (str == null) {
            str = "ReturnedValue";
        }
        this.mEventHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.12
            @Override // java.lang.Runnable
            public void run() {
                HtmlViewWrapper.this.invokeJSfunction("javascript:" + str + "('" + str2 + "','" + strLoadData + "'  );");
            }
        });
    }

    protected void onHandleLocalUiThreadedEvents(Message message) {
        switch (message.what) {
            case 0:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface != null) {
                    iOnHtmlWebViewInterface.onHtmlFinishedLoading();
                }
                IOnInitFinishedListener iOnInitFinishedListener = this.mSdkInitListener;
                if (iOnInitFinishedListener != null) {
                    iOnInitFinishedListener.onInitFinished();
                    this.mSdkInitListener = null;
                }
                break;
            case 1:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface2 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface2 != null) {
                    iOnHtmlWebViewInterface2.onHtmlStartLoading();
                }
                break;
            case 2:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface3 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface3 != null) {
                    iOnHtmlWebViewInterface3.onViewReady();
                }
                break;
            case 3:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface4 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface4 != null) {
                    iOnHtmlWebViewInterface4.onClose();
                }
                clearCache();
                break;
            case 5:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface5 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface5 != null) {
                    iOnHtmlWebViewInterface5.onAdLoaded(message.arg1 == 1);
                }
                break;
            case 6:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface6 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface6 != null) {
                    iOnHtmlWebViewInterface6.onRewarded();
                }
                break;
            case 8:
                try {
                    this.mAdState = AdState.values()[message.arg1];
                    break;
                } catch (Exception unused) {
                }
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface7 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface7 != null) {
                    iOnHtmlWebViewInterface7.onAdStateChanged(this.mAdState);
                }
                break;
            case 9:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface8 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface8 != null) {
                    iOnHtmlWebViewInterface8.onAdFailedToLoad(new KPError(message.arg1, (String) message.obj));
                }
                break;
            case 10:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface9 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface9 != null) {
                    iOnHtmlWebViewInterface9.onViewReady2();
                }
                break;
            case 11:
                this.mHtmlWeViewListener.onAdStarted();
                break;
            case 12:
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface10 = this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface10 != null) {
                    iOnHtmlWebViewInterface10.onAdFailedToStart(message.arg1, (String) message.obj);
                }
                clearCache();
                break;
            case 13:
                this.mHtmlWeViewListener.onAdImpression();
                break;
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onInitWebViewWithProperties(String str) {
        try {
            invokeInitiateWebViewProperties(str);
        } catch (Exception e10) {
            if (TextUtils.isEmpty(e10.getLocalizedMessage())) {
                return;
            }
            KPLogger.e("onInitWebViewWithProperties error: " + e10.getLocalizedMessage());
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onInvokeCloseClick() {
        this.mEventHandler.sendEmptyMessage(3);
    }

    protected void onInvokeConversionServed(String str, String str2, String str3, final String str4, final String str5, final String str6) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Integer.parseInt(str4);
                } catch (Exception e10) {
                    KPLogger.e(HtmlViewWrapper.TAG, "Error when trying to parse positionIndex: " + e10.getMessage());
                }
                try {
                    Integer.parseInt(str5);
                } catch (Exception e11) {
                    KPLogger.e(HtmlViewWrapper.TAG, "Error when trying to parse rewardKey: " + e11.getMessage());
                }
                try {
                    Integer.parseInt(str6);
                } catch (Exception e12) {
                    KPLogger.e(HtmlViewWrapper.TAG, "Error when trying to parse rewardValue: " + e12.getMessage());
                }
            }
        });
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onInvokeMaximize() {
        invokeMaximizedClick();
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onInvokeParentalClick() {
        invokeParentalClick();
    }

    protected void onInvokeSendEvent(final String str, final String str2, final String str3, final String str4, final String str5) {
        if (str2 == null || str3 == null) {
            return;
        }
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.16
            @Override // java.lang.Runnable
            public void run() {
                KPLogger.d("RONY", "type = " + str);
                KPLogger.d("RONY", "category = " + str2);
                KPLogger.d("RONY", "action = " + str3);
                KPLogger.d("RONY", "label = " + str4);
                KPLogger.d("RONY", "jsonData = " + str5);
                KPLogger.d("RONY", "mStyleId = " + HtmlViewWrapper.this.mStyleId);
                KPLogger.d("RONY", "mWidgetType = " + HtmlViewWrapper.this.mWidgetType);
            }
        });
    }

    @JavascriptInterface
    public void onInvokeUrlResponse(String str) {
        BannerInvokeUrlInterface bannerInvokeUrlInterface = this.mBannerInvokeUrlInterface;
        if (bannerInvokeUrlInterface != null) {
            bannerInvokeUrlInterface.onResponse(str);
        }
    }

    protected void onRequestStoreLocalParam(final String str, final String str2, final String str3) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.11
            @Override // java.lang.Runnable
            public void run() {
                Context context = HtmlViewWrapper.this.getContext();
                HtmlViewWrapper htmlViewWrapper = HtmlViewWrapper.this;
                SdkCookieManager.saveData(context, htmlViewWrapper.mWidgetType, htmlViewWrapper.mHtmlPageUrl, str, str2, StorageLife.valueOf(str3));
            }
        });
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onRewarded() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onRewardedVideoStarted() {
        Message.obtain().what = 7;
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onSendConversionEvent(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            onInvokeConversionServed(str, str2, str3, str4, str5, str6);
        } catch (Exception e10) {
            Log.d(TAG, "HtmlViewWrapper | onStoreLocalParameter | error: " + e10.getLocalizedMessage());
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onSendImpressionEvent(String str, String str2, String str3, String str4) {
        try {
            invokeOnImpressionServed(str, str2, str3, str4);
        } catch (Exception e10) {
            if (TextUtils.isEmpty(e10.getLocalizedMessage())) {
                return;
            }
            KPLogger.e("onSendImpressionEvent: " + e10.getLocalizedMessage());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int iMin = (int) (Math.min(i10, i11) * LOADING_PROGRESS_DEFAULT_RATIO);
        LoadingProgressView loadingProgressView = this.mLoadingProgressView;
        if (loadingProgressView != null) {
            loadingProgressView.getLayoutParams().height = iMin;
            this.mLoadingProgressView.getLayoutParams().width = iMin;
            this.mLoadingProgressView.setCircleWidthRelativeToSize(iMin);
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onStoreLocalParameter(String str, String str2, String str3) {
        try {
            onRequestStoreLocalParam(str, str2, str3);
        } catch (Exception e10) {
            Log.d(TAG, "HtmlViewWrapper | onStoreLocalParameter | error: " + e10.getLocalizedMessage());
        }
    }

    protected void onToggleLoadingState(final boolean z10) {
        if (this.mLoadingProgressView != null) {
            this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.17
                @Override // java.lang.Runnable
                public void run() {
                    if (z10) {
                        HtmlViewWrapper.this.mLoadingProgressView.startLoadingAnimation();
                    } else {
                        HtmlViewWrapper.this.mLoadingProgressView.stopLoadingAnimation();
                    }
                }
            });
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onViewReady() {
        this.mEventHandler.sendEmptyMessage(2);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void onViewReady2() {
        this.mEventHandler.sendEmptyMessage(10);
    }

    protected void openGooglePlayInBackground(String str) {
        Context context = this.mInFocusActivityContext.get();
        if (context == null) {
            context = getContext();
        }
        ContentItem contentItem = new ContentItem();
        contentItem.setContentType(ContentType.PROMOTED_PLAY_APPLICATION);
        contentItem.setData(str);
        contentItem.setId(this.mContentItem.getId());
        ContentExecutionHandler.handleContentItemClick(context, contentItem, this.mWidgetType, this.mStyleId, 0, false, null);
    }

    protected void openGooglePlayInForground(final String str) {
        final Context context = this.mInFocusActivityContext.get();
        if (context == null) {
            context = getContext();
        }
        ContentExecutionHandler.checkForParentalLock(context, new ContentExecutionHandler.IOnParentalLockStatusListener() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.4
            @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
            public void onLockActive(boolean z10) {
                if (z10) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    if (context != null) {
                        intent.addFlags(268435456);
                        context.startActivity(intent);
                    }
                }
            }

            @Override // com.kpadplayer.general.ContentExecutionHandler.IOnParentalLockStatusListener
            public void onLockNotActive() {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                if (context != null) {
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                }
            }
        });
    }

    protected void openGooglePlayStore(String str) {
        try {
            ContentItem contentItem = this.mContentItem;
            if (contentItem == null || contentItem.getContentType() == null) {
                openGooglePlayInForground(str);
            } else {
                int i10 = AnonymousClass25.$SwitchMap$com$kpadplayer$general$enums$ContentType[this.mContentItem.getContentType().ordinal()];
                if (i10 == 1) {
                    openGooglePlayInBackground(str);
                } else if (i10 == 2 && this.mContentItem.getJSONitem() != null) {
                    try {
                        if (this.mContentItem.getJSONitem().getJSONObject(11).optBoolean("cpi_play", false)) {
                            openGooglePlayInBackground(str);
                        } else {
                            openGooglePlayInForground(str);
                        }
                    } catch (Exception unused) {
                        openGooglePlayInForground(str);
                    }
                } else {
                    openGooglePlayInForground(str);
                }
            }
        } catch (Exception e10) {
            KPLogger.e(TAG, "Error when trying to open google start for promoted app: \n" + e10.getMessage());
        }
    }

    public void pauseVastAd() {
        invokeJSfunction("javascript:pauseVastAd();");
    }

    public void pauseWebView() {
        HtmlFiveWebView htmlFiveWebView = this.mWebView;
        if (htmlFiveWebView != null) {
            htmlFiveWebView.onPause();
        }
    }

    public void reloadHtml() {
        loadHtml(this.mHtmlPageUrl);
    }

    public void requestBid(AdType adType) {
        this.isRequestingBid = true;
        int i10 = AnonymousClass25.$SwitchMap$com$kpadplayer$sdk$ads$AdType[adType.ordinal()];
        if (i10 == 1) {
            invokeJSfunction("javascript:sendInterstitialBidRequest();");
        } else if (i10 == 2) {
            invokeJSfunction("javascript:sendRewardedBidRequest();");
        } else {
            if (i10 != 3) {
                return;
            }
            invokeJSfunction("javascript:sendBannerBidRequest();");
        }
    }

    public void requestFocusOff() {
        invokeJSfunction("javascript:toonsWebApi.appBackground()");
        if (this.mContentItem != null) {
            invokeJSfunction("javascript:kidozOnFocusOff('" + this.mContentItem.getId() + "');");
        }
    }

    public void requestFocusOn(boolean z10) {
        invokeJSfunction("javascript:toonsWebApi.appForeground()");
        ContentItem contentItem = this.mContentItem;
        if (contentItem != null) {
            JSONArray jSONitem = contentItem.getJSONitem();
            try {
                jSONitem.put(1, jSONitem.getString(1).replace("\"", ""));
            } catch (Exception unused) {
            }
            invokeJSfunction("javascript:kidozOnFocusOn('" + this.mContentItem.getId() + "','" + jSONitem.toString() + "','" + z10 + "','" + this.mWidgetType + "','" + this.mContentItem.getRealViewIndex() + "');");
        }
    }

    public void requestMaximize() {
        invokeJSfunction("javascript:kidozOnMaximize();");
    }

    public void requestMinimize() {
        invokeJSfunction("javascript:kidozOnMinimize();");
    }

    public void requestVastAds(int i10) {
        invokeJSfunction("javascript:requestAds('" + i10 + "');");
    }

    public void requestWidgetClose(String str) {
        if (str != null) {
            invokeJSfunction("javascript:kidozOnWidgetClose('" + str + "');");
        }
    }

    @JavascriptInterface
    public void resize(final float f10, final float f11) {
        this.mExecutionHandler.post(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.22
            @Override // java.lang.Runnable
            public void run() {
                KPLogger.d("HtmlViewWrapper", "resize: w= " + f10 + ", h= " + f11);
                if (f10 != 0.0f && f11 != 0.0f) {
                    ViewGroup.LayoutParams layoutParams = HtmlViewWrapper.this.getLayoutParams();
                    layoutParams.width = (int) ScreenUtils.convertDpToPixel(f10);
                    layoutParams.height = (int) ScreenUtils.convertDpToPixel(f11);
                    HtmlViewWrapper.this.setLayoutParams(layoutParams);
                    HtmlViewWrapper.this.postInvalidate();
                    return;
                }
                String str = "JS called resize with width = " + f10 + ", height = " + f11;
                HtmlViewWrapper.this.mHtmlWeViewListener.onErrorReceived(str);
                KPLogger.e(HtmlViewWrapper.TAG, str);
            }
        });
    }

    public void resumeVastAd() {
        invokeJSfunction("javascript:resumeVastAd();");
    }

    public void resumeWebView() {
        HtmlFiveWebView htmlFiveWebView = this.mWebView;
        if (htmlFiveWebView != null) {
            htmlFiveWebView.onResume();
        }
    }

    public void setAllowJSResize(boolean z10) {
        this.mAllowJSResize = z10;
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void setBlockClick(boolean z10) {
        this.blockClick = z10;
    }

    public void setData(ContentItem contentItem) {
        this.mContentItem = contentItem;
        this.mHtmlPageUrl = contentItem.getData();
        setAndApplyExternalProperties(contentItem.getExtraParameters());
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void setDeviceOrientation(int i10) {
        invokeSetDeviceOrientation(i10);
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void setForceGdpr(int i10) {
        ConsentUtil.setForceGdprApplies(getContext(), i10);
    }

    public void setHtmlWebViewListener(IOnHtmlWebViewInterface iOnHtmlWebViewInterface) {
        this.mHtmlWeViewListener = iOnHtmlWebViewInterface;
    }

    public void setInFocusActivityContext(Context context) {
        if (context != null) {
            try {
                if (context instanceof Activity) {
                    this.mPreviousOrientation = ((Activity) context).getRequestedOrientation();
                    this.mInFocusActivityContext = new SoftReference<>(context);
                }
            } catch (Exception e10) {
                Log.d(TAG, "setInFocusActivityContext | exception: " + e10.getLocalizedMessage());
            }
        }
    }

    protected void setParentalLockState(boolean z10) {
        invokeJSfunction("javascript:kidozOnParentalLockStateChanged('" + z10 + "');");
    }

    public void setSdkInitListener(IOnInitFinishedListener iOnInitFinishedListener) {
        this.mSdkInitListener = iOnInitFinishedListener;
    }

    public void setStyleID(String str) {
        this.mStyleId = str;
    }

    public void setWidgetType(String str) {
        this.mWidgetType = str;
    }

    public void showBanner(BannerShowJSInterface bannerShowJSInterface) {
        this.mBannerShowJSInterface = bannerShowJSInterface;
        invokeJSfunction("javascript:showBanner();");
    }

    public void showLoadingProgressView() {
        LoadingProgressView loadingProgressView = this.mLoadingProgressView;
        if (loadingProgressView != null) {
            loadingProgressView.startLoadingAnimation();
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void simulateClick(String str, int i10) {
        try {
            invokeOnSimulateClick(str, i10);
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            if (TextUtils.isEmpty(localizedMessage)) {
                return;
            }
            KPLogger.e(localizedMessage);
        }
    }

    public void startAd() {
        invokeJSfunction("javascript:startAd();");
    }

    protected void startParentalLockDialog() {
        SoftReference<Context> softReference = this.mInFocusActivityContext;
        if (softReference == null || softReference.get() == null) {
            return;
        }
        ParentalLockDialog.startParentalDialog(this.mInFocusActivityContext.get(), false, 0.5f, 0.5f, new ParentalLockDialog.IOnParentalDialogListener() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.18
            @Override // com.kpadplayer.general.parentalLock.ParentalLockDialog.IOnParentalDialogListener
            public void onCloseDialog() {
                HtmlViewWrapper.this.updateLockIcon();
            }

            @Override // com.kpadplayer.general.parentalLock.ParentalLockDialog.IOnParentalDialogListener
            public void onInputPass(boolean z10) {
                HtmlViewWrapper.this.updateLockIcon();
            }
        });
        updateLockIcon();
    }

    public void startVastAd() {
        invokeJSfunction("javascript:startVastAd();");
    }

    public void stopAd() {
        invokeJSfunction("javascript:stopAd();");
    }

    public void stopAndReleaseWebView() {
        HtmlFiveWebView htmlFiveWebView = this.mWebView;
        if (htmlFiveWebView != null) {
            htmlFiveWebView.stopAndReleaseWebView();
        }
    }

    public void stopVastAd() {
        invokeJSfunction("javascript:stopVastAd();");
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void toggleLoadingState(String str) {
        try {
            onToggleLoadingState(Boolean.parseBoolean(str));
        } catch (Exception e10) {
            KPLogger.e(TAG, "Error when trying to parse isLoading parameter: " + e10.getMessage());
        }
    }

    @Override // com.kpadplayer.sdk.ads.internal.html_view.HtmlJavaScriptInterafce
    @JavascriptInterface
    public void toggleWidgetState(final boolean z10) {
        this.mEventHandler.postDelayed(new Runnable() { // from class: com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper.21
            @Override // java.lang.Runnable
            public void run() {
                IOnHtmlWebViewInterface iOnHtmlWebViewInterface = HtmlViewWrapper.this.mHtmlWeViewListener;
                if (iOnHtmlWebViewInterface != null) {
                    iOnHtmlWebViewInterface.toggleWidgetState(z10);
                }
            }
        }, 0L);
    }

    protected void updateLockIcon() {
        try {
            if (ParentalLockDialog.isParentalLockActive(getContext())) {
                setParentalLockState(true);
            } else {
                setParentalLockState(false);
            }
        } catch (Exception e10) {
            KPLogger.e(TAG, "Error when trying to load parental lock image: " + e10.getMessage());
        }
    }

    public void loadBanner(String str, BannerLoadJSInterface bannerLoadJSInterface) {
        this.mBannerLoadJSInterface = bannerLoadJSInterface;
        loadFromRtb(str);
    }
}

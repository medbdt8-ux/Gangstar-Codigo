package com.kpadplayer.sdk.ads.fullscreen.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.kpadplayer.general.EventMessage;
import com.kpadplayer.general.WidgetType;
import com.kpadplayer.general.assets_handling.StyleParser;
import com.kpadplayer.general.database.ServerConfigStorage;
import com.kpadplayer.general.enums.HtmlType;
import com.kpadplayer.general.structure.ContentData;
import com.kpadplayer.general.structure.ContentItem;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.PropertiesObj;
import com.kpadplayer.general.utils.SdkCookieManager;
import com.kpadplayer.general.utils.StorageLife;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager;
import com.kpadplayer.sdk.ads.fullscreen.KPAdPlayerActivity;
import com.kpadplayer.sdk.ads.fullscreen.internal.ContentLogicLoader;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlManager;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper;
import com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface;
import com.kpadplayer.sdk.ads.internal.uniqueplacement.UniqueInterstitialListener;
import com.kpadplayer.sdk.ads.internal.uniqueplacement.UniquePlacementHelper;
import com.kpadplayer.sdk.omid.OMService;
import com.kpadplayer.sdk.omid.OMSessionAdapter;
import com.kpadplayer.sdk.server.APIManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import rd.c;

/* JADX INFO: loaded from: classes7.dex */
public class IntrstWrapper {
    protected static final int REQUEST_FILTER_TIMEOUT = 5000;
    protected static IntrstWrapper mInstance;
    private final APIManager apiManager;
    private LastError error;
    protected Activity mActivity;
    protected boolean mBackButtonDisabled;
    protected ContentData mContentData;
    protected ContentLogicLoader mContentLogicLoader;
    private int mCurrentIndex;
    protected InnerHelperInterface mInnerHelperInterface;
    private final String mInstanceId;
    protected Lock mLaunchLock;
    protected JSONObject mProperties;
    private final String mRtbResponse;
    private UniquePlacementHelper mUniquePlacementHelper;
    private VIEW_STATE mViewState;
    private OMSessionAdapter omSessionAdapter;
    private final OMService omidService;
    private String uniquePlacementId;
    protected HtmlViewWrapper webView;
    private ArrayList<ContentItem> mContentList = new ArrayList<>();
    protected String mStyleId = "10";
    protected boolean mIsInitializationFinished = false;
    protected AdType mAdRequestType = AdType.Interstitial;
    private boolean mIsLocal = false;
    private int MAX_TIME_TO_BLOCK = 30;
    private long lastTryRequestTimeStamp = 0;
    private long requestTryNum = 0;

    /* JADX INFO: renamed from: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$general$enums$HtmlType;
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$sdk$ads$fullscreen$internal$IntrstWrapper$LastError;

        static {
            int[] iArr = new int[HtmlType.values().length];
            $SwitchMap$com$kpadplayer$general$enums$HtmlType = iArr;
            try {
                iArr[HtmlType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$HtmlType[HtmlType.VAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$HtmlType[HtmlType.MRAID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$HtmlType[HtmlType.DOUBLE_CLICK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$HtmlType[HtmlType.SUPER_AWESOME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$enums$HtmlType[HtmlType.JAVASCRIPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[LastError.values().length];
            $SwitchMap$com$kpadplayer$sdk$ads$fullscreen$internal$IntrstWrapper$LastError = iArr2;
            try {
                iArr2[LastError.LOAD_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$kpadplayer$sdk$ads$fullscreen$internal$IntrstWrapper$LastError[LastError.NO_OFFERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface InnerHelperInterface {
        void onAdClose();

        void onAdOpen();
    }

    private enum LastError {
        LOAD_FAILED,
        NO_OFFERS
    }

    public enum VIEW_STATE {
        CLOSED,
        LOADING,
        LOADED,
        SHOW,
        SHOWING
    }

    public IntrstWrapper(Activity activity, String str, String str2, APIManager aPIManager, OMService oMService) {
        this.mActivity = activity;
        this.mInstanceId = str;
        this.mRtbResponse = str2;
        this.apiManager = aPIManager;
        this.omidService = oMService;
        UniquePlacementHelper uniquePlacementHelper = new UniquePlacementHelper();
        this.mUniquePlacementHelper = uniquePlacementHelper;
        this.uniquePlacementId = uniquePlacementHelper.getUniqueId();
        this.mUniquePlacementHelper.setInternalInterstitialListener(new UniqueInterstitialListener() { // from class: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.2
            @Override // com.kpadplayer.sdk.ads.internal.uniqueplacement.UniqueInterstitialListener
            public void onInterstitialClose() {
                IntrstWrapper.this.safeFinishOMSession();
                IntrstWrapper.this.setStateClosed();
                InnerHelperInterface innerHelperInterface = IntrstWrapper.this.mInnerHelperInterface;
                if (innerHelperInterface != null) {
                    innerHelperInterface.onAdClose();
                }
            }
        });
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mLaunchLock = new ReentrantLock();
        this.mInnerHelperInterface = new InnerHelperInterface() { // from class: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.3
            @Override // com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.InnerHelperInterface
            public void onAdClose() {
                IntrstWrapper intrstWrapper = IntrstWrapper.this;
                AdType adType = intrstWrapper.mAdRequestType;
                if (adType == null || adType != AdType.Rewarded) {
                    SdkCookieManager.resetStorage(intrstWrapper.mActivity, WidgetType.WIDGET_TYPE_INTERSTITIAL.getStringValue(), StorageLife.WIDGET);
                } else {
                    SdkCookieManager.resetStorage(intrstWrapper.mActivity, WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED.getStringValue(), StorageLife.WIDGET);
                }
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.InnerHelperInterface
            public void onAdOpen() {
                if (IntrstWrapper.this.mIsLocal) {
                    return;
                }
                IntrstWrapper.this.sendEventToEventBus(EventMessage.MessageType.ON_AD_SHOWN);
            }
        };
        this.mContentLogicLoader = new ContentLogicLoader(aPIManager, new ContentLogicLoader.IOnContentDataReadyCallback() { // from class: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.4
            @Override // com.kpadplayer.sdk.ads.fullscreen.internal.ContentLogicLoader.IOnContentDataReadyCallback
            public void onDataReady(ContentData contentData) {
                IntrstWrapper intrstWrapper = IntrstWrapper.this;
                intrstWrapper.mContentData = contentData;
                intrstWrapper.mContentList = new ArrayList();
                IntrstWrapper.this.mContentList.addAll(contentData.getContentDataItems());
                if (IntrstWrapper.this.mContentList.size() > 0) {
                    IntrstWrapper.this.mCurrentIndex = 0;
                    String urlFromContent = IntrstWrapper.this.getUrlFromContent((ContentItem) IntrstWrapper.this.mContentList.get(IntrstWrapper.this.mCurrentIndex));
                    PropertiesObj propertiesObjLoadAppProperties = ServerConfigStorage.getInstance().loadAppProperties();
                    if (urlFromContent == null && propertiesObjLoadAppProperties != null) {
                        urlFromContent = propertiesObjLoadAppProperties.getInterstitialHtmlLink();
                    }
                    if (urlFromContent == null || IntrstWrapper.this.prepareWebViewWithLink(urlFromContent)) {
                        return;
                    }
                    IntrstWrapper.this.onLoadFailed(new KPError(KPError.Type.loadFailedWebViewInit));
                }
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.internal.ContentLogicLoader.IOnContentDataReadyCallback
            public void onLoadContentFailed(KPError kPError) {
                IntrstWrapper.this.setNegativeResponse(LastError.LOAD_FAILED);
                IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.LOAD_FAILED, kPError);
                IntrstWrapper.this.setStateClosed();
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.internal.ContentLogicLoader.IOnContentDataReadyCallback
            public void onNoContentOffers() {
                IntrstWrapper.this.setNegativeResponse(LastError.NO_OFFERS);
                IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.NO_OFFERS, new KPError(KPError.Type.noOffer));
                IntrstWrapper.this.setStateClosed();
            }
        });
    }

    private synchronized boolean canBlockCall() {
        int maxThrottleTime = getMaxThrottleTime();
        this.MAX_TIME_TO_BLOCK = maxThrottleTime;
        if (maxThrottleTime <= 0) {
            return false;
        }
        try {
        } catch (Exception e10) {
            this.requestTryNum = 0L;
            this.lastTryRequestTimeStamp = 0L;
            KPLogger.w(e10.toString());
        }
        if (this.requestTryNum != 0 && this.lastTryRequestTimeStamp != 0) {
            long timeStamp = getTimeStamp() - this.lastTryRequestTimeStamp;
            long jPow = (long) Math.pow(2.0d, this.requestTryNum);
            int i10 = this.MAX_TIME_TO_BLOCK;
            if (jPow > i10) {
                jPow = i10;
            }
            if (timeStamp < jPow) {
                sendErrorResponse(this.error);
                return true;
            }
            return false;
        }
        KPLogger.w("not blocking waterfall");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFullScreenAd(boolean z10) {
        safeFinishOMSession();
        setStateClosed();
        sendEventToEventBus(EventMessage.MessageType.CLOSE_FULL_SCREEN_AD, z10);
    }

    private int getMaxThrottleTime() {
        PropertiesObj propertiesObjLoadAppProperties;
        if (this.mActivity == null || (propertiesObjLoadAppProperties = ServerConfigStorage.getInstance().loadAppProperties()) == null) {
            return 30;
        }
        return propertiesObjLoadAppProperties.getMaxThrottleTime();
    }

    private long getTimeStamp() {
        return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUrlFromContent(ContentItem contentItem) {
        String hTMLUrl = null;
        try {
            PropertiesObj propertiesObjLoadAppProperties = ServerConfigStorage.getInstance().loadAppProperties();
            hTMLUrl = contentItem.getHTMLUrl();
            if (hTMLUrl == null && propertiesObjLoadAppProperties != null) {
                int i10 = AnonymousClass6.$SwitchMap$com$kpadplayer$general$enums$HtmlType[contentItem.getHtmlType().ordinal()];
                if (i10 == 2) {
                    hTMLUrl = propertiesObjLoadAppProperties.getInterstitialDefaultLinkForType("vast");
                } else if (i10 == 3) {
                    hTMLUrl = propertiesObjLoadAppProperties.getInterstitialDefaultLinkForType(CampaignEx.JSON_KEY_MRAID);
                } else if (i10 == 4) {
                    hTMLUrl = propertiesObjLoadAppProperties.getInterstitialDefaultLinkForType("double_click");
                } else if (i10 == 5) {
                    hTMLUrl = propertiesObjLoadAppProperties.getInterstitialDefaultLinkForType("super_awesome");
                } else if (i10 == 6) {
                    hTMLUrl = propertiesObjLoadAppProperties.getInterstitialDefaultLinkForType("javascript");
                }
            }
        } catch (Exception unused) {
        }
        return hTMLUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasAnotherInterstitial() {
        return this.mCurrentIndex < this.mContentList.size() - 1;
    }

    private boolean isStateClosed() {
        return this.mViewState == VIEW_STATE.CLOSED;
    }

    private boolean isStateLoaded() {
        if (this.mViewState == VIEW_STATE.LOADED) {
            KPLogger.w("FullScreenAdManager", "isStateLoaded = true");
            return true;
        }
        KPLogger.w("FullScreenAdManager", "isStateLoaded = false");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStateLoading() {
        if (this.mViewState == VIEW_STATE.LOADING) {
            KPLogger.w("FullScreenAdManager", "isStateLoading = true");
            return true;
        }
        KPLogger.w("FullScreenAdManager", "isStateLoading = false");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStateShow() {
        return this.mViewState == VIEW_STATE.SHOW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStateShowing() {
        return this.mViewState == VIEW_STATE.SHOWING;
    }

    private synchronized void loadFromRtbResponse() {
        if (!prepareWebViewWithLink(ServerConfigStorage.getInstance().loadAppProperties().getRtbPlayerHtmlLink())) {
            onLoadFailed(new KPError(KPError.Type.loadFailedWebViewInit));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNextInterstitial() {
        int i10 = this.mCurrentIndex + 1;
        this.mCurrentIndex = i10;
        String urlFromContent = getUrlFromContent(this.mContentList.get(i10));
        PropertiesObj propertiesObjLoadAppProperties = ServerConfigStorage.getInstance().loadAppProperties();
        if (urlFromContent == null && propertiesObjLoadAppProperties != null) {
            urlFromContent = propertiesObjLoadAppProperties.getInterstitialHtmlLink();
        }
        if (urlFromContent == null || prepareWebViewWithLink(urlFromContent)) {
            return;
        }
        onLoadFailed(new KPError(KPError.Type.loadFailedWebViewInit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadFailed(KPError kPError) {
        setNegativeResponse(LastError.LOAD_FAILED);
        sendEventToEventBusWithError(EventMessage.MessageType.LOAD_FAILED, kPError);
        setStateClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onShowFailed(KPError kPError) {
        sendEventToEventBusWithError(EventMessage.MessageType.ON_AD_FAILED_TO_SHOW, kPError);
        closeFullScreenAd(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean prepareWebViewWithLink(String str) {
        try {
            HtmlViewWrapper htmlViewWrapper = this.webView;
            if (htmlViewWrapper == null || !htmlViewWrapper.webViewInitialized) {
                generateHtmlView();
                this.webView.setHtmlWebViewListener(new IOnHtmlWebViewInterface() { // from class: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.5
                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onAdFailedToLoad(KPError kPError) {
                        IntrstWrapper.this.safeFinishOMSession();
                        if (IntrstWrapper.this.hasAnotherInterstitial()) {
                            IntrstWrapper.this.loadNextInterstitial();
                        } else if (!IntrstWrapper.this.mIsLocal) {
                            IntrstWrapper.this.onLoadFailed(kPError);
                        }
                        IntrstWrapper intrstWrapper = IntrstWrapper.this;
                        AdType adType = intrstWrapper.mAdRequestType;
                        if (adType == null || adType != AdType.Rewarded) {
                            intrstWrapper.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL.getStringValue());
                        } else {
                            intrstWrapper.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED.getStringValue());
                        }
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onAdFailedToStart(int i10, String str2) {
                        IntrstWrapper.this.onShowFailed(new KPError(i10, str2));
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onAdImpression() {
                        IntrstWrapper.this.sendEventToEventBus(EventMessage.MessageType.ON_AD_IMPRESSION);
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onAdLoaded(boolean z10) {
                        IntrstWrapper intrstWrapper = IntrstWrapper.this;
                        intrstWrapper.mBackButtonDisabled = z10;
                        intrstWrapper.setStateLoaded();
                        if (IntrstWrapper.this.mIsLocal) {
                            IntrstWrapper.this.show();
                        } else {
                            IntrstWrapper.this.setPositiveResponse();
                            IntrstWrapper.this.sendEventToEventBus(EventMessage.MessageType.READY);
                        }
                        IntrstWrapper intrstWrapper2 = IntrstWrapper.this;
                        AdType adType = intrstWrapper2.mAdRequestType;
                        if (adType == null || adType != AdType.Rewarded) {
                            intrstWrapper2.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL.getStringValue());
                        } else {
                            intrstWrapper2.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED.getStringValue());
                        }
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onAdStarted() {
                        IntrstWrapper.this.sendEventToEventBus(EventMessage.MessageType.ON_AD_SHOWN);
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onClose() {
                        IntrstWrapper.this.closeFullScreenAd(false);
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onErrorReceived(String str2) {
                        if (IntrstWrapper.this.isStateShowing()) {
                            onClose();
                            return;
                        }
                        if (IntrstWrapper.this.isStateShow()) {
                            IntrstWrapper.this.onShowFailed(new KPError(KPError.SHOW_ERROR, str2));
                            return;
                        }
                        if (IntrstWrapper.this.isStateLoading()) {
                            IntrstWrapper.this.safeFinishOMSession();
                            IntrstWrapper.this.onLoadFailed(new KPError(KPError.LOAD_ERROR, str2));
                        } else {
                            IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.ERROR_RECEIVED, new KPError(KPError.LOAD_ERROR, str2));
                            IntrstWrapper.this.safeFinishOMSession();
                            IntrstWrapper.this.setStateClosed();
                        }
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onHtmlFinishedLoading() {
                        IntrstWrapper.this.safeStartOMSession();
                        super.onHtmlFinishedLoading();
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onRewarded() {
                        super.onRewarded();
                        IntrstWrapper.this.sendEventToEventBus(EventMessage.MessageType.REWARDED);
                    }

                    @Override // com.kpadplayer.sdk.ads.internal.html_view.IOnHtmlWebViewInterface
                    public void onViewReady() {
                        super.onViewReady();
                        if (!IntrstWrapper.this.mRtbResponse.isEmpty()) {
                            IntrstWrapper intrstWrapper = IntrstWrapper.this;
                            intrstWrapper.webView.loadFromRtb(intrstWrapper.mRtbResponse);
                        } else if (IntrstWrapper.this.mContentList.size() > IntrstWrapper.this.mCurrentIndex) {
                            ContentItem contentItem = (ContentItem) IntrstWrapper.this.mContentList.get(IntrstWrapper.this.mCurrentIndex);
                            HashMap<String, Integer> map = IntrstWrapper.this.mContentData.getmKeysMap();
                            String string = contentItem.getJSONitem().toString();
                            IntrstWrapper.this.webView.loadContent(new JSONObject(map).toString(), string);
                        }
                        IntrstWrapper.this.mIsInitializationFinished = true;
                    }
                });
            }
            AdType adType = this.mAdRequestType;
            if (adType == null || adType != AdType.Rewarded) {
                this.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL.getStringValue());
            } else {
                this.webView.setWidgetType(WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED.getStringValue());
            }
            this.webView.loadHtml(str);
        } catch (Throwable th) {
            throw th;
        }
        return this.webView.webViewInitialized;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void safeFinishOMSession() {
        KPLogger.d(FullScreenAdManager.TAG, "startOMSession");
        OMSessionAdapter oMSessionAdapter = this.omSessionAdapter;
        if (oMSessionAdapter != null) {
            oMSessionAdapter.finish();
            this.omSessionAdapter = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void safeStartOMSession() {
        KPLogger.d(FullScreenAdManager.TAG, "startOMSession");
        if (this.omSessionAdapter != null) {
            return;
        }
        OMSessionAdapter oMSessionAdapterCreateSession = this.omidService.createSession(this.webView.mWebView);
        this.omSessionAdapter = oMSessionAdapterCreateSession;
        if (oMSessionAdapterCreateSession != null) {
            oMSessionAdapterCreateSession.start();
        }
    }

    private void sendErrorResponse(final LastError lastError) {
        new Handler().postDelayed(new Runnable() { // from class: com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                LastError lastError2 = lastError;
                if (lastError2 == null) {
                    IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.LOAD_FAILED, new KPError(KPError.Type.loadFailed));
                    KPLogger.w("blocking waterfall LOAD_FAILED try = " + IntrstWrapper.this.requestTryNum);
                    return;
                }
                int i10 = AnonymousClass6.$SwitchMap$com$kpadplayer$sdk$ads$fullscreen$internal$IntrstWrapper$LastError[lastError2.ordinal()];
                if (i10 == 1) {
                    IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.LOAD_FAILED, new KPError(KPError.Type.loadFailed));
                    KPLogger.w("blocking waterfall LOAD_FAILED try = " + IntrstWrapper.this.requestTryNum);
                    return;
                }
                if (i10 != 2) {
                    return;
                }
                IntrstWrapper.this.sendEventToEventBusWithError(EventMessage.MessageType.LOAD_FAILED, new KPError(KPError.Type.noOffer));
                KPLogger.w("blocking waterfall NO_OFFERS try = " + IntrstWrapper.this.requestTryNum);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEventToEventBus(EventMessage.MessageType messageType) {
        sendEventToEventBus(messageType, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEventToEventBusWithError(EventMessage.MessageType messageType, KPError kPError) {
        EventMessage eventMessage = new EventMessage(messageType);
        eventMessage.setAdditionalParam(this.uniquePlacementId);
        eventMessage.setError(kPError);
        EventBus.getDefault().post(eventMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setNegativeResponse(LastError lastError) {
        this.requestTryNum++;
        this.lastTryRequestTimeStamp = getTimeStamp();
        this.error = lastError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setPositiveResponse() {
        this.requestTryNum = 0L;
        this.lastTryRequestTimeStamp = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateClosed() {
        KPLogger.w("FullScreenAdManager", "setStateClosed");
        this.mViewState = VIEW_STATE.CLOSED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateLoaded() {
        KPLogger.w(FullScreenAdManager.TAG, "setStateLoaded");
        this.mViewState = VIEW_STATE.LOADED;
    }

    private void setStateLoading() {
        KPLogger.w("FullScreenAdManager", "setStateLoading");
        this.mViewState = VIEW_STATE.LOADING;
    }

    private void setStateShow() {
        KPLogger.w("FullScreenAdManager", "setStateShow");
        this.mViewState = VIEW_STATE.SHOW;
    }

    private void setStateShowing() {
        KPLogger.w("FullScreenAdManager", "setStateShowing");
        this.mViewState = VIEW_STATE.SHOWING;
    }

    private void validateLayoutAndAssets() {
        JSONObject jSONObjectLoadProperties = ServerConfigStorage.getInstance().loadProperties(FullScreenAdManager.TAG);
        this.mProperties = jSONObjectLoadProperties;
        if (jSONObjectLoadProperties != null) {
            this.mStyleId = jSONObjectLoadProperties.optString(StyleParser.STYLE_ID);
        } else {
            setNegativeResponse(LastError.LOAD_FAILED);
            sendEventToEventBus(EventMessage.MessageType.LOAD_FAILED);
        }
    }

    public void destroy() {
        EventBus.getDefault().unregister(this);
        this.mUniquePlacementHelper.destroy();
        this.mUniquePlacementHelper = null;
    }

    protected void generateHtmlView() {
        this.webView = HtmlManager.initIntrstDefaultHtmlView(this.mActivity, this.uniquePlacementId, this.apiManager);
    }

    public AdType getAdType() {
        return this.mAdRequestType;
    }

    public InnerHelperInterface getHelperInterface() {
        return this.mInnerHelperInterface;
    }

    public boolean getIsLocal() {
        return this.mIsLocal;
    }

    public UniquePlacementHelper getPlacementHelper() {
        return this.mUniquePlacementHelper;
    }

    public boolean isInterstitialClosed() {
        return isStateClosed();
    }

    public boolean isInterstitialLoaded() {
        return isStateLoaded();
    }

    public boolean isInterstitialLoading() {
        return isStateLoading();
    }

    public boolean isInterstitialShowRequested() {
        return isStateShow();
    }

    public boolean isInterstitialShowing() {
        return isStateShowing();
    }

    public synchronized void load(AdType adType) {
        try {
            if (this.mViewState != null) {
                return;
            }
            if (!canBlockCall()) {
                this.mAdRequestType = adType;
                if (this.mRtbResponse.isEmpty()) {
                    if (this.mAdRequestType == AdType.Interstitial) {
                        this.mContentLogicLoader.loadWaterfall(WidgetType.WIDGET_TYPE_INTERSTITIAL.getStringValue(), this.mStyleId, "0");
                    } else {
                        this.mContentLogicLoader.loadWaterfall(WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED.getStringValue(), this.mStyleId, "1");
                    }
                    this.mCurrentIndex = 0;
                } else {
                    loadFromRtbResponse();
                }
                setStateLoading();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @c
    public void onHandleEvent(EventMessage eventMessage) {
        if (eventMessage.getMessageType() == EventMessage.MessageType.INIT_SDK) {
            validateLayoutAndAssets();
        }
    }

    protected synchronized void openView() {
        Lock lock;
        if (this.mLaunchLock.tryLock()) {
            try {
                try {
                    Intent intent = new Intent(this.mActivity, (Class<?>) KPAdPlayerActivity.class);
                    intent.putExtra(KPAdPlayerActivity.STYLE_ID_KEY, this.mStyleId);
                    intent.putExtra(KPAdPlayerActivity.UNIQUE_PLACEMENT_ID_KEY, this.uniquePlacementId);
                    intent.putExtra(KPAdPlayerActivity.DISABLE_BACK_KEY, this.mBackButtonDisabled);
                    intent.addFlags(805437440);
                    this.mActivity.startActivity(intent);
                    setStateShowing();
                    lock = this.mLaunchLock;
                } catch (Exception e10) {
                    Log.e("FullScreenAdManager", e10.getMessage());
                    setStateClosed();
                    sendEventToEventBusWithError(EventMessage.MessageType.ON_AD_FAILED_TO_SHOW, new KPError(KPError.SHOW_ERROR, "Failed to launch activity"));
                    lock = this.mLaunchLock;
                }
                lock.unlock();
            } catch (Throwable th) {
                this.mLaunchLock.unlock();
                throw th;
            }
        }
    }

    public void setAdType(AdType adType) {
        this.mAdRequestType = adType;
    }

    public void setIsLocalRequest(boolean z10) {
        this.mIsLocal = z10;
    }

    public synchronized void show() {
        try {
            if (!isStateLoaded()) {
                onShowFailed(new KPError(KPError.SHOW_ERROR, "Interstitial Ad is not loaded"));
                KPLogger.w("FullScreenAdManager", "Interstitial Ad is not loaded! Please call loadAd() first.");
            } else if (!isStateShow()) {
                setStateShow();
                openView();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void sendEventToEventBus(EventMessage.MessageType messageType, boolean z10) {
        EventMessage eventMessage = new EventMessage(messageType);
        eventMessage.setAdditionalParam(this.uniquePlacementId);
        eventMessage.setFlag(z10);
        EventBus.getDefault().post(eventMessage);
    }
}

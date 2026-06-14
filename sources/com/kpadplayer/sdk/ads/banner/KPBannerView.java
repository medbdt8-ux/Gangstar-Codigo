package com.kpadplayer.sdk.ads.banner;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.kpadplayer.general.WidgetType;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.ScreenUtils;
import com.kpadplayer.general.utils.Utils;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.internal.banner.KPBannerListener;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper;
import com.kpadplayer.sdk.rtb.KPBid;
import com.kpadplayer.sdk.server.APIManager;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class KPBannerView extends RelativeLayout {

    @NotNull
    private final String ACTIVITY_CONTEXT_REQUIRED;
    private final int BANNER_BACKGROUND_COLOR;
    private final float BANNER_RATIO;

    @NotNull
    private final String ERROR_REQUESTED_LOAD_EMPTY_URL;

    @NotNull
    private final String TAG;

    @NotNull
    private final String VIEW_HIERARCHY_MODE_WITHOUT_FLAG;

    @Nullable
    private APIManager apiManager;

    @NotNull
    private final KPBannerListener bannerListener;

    @Nullable
    private FrameLayout frameLayout;
    private boolean isViewVisible;

    @Nullable
    private KPBannerPresenter kpBannerPresenter;

    @Nullable
    private Activity mActivity;
    private boolean mAutoShow;

    @Nullable
    private Position mBannerPosition;

    @Nullable
    private BannerAdCallback mCallback;

    @Nullable
    private HtmlViewWrapper mHtmlViewWrapper;
    private boolean mLayoutWithoutShowing;

    @Nullable
    private String mRtbResponse;
    private boolean mSmartBanner;

    public enum Position {
        CENTER,
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        BOTTOM_CENTER
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Position.values().length];
            iArr[Position.CENTER.ordinal()] = 1;
            iArr[Position.TOP_CENTER.ordinal()] = 2;
            iArr[Position.BOTTOM_CENTER.ordinal()] = 3;
            iArr[Position.TOP_LEFT.ordinal()] = 4;
            iArr[Position.TOP_RIGHT.ordinal()] = 5;
            iArr[Position.BOTTOM_LEFT.ordinal()] = 6;
            iArr[Position.BOTTOM_RIGHT.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public KPBannerView(@Nullable Context context) {
        super(context);
        String simpleName = KPBannerView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "KPBannerView::class.java.simpleName");
        this.TAG = simpleName;
        this.ACTIVITY_CONTEXT_REQUIRED = "Banner | requires Activity context to show a banner.";
        this.ERROR_REQUESTED_LOAD_EMPTY_URL = "Banner | banner requested to load empty url.";
        this.VIEW_HIERARCHY_MODE_WITHOUT_FLAG = "Unable to add overlay banner. If you're trying to add this banner to your view hierarchy, please call setLayoutWithoutShowing() first.";
        this.BANNER_RATIO = 6.4f;
        this.mAutoShow = true;
        this.bannerListener = new KPBannerListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView$bannerListener$1
            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerClose() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdClosed();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerImpression() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdImpression();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerLoadFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToLoad(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerReady() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdLoaded();
                }
                this.this$0.handleAutoShow();
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToShow(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowSuccess() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdShown();
                }
            }
        };
        init(context);
    }

    private final void createBannerPresenter() {
        this.kpBannerPresenter = new KPBannerPresenter(this, this.mRtbResponse);
    }

    private final void createBannerWebView() {
        HtmlViewWrapper htmlViewWrapper = new HtmlViewWrapper(this.mActivity, this.apiManager, true);
        this.mHtmlViewWrapper = htmlViewWrapper;
        htmlViewWrapper.setInFocusActivityContext(this.mActivity);
        HtmlViewWrapper htmlViewWrapper2 = this.mHtmlViewWrapper;
        if (htmlViewWrapper2 != null) {
            htmlViewWrapper2.setAllowJSResize(false);
        }
        setHtmlViewWrapperLPs();
        HtmlViewWrapper htmlViewWrapper3 = this.mHtmlViewWrapper;
        if (htmlViewWrapper3 != null) {
            KPBannerPresenter kPBannerPresenter = this.kpBannerPresenter;
            htmlViewWrapper3.setHtmlWebViewListener(kPBannerPresenter != null ? kPBannerPresenter.getHtmlWebViewInterface() : null);
        }
        setBannerBackground();
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.kpadplayer.sdk.ads.banner.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                KPBannerView.m7736createBannerWebView$lambda2(this.f40046a, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createBannerWebView$lambda-2, reason: not valid java name */
    public static final void m7736createBannerWebView$lambda2(KPBannerView this$0, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.mSmartBanner) {
            this$0.setHtmlViewWrapperLPs();
        }
    }

    private final Point getRealBannerDimensions() {
        return new Point((int) ScreenUtils.convertDpToPixel(320.0f), (int) ScreenUtils.convertDpToPixel(50.0f));
    }

    private final Point getSmartBannerDimensions() {
        double dMax;
        int i10 = Utils.getScreenSizeTemp(this.mActivity, true).x;
        int i11 = (int) (i10 / this.BANNER_RATIO);
        int densityDpi = (int) ScreenUtils.getDensityDpi(getContext());
        if (densityDpi <= 400) {
            i11 = 32;
        }
        if (401 <= densityDpi && densityDpi < 721) {
            i11 = 50;
        }
        if (densityDpi > 720) {
            i11 = 90;
        }
        double deviceScreenSizeInInches = ScreenUtils.getDeviceScreenSizeInInches(getContext());
        int screenOrientation = ScreenUtils.getScreenOrientation((Activity) getContext());
        if (!ScreenUtils.getIsTablet(getContext())) {
            if (screenOrientation == 1) {
                dMax = Math.max(50.0d, i11);
            } else if (screenOrientation == 2) {
                dMax = Math.max(32.0d, i11);
            }
            i11 = (int) dMax;
        } else if (screenOrientation != 1) {
            if (screenOrientation == 2 && deviceScreenSizeInInches >= 7.0d) {
                if (deviceScreenSizeInInches >= 7.0d && deviceScreenSizeInInches < 10.0d) {
                    dMax = Math.max(50.0d, i11);
                } else if (deviceScreenSizeInInches >= 10.0d) {
                    dMax = Math.max(90.0d, i11);
                }
                i11 = (int) dMax;
            }
        } else if ((deviceScreenSizeInInches >= 7.0d && deviceScreenSizeInInches < 10.0d) || deviceScreenSizeInInches >= 10.0d) {
            dMax = Math.max(90.0d, i11);
            i11 = (int) dMax;
        }
        return new Point(i10, (int) ScreenUtils.convertDpToPixel(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAutoShow() {
        KPBannerPresenter kPBannerPresenter;
        KPLogger.d(this.TAG, "handleAutoShow visibility::" + isShown() + " isAttachedToWindow::" + isAttachedToWindow());
        if (this.mAutoShow && (kPBannerPresenter = this.kpBannerPresenter) != null && kPBannerPresenter.isLoaded()) {
            if (!(isShown() && isAttachedToWindow()) && this.mLayoutWithoutShowing) {
                return;
            }
            show();
        }
    }

    private final void layout() {
        removeAllViews();
        addView(this.frameLayout);
        HtmlViewWrapper htmlViewWrapper = this.mHtmlViewWrapper;
        ViewGroup viewGroup = null;
        if ((htmlViewWrapper != null ? htmlViewWrapper.getParent() : null) != null) {
            HtmlViewWrapper htmlViewWrapper2 = this.mHtmlViewWrapper;
            ViewParent parent = htmlViewWrapper2 != null ? htmlViewWrapper2.getParent() : null;
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            viewGroup = (ViewGroup) parent;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.mHtmlViewWrapper);
        }
        FrameLayout frameLayout = this.frameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.mHtmlViewWrapper, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: load$lambda-0, reason: not valid java name */
    public static final void m7737load$lambda0(KPBannerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.createBannerPresenter();
        this$0.createBannerWebView();
        KPBannerPresenter kPBannerPresenter = this$0.kpBannerPresenter;
        if (kPBannerPresenter != null) {
            kPBannerPresenter.init();
        }
        KPBannerPresenter kPBannerPresenter2 = this$0.kpBannerPresenter;
        if (kPBannerPresenter2 != null) {
            kPBannerPresenter2.setBannerListener(this$0.bannerListener);
        }
        HtmlViewWrapper htmlViewWrapper = this$0.mHtmlViewWrapper;
        if (htmlViewWrapper == null || !htmlViewWrapper.webViewInitialized) {
            BannerAdCallback bannerAdCallback = this$0.mCallback;
            if (bannerAdCallback != null) {
                bannerAdCallback.onAdFailedToLoad(new KPError(KPError.Type.loadFailedWebViewInit));
                return;
            }
            return;
        }
        KPBannerPresenter kPBannerPresenter3 = this$0.kpBannerPresenter;
        if (kPBannerPresenter3 != null) {
            kPBannerPresenter3.load(htmlViewWrapper);
        }
    }

    private final void setBannerBackground() {
        HtmlViewWrapper htmlViewWrapper = this.mHtmlViewWrapper;
        if (htmlViewWrapper != null) {
            htmlViewWrapper.setBackgroundColor(this.BANNER_BACKGROUND_COLOR);
        }
    }

    private final void setHtmlViewWrapperLPs() {
        RelativeLayout.LayoutParams layoutParams;
        Point smartBannerDimensions = this.mSmartBanner ? getSmartBannerDimensions() : getRealBannerDimensions();
        int i10 = smartBannerDimensions.x;
        int i11 = smartBannerDimensions.y;
        FrameLayout frameLayout = this.frameLayout;
        if ((frameLayout != null ? frameLayout.getLayoutParams() : null) != null) {
            FrameLayout frameLayout2 = this.frameLayout;
            ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            layoutParams.addRule(10, 0);
            layoutParams.addRule(12, 0);
            layoutParams.addRule(15, 0);
            layoutParams.addRule(9, 0);
            layoutParams.addRule(11, 0);
            layoutParams.width = i10;
            layoutParams.height = i11;
        } else {
            layoutParams = new RelativeLayout.LayoutParams(i10, i11);
        }
        layoutParams.addRule(14);
        Position position = this.mBannerPosition;
        if (position != null) {
            switch (position == null ? -1 : WhenMappings.$EnumSwitchMapping$0[position.ordinal()]) {
                case 1:
                    layoutParams.addRule(15);
                    break;
                case 2:
                    layoutParams.addRule(10);
                    break;
                case 3:
                    layoutParams.addRule(12);
                    break;
                case 4:
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case 5:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
                case 6:
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
                case 7:
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
            }
        }
        FrameLayout frameLayout3 = this.frameLayout;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: show$lambda-1, reason: not valid java name */
    public static final void m7738show$lambda1(KPBannerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        KPBannerPresenter kPBannerPresenter = this$0.kpBannerPresenter;
        if (kPBannerPresenter != null) {
            kPBannerPresenter.show(this$0.mHtmlViewWrapper);
        }
    }

    public final synchronized void close() {
        hideInternal();
        KPBannerPresenter kPBannerPresenter = this.kpBannerPresenter;
        if (kPBannerPresenter != null) {
            kPBannerPresenter.close(this.mHtmlViewWrapper);
        }
    }

    @Nullable
    public final Activity getActivity() {
        return this.mActivity;
    }

    @Nullable
    public final APIManager getApiManager() {
        return this.apiManager;
    }

    @NotNull
    public final Point getBannerDimensions() {
        Point screenSizeTemp = Utils.getScreenSizeTemp(this.mActivity, true);
        int iMin = (int) Math.min(screenSizeTemp.x, screenSizeTemp.y);
        return new Point(iMin, (int) (iMin / this.BANNER_RATIO));
    }

    public final boolean getMAutoShow() {
        return this.mAutoShow;
    }

    @Nullable
    public final BannerAdCallback getMCallback() {
        return this.mCallback;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void hideInternal() {
        if (this.mLayoutWithoutShowing || this.mHtmlViewWrapper == null) {
            return;
        }
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
        }
        HtmlViewWrapper htmlViewWrapper = this.mHtmlViewWrapper;
        ViewGroup viewGroup = (ViewGroup) (htmlViewWrapper != null ? htmlViewWrapper.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView(this.mHtmlViewWrapper);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(0, 0);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.addContentView(this.mHtmlViewWrapper, layoutParams);
        }
    }

    public final void init(@Nullable Context context) {
        if (context == null || !(context instanceof Activity)) {
            KPLogger.e(this.ACTIVITY_CONTEXT_REQUIRED);
            return;
        }
        this.mActivity = (Activity) context;
        this.mLayoutWithoutShowing = false;
        this.frameLayout = new FrameLayout(context);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView.init.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                KPLogger.d(KPBannerView.this.getTAG(), "Banner was added to the view hierarchy");
                KPBannerView kPBannerView = KPBannerView.this;
                kPBannerView.isViewVisible = kPBannerView.isShown();
                KPBannerView.this.handleAutoShow();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                KPLogger.d(KPBannerView.this.getTAG(), "Banner was removed from the view hierarchy");
                KPBannerView kPBannerView = KPBannerView.this;
                kPBannerView.isViewVisible = kPBannerView.isShown();
            }
        });
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView.init.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                boolean zIsShown = KPBannerView.this.isShown();
                if (zIsShown != KPBannerView.this.isViewVisible) {
                    KPBannerView.this.isViewVisible = zIsShown;
                    if (KPBannerView.this.isViewVisible) {
                        Log.d(KPBannerView.this.getTAG(), "Banner became visible: " + zIsShown);
                        KPBannerView.this.handleAutoShow();
                    }
                }
            }
        });
        setContentDescription("kp_banner_view");
    }

    public final void invokeUrlInWebView(@Nullable String str, @Nullable HtmlViewWrapper.BannerInvokeUrlInterface bannerInvokeUrlInterface) {
        HtmlViewWrapper htmlViewWrapper = this.mHtmlViewWrapper;
        if (htmlViewWrapper != null) {
            htmlViewWrapper.invokeUrl(str, bannerInvokeUrlInterface);
        }
    }

    public final synchronized void load() {
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.ads.banner.d
                @Override // java.lang.Runnable
                public final void run() {
                    KPBannerView.m7737load$lambda0(this.f40048a);
                }
            });
        }
    }

    public final void nativeShow() {
        KPLogger.d("KPBannerPresenter | nativeShow() 0");
        if (!this.mLayoutWithoutShowing) {
            KPLogger.d("KPBannerPresenter | nativeShow() 1");
            try {
                KPLogger.d("KPBannerPresenter | nativeShow() 2");
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                setVisibility(0);
                Activity activity = this.mActivity;
                if (activity != null) {
                    activity.addContentView(this, layoutParams);
                }
            } catch (IllegalStateException unused) {
                KPLogger.d("KPBannerPresenter | nativeShow() 3");
                KPLogger.e(this.TAG, this.VIEW_HIERARCHY_MODE_WITHOUT_FLAG);
            }
        }
        layout();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@Nullable Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mHtmlViewWrapper != null) {
            layout();
        }
    }

    public final void setApiManager(@Nullable APIManager aPIManager) {
        this.apiManager = aPIManager;
    }

    public final void setAutoShow(boolean z10) {
        this.mAutoShow = z10;
    }

    protected final synchronized void setBannerAdCallback(@NotNull BannerAdCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
    }

    public final synchronized void setBannerPosition(@Nullable Position position) {
        this.mBannerPosition = position;
        setHtmlViewWrapperLPs();
    }

    public final void setLayoutWithoutShowing() {
        this.mLayoutWithoutShowing = true;
    }

    public final void setMAutoShow(boolean z10) {
        this.mAutoShow = z10;
    }

    public final void setMCallback(@Nullable BannerAdCallback bannerAdCallback) {
        this.mCallback = bannerAdCallback;
    }

    public final synchronized void show() {
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.ads.banner.c
                @Override // java.lang.Runnable
                public final void run() {
                    KPBannerView.m7738show$lambda1(this.f40047a);
                }
            });
        }
    }

    public final void startBannerWebLogic(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            KPLogger.e(this.ERROR_REQUESTED_LOAD_EMPTY_URL);
            return;
        }
        HtmlViewWrapper htmlViewWrapper = this.mHtmlViewWrapper;
        if (htmlViewWrapper != null) {
            htmlViewWrapper.setWidgetType(WidgetType.WIDGET_TYPE_BANNER.getStringValue());
        }
        HtmlViewWrapper htmlViewWrapper2 = this.mHtmlViewWrapper;
        if (htmlViewWrapper2 != null) {
            htmlViewWrapper2.loadHtml(str);
        }
    }

    public final void load(@NotNull String rtbResponse) {
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        this.mRtbResponse = rtbResponse;
        load();
    }

    public final void load(@NotNull KPBid bid) {
        BannerAdCallback bannerAdCallback;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Object objM7740processLoadFromBidd1pmJ48 = bid.m7740processLoadFromBidd1pmJ48();
        if (Result.m8237isSuccessimpl(objM7740processLoadFromBidd1pmJ48)) {
            this.mRtbResponse = bid.getRtbResponse();
            load();
            return;
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM7740processLoadFromBidd1pmJ48);
        if (!(thM8234exceptionOrNullimpl instanceof KPError) || (bannerAdCallback = this.mCallback) == null) {
            return;
        }
        bannerAdCallback.onAdFailedToLoad((KPError) thM8234exceptionOrNullimpl);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPBannerView(@Nullable Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        String simpleName = KPBannerView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "KPBannerView::class.java.simpleName");
        this.TAG = simpleName;
        this.ACTIVITY_CONTEXT_REQUIRED = "Banner | requires Activity context to show a banner.";
        this.ERROR_REQUESTED_LOAD_EMPTY_URL = "Banner | banner requested to load empty url.";
        this.VIEW_HIERARCHY_MODE_WITHOUT_FLAG = "Unable to add overlay banner. If you're trying to add this banner to your view hierarchy, please call setLayoutWithoutShowing() first.";
        this.BANNER_RATIO = 6.4f;
        this.mAutoShow = true;
        this.bannerListener = new KPBannerListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView$bannerListener$1
            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerClose() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdClosed();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerImpression() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdImpression();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerLoadFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToLoad(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerReady() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdLoaded();
                }
                this.this$0.handleAutoShow();
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToShow(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowSuccess() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdShown();
                }
            }
        };
        init(context);
    }

    public KPBannerView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        String simpleName = KPBannerView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "KPBannerView::class.java.simpleName");
        this.TAG = simpleName;
        this.ACTIVITY_CONTEXT_REQUIRED = "Banner | requires Activity context to show a banner.";
        this.ERROR_REQUESTED_LOAD_EMPTY_URL = "Banner | banner requested to load empty url.";
        this.VIEW_HIERARCHY_MODE_WITHOUT_FLAG = "Unable to add overlay banner. If you're trying to add this banner to your view hierarchy, please call setLayoutWithoutShowing() first.";
        this.BANNER_RATIO = 6.4f;
        this.mAutoShow = true;
        this.bannerListener = new KPBannerListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView$bannerListener$1
            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerClose() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdClosed();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerImpression() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdImpression();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerLoadFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToLoad(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerReady() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdLoaded();
                }
                this.this$0.handleAutoShow();
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToShow(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowSuccess() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdShown();
                }
            }
        };
        init(context);
    }

    public KPBannerView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        String simpleName = KPBannerView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "KPBannerView::class.java.simpleName");
        this.TAG = simpleName;
        this.ACTIVITY_CONTEXT_REQUIRED = "Banner | requires Activity context to show a banner.";
        this.ERROR_REQUESTED_LOAD_EMPTY_URL = "Banner | banner requested to load empty url.";
        this.VIEW_HIERARCHY_MODE_WITHOUT_FLAG = "Unable to add overlay banner. If you're trying to add this banner to your view hierarchy, please call setLayoutWithoutShowing() first.";
        this.BANNER_RATIO = 6.4f;
        this.mAutoShow = true;
        this.bannerListener = new KPBannerListener() { // from class: com.kpadplayer.sdk.ads.banner.KPBannerView$bannerListener$1
            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerClose() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdClosed();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerImpression() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdImpression();
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerLoadFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToLoad(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerReady() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdLoaded();
                }
                this.this$0.handleAutoShow();
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowFailed(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdFailedToShow(error);
                }
            }

            @Override // com.kpadplayer.sdk.ads.internal.banner.KPBannerListener
            public void onBannerShowSuccess() {
                BannerAdCallback mCallback = this.this$0.getMCallback();
                if (mCallback != null) {
                    mCallback.onAdShown();
                }
            }
        };
        init(context);
    }
}

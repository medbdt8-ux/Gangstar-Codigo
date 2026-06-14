package com.audiomob.sdk.managers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.audiomob.sdk.R;
import com.audiomob.sdk.data.enums.BannerSize;
import com.audiomob.sdk.data.enums.InternalBannerSize;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.models.AdConfiguration;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.models.ReportAdConfiguration;
import com.audiomob.sdk.data.models.RewardedBannerAdConfiguration;
import com.audiomob.sdk.data.models.SkippableBannerAdConfiguration;
import com.audiomob.sdk.data.responses.AdCompanionBanner;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import com.audiomob.sdk.interfaces.managers.IUiManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.BannerLoadResult;
import com.audiomob.sdk.services.BannerLoaderService;
import com.audiomob.sdk.services.VolumeService;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.utility.URLUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oc.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class UiManager implements IUiManager {
    private boolean adCompleted;

    @NotNull
    private final String adIdPrefix;

    @NotNull
    private final IAdPauseManager adPauseManager;
    private boolean adPlaybackStarted;

    @Nullable
    private ProgressBar adProgressBar;

    @Nullable
    private String adUnitId;

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private InternalAudioAd audioAd;

    @Nullable
    private ViewGroup bannerLeaderBoard;

    @NotNull
    private final BannerLoaderService bannerLoader;

    @Nullable
    private ViewGroup bannerRectangle;

    @NotNull
    private InternalBannerSize bannerSize;

    @NotNull
    private final ClickthroughManager clickthroughManager;

    @NotNull
    private final Context context;

    @Nullable
    private TextView countdownText;

    @NotNull
    private final ErrorHandler errorHandler;

    @Nullable
    private ImageView infoIcon;
    private final int leaderboardFallbackDrawable;
    private final int milliSecondsDivisor;

    @Nullable
    private View muteButton;

    @NotNull
    private oc.l onAdPlaybackStarted;

    @NotNull
    private oc.l onAdReadyToPlay;

    @NotNull
    private oc.a onAdResume;

    @NotNull
    private List<s> onBannerContentDisplayed;

    @NotNull
    private List<oc.b> onBannerDisplayed;

    @NotNull
    private oc.l onPauseReasonAdded;

    @NotNull
    private oc.l onPauseReasonRemoved;

    @NotNull
    private final PlaybackManager playbackManager;

    @Nullable
    private View raiseVolumeButton;
    private final int rectangleFallbackDrawable;

    @Nullable
    private Button reportButton;

    @NotNull
    private final SessionRepository sessionRepository;

    @Nullable
    private View skipButton;
    private boolean skippable;

    @Nullable
    private View stopButton;

    @Nullable
    private View unmuteButton;

    @Nullable
    private View unmutePrompt;

    @NotNull
    private final VolumeService volumeService;

    public static final class CustomWebViewClient extends WebViewClient {

        @Nullable
        private final String adUnitId;

        @NotNull
        private final ClickthroughManager clickthroughManager;

        @NotNull
        private final Context context;

        public CustomWebViewClient(@NotNull ClickthroughManager clickthroughManager, @NotNull Context context, @Nullable String str) {
            Intrinsics.checkNotNullParameter(clickthroughManager, "clickthroughManager");
            Intrinsics.checkNotNullParameter(context, "context");
            this.clickthroughManager = clickthroughManager;
            this.context = context;
            this.adUnitId = str;
        }

        @Nullable
        public final String getAdUnitId() {
            return this.adUnitId;
        }

        @NotNull
        public final ClickthroughManager getClickthroughManager() {
            return this.clickthroughManager;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            if (webView != null) {
                webView.loadUrl("javascript:document.body.style.setProperty('content-security-policy', \"default-src 'self' 'unsafe-inline'\");");
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return true;
            }
            this.clickthroughManager.clickThrough$Audiomob_android_sdk_release(this.context, webResourceRequest.getUrl().toString(), this.adUnitId);
            return true;
        }
    }

    public UiManager(@NotNull Context context, @NotNull PlaybackManager playbackManager, @NotNull IAMDebug amDebug, @NotNull ClickthroughManager clickthroughManager, @NotNull IAdPauseManager adPauseManager, @NotNull SessionRepository sessionRepository, @NotNull VolumeService volumeService, @NotNull ErrorHandler errorHandler, @NotNull BannerLoaderService bannerLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(clickthroughManager, "clickthroughManager");
        Intrinsics.checkNotNullParameter(adPauseManager, "adPauseManager");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(volumeService, "volumeService");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(bannerLoader, "bannerLoader");
        this.context = context;
        this.playbackManager = playbackManager;
        this.amDebug = amDebug;
        this.clickthroughManager = clickthroughManager;
        this.adPauseManager = adPauseManager;
        this.sessionRepository = sessionRepository;
        this.volumeService = volumeService;
        this.errorHandler = errorHandler;
        this.bannerLoader = bannerLoader;
        this.onBannerDisplayed = new ArrayList();
        this.onBannerContentDisplayed = new ArrayList();
        this.milliSecondsDivisor = 60;
        this.rectangleFallbackDrawable = R.drawable.fallback_banner_rectangle;
        this.leaderboardFallbackDrawable = R.drawable.fallback_banner_leaderboard;
        this.bannerSize = InternalBannerSize.NO_BANNER;
        this.adIdPrefix = "{{AD_ID}}";
        this.onPauseReasonAdded = new oc.l() { // from class: com.audiomob.sdk.managers.UiManager$onPauseReasonAdded$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum pauseAdEnum) {
                Intrinsics.checkNotNullParameter(pauseAdEnum, "<anonymous parameter 0>");
                this.this$0.updateUnmutePrompt();
            }
        };
        this.onPauseReasonRemoved = new oc.l() { // from class: com.audiomob.sdk.managers.UiManager$onPauseReasonRemoved$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.updateUnmutePrompt();
            }
        };
        this.onAdReadyToPlay = new oc.l() { // from class: com.audiomob.sdk.managers.UiManager$onAdReadyToPlay$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull InternalAudioAd audioAd) {
                Intrinsics.checkNotNullParameter(audioAd, "audioAd");
                this.this$0.updateUnmutePrompt();
                this.this$0.bannerSize = audioAd.getBannerSize().toInternal$Audiomob_android_sdk_release();
            }
        };
        this.onAdPlaybackStarted = new oc.l() { // from class: com.audiomob.sdk.managers.UiManager$onAdPlaybackStarted$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[InternalBannerSize.values().length];
                    try {
                        iArr[InternalBannerSize.NO_BANNER.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[InternalBannerSize.MEDIUM_RECTANGLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[InternalBannerSize.MOBILE_LEADERBOARD.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull InternalAudioAd audioAd) {
                Intrinsics.checkNotNullParameter(audioAd, "audioAd");
                this.this$0.hideUnmutePrompt();
                this.this$0.adPlaybackStarted = true;
                int i10 = WhenMappings.$EnumSwitchMapping$0[this.this$0.bannerSize.ordinal()];
                if (i10 == 2) {
                    UiManager uiManager = this.this$0;
                    uiManager.handleBanner(audioAd, uiManager.bannerRectangle, this.this$0.rectangleFallbackDrawable);
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    UiManager uiManager2 = this.this$0;
                    uiManager2.handleBanner(audioAd, uiManager2.bannerLeaderBoard, this.this$0.leaderboardFallbackDrawable);
                }
            }
        };
        this.onAdResume = new oc.a() { // from class: com.audiomob.sdk.managers.UiManager$onAdResume$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4611invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4611invoke() {
                this.this$0.hideUnmutePrompt();
            }
        };
        playbackManager.getOnAdResume().add(this.onAdResume);
        playbackManager.getOnAdPlaybackStarted().add(this.onAdPlaybackStarted);
        adPauseManager.getOnPauseReasonAdded().add(this.onPauseReasonAdded);
        adPauseManager.getOnPauseReasonRemoved().add(this.onPauseReasonRemoved);
        playbackManager.getOnAdReadyToPlay().add(this.onAdReadyToPlay);
    }

    private final void clearAllViewElements() {
        if (this.audioAd == null) {
            this.skipButton = null;
            this.muteButton = null;
            this.unmuteButton = null;
            this.raiseVolumeButton = null;
            this.stopButton = null;
            this.unmutePrompt = null;
            this.countdownText = null;
            this.adProgressBar = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBanner(final InternalAudioAd internalAudioAd, final ViewGroup viewGroup, int i10) {
        this.bannerLoader.loadBanner(internalAudioAd.getCreative().getCompanionBanner(), internalAudioAd.getAdUnitId(), viewGroup, AppCompatResources.getDrawable(this.context, i10), new oc.a() { // from class: com.audiomob.sdk.managers.UiManager.handleBanner.1
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(UiManager.this.adCompleted);
            }
        }, new oc.l() { // from class: com.audiomob.sdk.managers.UiManager.handleBanner.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((BannerLoadResult) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull BannerLoadResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof BannerLoadResult.Success) {
                    UiManager.this.notifyBannerDisplayed(true, viewGroup, internalAudioAd, ((BannerLoadResult.Success) result).getBitmap());
                    UiManager.this.handleReportAdButtonsVisibility();
                    return;
                }
                if (result instanceof BannerLoadResult.Fallback) {
                    UiManager.this.notifyBannerDisplayed(false, viewGroup, internalAudioAd, ((BannerLoadResult.Fallback) result).getFallbackBitmap());
                    UiManager.this.handleReportAdButtonsVisibility();
                } else if (result instanceof BannerLoadResult.Failed) {
                    UiManager.this.amDebug.log("Banner loading failed: " + ((BannerLoadResult.Failed) result).getError());
                    UiManager.this.notifyBannerDisplayed(false, viewGroup, internalAudioAd, null);
                    UiManager.this.handleReportAdButtonsVisibility();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleReportAdButtonsVisibility() {
        ImageView imageView = this.infoIcon;
        if (imageView != null) {
            toggleVisibility(imageView, true);
        }
        Button button = this.reportButton;
        if (button != null) {
            toggleVisibility(button, false);
        }
    }

    private final void hideCountdownTimer() {
        TextView textView = this.countdownText;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ProgressBar progressBar = this.adProgressBar;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideUnmutePrompt() {
        View view = this.unmutePrompt;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.stopButton;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    private final void initializeBanners(InternalBannerSize internalBannerSize, ViewGroup viewGroup) {
        if (internalBannerSize == InternalBannerSize.MOBILE_LEADERBOARD) {
            this.bannerLeaderBoard = viewGroup;
        } else {
            this.bannerRectangle = viewGroup;
        }
        ViewGroup viewGroup2 = this.bannerLeaderBoard;
        if (viewGroup2 != null) {
            viewGroup2.setClickable(true);
        }
        ViewGroup viewGroup3 = this.bannerLeaderBoard;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.bannerRectangle;
        if (viewGroup4 != null) {
            viewGroup4.setClickable(true);
        }
        ViewGroup viewGroup5 = this.bannerRectangle;
        if (viewGroup5 == null) {
            return;
        }
        viewGroup5.setVisibility(4);
    }

    private final void initializeReportAd(ReportAdConfiguration reportAdConfiguration) {
        ImageView imageView;
        this.infoIcon = reportAdConfiguration != null ? reportAdConfiguration.getInfoIcon() : null;
        Button reportAdButton = reportAdConfiguration != null ? reportAdConfiguration.getReportAdButton() : null;
        this.reportButton = reportAdButton;
        if (reportAdButton == null || (imageView = this.infoIcon) == null) {
            return;
        }
        setupComponentInteractions(reportAdButton, imageView);
    }

    private final void initializeRewardedBannerUiElements(RewardedBannerAdConfiguration rewardedBannerAdConfiguration) {
        this.countdownText = rewardedBannerAdConfiguration.getCountdownConfiguration().getCountdownText();
        initializeBanners(rewardedBannerAdConfiguration.getBannerConfiguration().getBannerSize().toInternal$Audiomob_android_sdk_release(), rewardedBannerAdConfiguration.getBannerConfiguration().getBannerContainer());
        this.adProgressBar = rewardedBannerAdConfiguration.getCountdownConfiguration().getTimerFill();
        this.unmutePrompt = rewardedBannerAdConfiguration.getUnmutePrompt().getUnmutePrompt();
        this.raiseVolumeButton = rewardedBannerAdConfiguration.getUnmutePrompt().getRaiseVolumeButton();
        this.stopButton = rewardedBannerAdConfiguration.getUnmutePrompt().getStopAdButton();
        View view = this.unmutePrompt;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.stopButton;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    private final void initializeSkippableBannerUiElements(SkippableBannerAdConfiguration skippableBannerAdConfiguration) {
        this.countdownText = skippableBannerAdConfiguration.getCountdownConfiguration().getCountdownText();
        initializeBanners(skippableBannerAdConfiguration.getBannerConfiguration().getBannerSize().toInternal$Audiomob_android_sdk_release(), skippableBannerAdConfiguration.getBannerConfiguration().getBannerContainer());
        this.adProgressBar = skippableBannerAdConfiguration.getCountdownConfiguration().getTimerFill();
        this.skipButton = skippableBannerAdConfiguration.getSkipButton();
        this.muteButton = skippableBannerAdConfiguration.getMuteButton();
        this.unmuteButton = skippableBannerAdConfiguration.getUnmuteButton();
        View view = this.unmutePrompt;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.skipButton;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.muteButton;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.unmuteButton;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void notifyBannerDisplayed(boolean z10, View view, InternalAudioAd internalAudioAd, Bitmap bitmap) {
        String clickthroughUrl;
        AdCompanionBanner companionBanner;
        Iterator<T> it = getOnBannerDisplayed().iterator();
        while (it.hasNext()) {
            ((oc.b) it.next()).invoke(Boolean.valueOf(z10), view, internalAudioAd, this.skipButton, this.countdownText, this.adProgressBar, this.reportButton, this.infoIcon, this.muteButton, this.unmuteButton);
        }
        Iterator<T> it2 = this.onBannerContentDisplayed.iterator();
        while (true) {
            clickthroughUrl = null;
            if (!it2.hasNext()) {
                break;
            }
            s sVar = (s) it2.next();
            String adUnitId = internalAudioAd.getAdUnitId();
            String id2 = internalAudioAd.getId();
            Boolean boolValueOf = Boolean.valueOf(z10);
            AdCompanionBanner companionBanner2 = internalAudioAd.getCreative().getCompanionBanner();
            if (companionBanner2 != null) {
                clickthroughUrl = companionBanner2.getClickthroughUrl();
            }
            sVar.invoke(adUnitId, id2, boolValueOf, bitmap, clickthroughUrl);
        }
        if (z10 && (companionBanner = internalAudioAd.getCreative().getCompanionBanner()) != null) {
            clickthroughUrl = companionBanner.getClickthroughUrl();
        }
        setupBannerClickThrough(view, clickthroughUrl, this.adUnitId);
    }

    static /* synthetic */ void notifyBannerDisplayed$default(UiManager uiManager, boolean z10, View view, InternalAudioAd internalAudioAd, Bitmap bitmap, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bitmap = null;
        }
        uiManager.notifyBannerDisplayed(z10, view, internalAudioAd, bitmap);
    }

    private final void reportAd() {
        InternalAudioAd internalAudioAd = this.audioAd;
        String id2 = internalAudioAd != null ? internalAudioAd.getId() : null;
        if (id2 == null || this.adUnitId == null) {
            return;
        }
        URLUtils.INSTANCE.openURL(this.context, kotlin.text.j.replace$default(this.sessionRepository.getAdReportURL(), this.adIdPrefix, id2, false, 4, (Object) null));
    }

    private final void resetStateForNewAd() {
        View view = this.skipButton;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.muteButton;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.unmuteButton;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        Button button = this.reportButton;
        if (button != null) {
            button.setVisibility(8);
        }
        ImageView imageView = this.infoIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ViewGroup viewGroup = this.bannerRectangle;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        ViewGroup viewGroup2 = this.bannerLeaderBoard;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(null);
        }
    }

    private final void setMuteButtonClickListener() {
        View view = this.muteButton;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setMuteButtonClickListener$lambda$1(this.f10369a, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMuteButtonClickListener$lambda$1(UiManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playbackManager.muteAd();
        this$0.showUnmuteButton();
    }

    private final void setSkipButtonClickListener() {
        View view = this.skipButton;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setSkipButtonClickListener$lambda$0(this.f10370a, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSkipButtonClickListener$lambda$0(UiManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playbackManager.skipAd$Audiomob_android_sdk_release();
    }

    private final void setStopButtonClickListener() {
        View view = this.stopButton;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setStopButtonClickListener$lambda$5(this.f10360a, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStopButtonClickListener$lambda$5(UiManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playbackManager.cancelAd$Audiomob_android_sdk_release();
    }

    private final void setTurnUpVolumeClickListener() {
        View view = this.raiseVolumeButton;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setTurnUpVolumeClickListener$lambda$4(this.f10368a, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTurnUpVolumeClickListener$lambda$4(UiManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InternalAudioAd internalAudioAd = this$0.audioAd;
        if (internalAudioAd != null) {
            this$0.volumeService.setMinVolume(internalAudioAd.getFeatures().getPlayback().getVolumeThreshold());
        }
    }

    private final void setUnmuteButtonClickListener() {
        View view = this.unmuteButton;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setUnmuteButtonClickListener$lambda$2(this.f10361a, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUnmuteButtonClickListener$lambda$2(UiManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playbackManager.unmuteAd();
        this$0.showMuteButton();
    }

    private final void setupBannerClickThrough(View view, final String str, final String str2) {
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UiManager.setupBannerClickThrough$lambda$12(this.f10371a, str, str2, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBannerClickThrough$lambda$12(UiManager this$0, String str, String str2, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clickthroughManager.clickThrough$Audiomob_android_sdk_release(this$0.context, str, str2);
    }

    private final void setupComponentInteractions(final Button button, final ImageView imageView) {
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UiManager.setupComponentInteractions$lambda$8(this.f10362a, imageView, button, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.audiomob.sdk.managers.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UiManager.setupComponentInteractions$lambda$9(this.f10365a, button, imageView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponentInteractions$lambda$8(UiManager this$0, ImageView infoIcon, Button reportButton, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(infoIcon, "$infoIcon");
        Intrinsics.checkNotNullParameter(reportButton, "$reportButton");
        this$0.toggleVisibility(infoIcon, false);
        this$0.toggleVisibility(reportButton, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponentInteractions$lambda$9(UiManager this$0, Button reportButton, ImageView infoIcon, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(reportButton, "$reportButton");
        Intrinsics.checkNotNullParameter(infoIcon, "$infoIcon");
        this$0.reportAd();
        this$0.toggleVisibility(reportButton, false);
        this$0.toggleVisibility(infoIcon, true);
    }

    private final void showCountdownTimer() {
        TextView textView = this.countdownText;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ProgressBar progressBar = this.adProgressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        View view = this.skipButton;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.muteButton;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.unmuteButton;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    private final void showUnmutePrompt() {
        View view;
        View view2 = this.unmutePrompt;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (this.adPlaybackStarted || (view = this.stopButton) == null) {
            return;
        }
        view.setVisibility(0);
    }

    private final void toggleVisibility(View view, boolean z10) {
        view.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUnmutePrompt() {
        if (this.playbackManager.getAudioAd$Audiomob_android_sdk_release() == null) {
            hideUnmutePrompt();
            return;
        }
        InternalAudioAd audioAd$Audiomob_android_sdk_release = this.playbackManager.getAudioAd$Audiomob_android_sdk_release();
        if (audioAd$Audiomob_android_sdk_release != null && audioAd$Audiomob_android_sdk_release.isStandard()) {
            hideUnmutePrompt();
        } else if (this.adPauseManager.hasPauseReason(PauseAdEnum.PhoneVolumeLowered)) {
            showUnmutePrompt();
        } else {
            hideUnmutePrompt();
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final oc.l getOnAdPlaybackStarted() {
        return this.onAdPlaybackStarted;
    }

    @NotNull
    public final List<s> getOnBannerContentDisplayed() {
        return this.onBannerContentDisplayed;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IUiManager
    @NotNull
    public List<oc.b> getOnBannerDisplayed() {
        return this.onBannerDisplayed;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IUiManager
    public void initializeUiElements(@NotNull Context context, @Nullable AdConfiguration adConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.bannerLeaderBoard = null;
        this.bannerRectangle = null;
        clearAllViewElements();
        if (adConfiguration instanceof SkippableBannerAdConfiguration) {
            initializeSkippableBannerUiElements((SkippableBannerAdConfiguration) adConfiguration);
        } else if (adConfiguration instanceof RewardedBannerAdConfiguration) {
            initializeRewardedBannerUiElements((RewardedBannerAdConfiguration) adConfiguration);
        }
        initializeReportAd(adConfiguration != null ? adConfiguration.getReportAdConfiguration() : null);
    }

    public final void onAdPlaybackCompleted() {
        this.adCompleted = true;
        this.audioAd = null;
        this.adUnitId = null;
        this.adPlaybackStarted = false;
        View view = this.unmutePrompt;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.countdownText;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ProgressBar progressBar = this.adProgressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View view2 = this.skipButton;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.muteButton;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.unmuteButton;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        ViewGroup viewGroup = this.bannerLeaderBoard;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.bannerRectangle;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        View view5 = this.stopButton;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        Button button = this.reportButton;
        if (button != null) {
            button.setVisibility(8);
        }
        ImageView imageView = this.infoIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.bannerLoader.cleanup();
    }

    public final void playAd(@Nullable InternalAudioAd internalAudioAd) {
        InternalBannerSize internal$Audiomob_android_sdk_release;
        BannerSize bannerSize;
        resetStateForNewAd();
        this.audioAd = internalAudioAd;
        if (internalAudioAd == null || (bannerSize = internalAudioAd.getBannerSize()) == null || (internal$Audiomob_android_sdk_release = bannerSize.toInternal$Audiomob_android_sdk_release()) == null) {
            internal$Audiomob_android_sdk_release = InternalBannerSize.NO_BANNER;
        }
        this.bannerSize = internal$Audiomob_android_sdk_release;
        boolean z10 = false;
        if (internalAudioAd != null && internalAudioAd.isSkippable()) {
            z10 = true;
        }
        this.skippable = z10;
    }

    public final void prepareForAd(@Nullable AdConfiguration adConfiguration, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        try {
            this.adCompleted = false;
            initializeUiElements(this.context, adConfiguration);
            setTurnUpVolumeClickListener();
            setSkipButtonClickListener();
            setMuteButtonClickListener();
            setUnmuteButtonClickListener();
            setStopButtonClickListener();
            this.adUnitId = adUnitId;
        } catch (Exception e10) {
            this.amDebug.log("Failed to setup UI elements due to an invalid configuration.");
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(600, "Failed to setup UI elements: " + e10.getMessage());
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
        }
    }

    public final void setOnAdPlaybackStarted(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.onAdPlaybackStarted = lVar;
    }

    public final void setOnBannerContentDisplayed(@NotNull List<s> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onBannerContentDisplayed = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IUiManager
    public void setOnBannerDisplayed(@NotNull List<oc.b> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onBannerDisplayed = list;
    }

    public final void setProgressBarMaxValue(long j10) {
        ProgressBar progressBar = this.adProgressBar;
        if (progressBar == null) {
            return;
        }
        progressBar.setMax((int) (j10 / ((long) this.milliSecondsDivisor)));
    }

    public final void showMuteButton() {
        hideCountdownTimer();
        View view = this.skipButton;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.unmuteButton;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        View view3 = this.muteButton;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(0);
    }

    public final void showSkipButton() {
        hideCountdownTimer();
        View view = this.unmuteButton;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.muteButton;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        View view3 = this.skipButton;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(0);
    }

    public final void showUnmuteButton() {
        hideCountdownTimer();
        View view = this.skipButton;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.muteButton;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        View view3 = this.unmuteButton;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(0);
    }

    public final void unsubscribeCallbacks() {
        this.playbackManager.getOnAdResume().remove(this.onAdResume);
        this.playbackManager.getOnAdPlaybackStarted().remove(this.onAdPlaybackStarted);
        this.adPauseManager.getOnPauseReasonAdded().remove(this.onPauseReasonAdded);
        this.adPauseManager.getOnPauseReasonRemoved().remove(this.onPauseReasonRemoved);
        this.playbackManager.getOnAdReadyToPlay().remove(this.onAdReadyToPlay);
        this.bannerLoader.cleanup();
        this.skipButton = null;
        this.muteButton = null;
        this.unmuteButton = null;
        this.raiseVolumeButton = null;
        this.stopButton = null;
        this.unmutePrompt = null;
        this.countdownText = null;
        this.adProgressBar = null;
        this.infoIcon = null;
        this.reportButton = null;
        this.bannerLeaderBoard = null;
        this.bannerRectangle = null;
        this.audioAd = null;
    }

    public final void updateCountdownFromTimer(long j10) {
        TextView textView = this.countdownText;
        if (textView == null || textView.getVisibility() != 0) {
            showCountdownTimer();
        }
        TextView textView2 = this.countdownText;
        if (textView2 == null) {
            return;
        }
        textView2.setText(String.valueOf(j10));
    }

    public final void updateProgressFromTimer(float f10) {
        ProgressBar progressBar = this.adProgressBar;
        if (progressBar != null) {
            progressBar.setProgress((int) ((f10 * progressBar.getMax()) / 100.0f));
        }
    }

    public /* synthetic */ UiManager(Context context, PlaybackManager playbackManager, IAMDebug iAMDebug, ClickthroughManager clickthroughManager, IAdPauseManager iAdPauseManager, SessionRepository sessionRepository, VolumeService volumeService, ErrorHandler errorHandler, BannerLoaderService bannerLoaderService, int i10, kotlin.jvm.internal.l lVar) {
        this(context, playbackManager, iAMDebug, clickthroughManager, iAdPauseManager, sessionRepository, volumeService, errorHandler, (i10 & 256) != 0 ? new BannerLoaderService(context, errorHandler, clickthroughManager) : bannerLoaderService);
    }
}

package io.odeeo.sdk;

import android.annotation.NonNull;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.unity3d.ads.BuildConfig;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.advertisement.AdLoader;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import io.odeeo.sdk.callbackData.AdData;
import io.odeeo.sdk.callbackData.ImpressionData;
import io.odeeo.sdk.domain.PlacementId;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$DoubleRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdUnit {
    public static final int ERROR_INVALID_MEDIA_URL = 8005;
    public static final int ERROR_LOADING_IN_PROGRESS = 8007;
    public static final int ERROR_LOAD_AFTER_RELEASE = 8006;
    public static final int ERROR_MEDIA_PLAYER_ERROR = 8008;
    public static final int ERROR_NETWORK_NOT_AVAILABLE = 8054;
    public static final int ERROR_NO_INVENTORY = 8004;
    public static final int ERROR_PAUSE_EXPIRED = 8011;
    public static final int ERROR_STOPPED_CLOSEBTN = 8012;
    public static final int ERROR_STOPPED_MANUALLY = 8010;
    public static final int ERROR_UNKNOWN = 8003;
    public static final int ERROR_UNKNOWN_HOST = 8001;
    public static final int ERROR_UNSUPPORTED_MIME_TYPE = 8009;
    public static final int NO_ERROR = 0;
    public long A;
    public int B;
    public boolean C;

    @Nullable
    public oc.a D;

    @Nullable
    public Job E;

    @Nullable
    public Job F;

    @NotNull
    public volatile AdState G;

    @NotNull
    public final i H;

    @NotNull
    public ActionButtonType I;
    public float J;

    @NotNull
    public final t K;

    @Nullable
    public Application.ActivityLifecycleCallbacks L;

    @Nullable
    public ComponentCallbacks2 M;

    @NotNull
    public RequestType N;

    @NotNull
    public final AdLoader.b O;

    @NotNull
    public final n P;

    @NotNull
    public String Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f76436a;
    public AdLoader adLoader;
    public b adUnitBaseFactory;
    public io.odeeo.internal.y1.a availabilityCallback;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public x f76437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public kotlinx.coroutines.s f76438c;
    public ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public kotlinx.coroutines.s f76439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Job f76440e;
    public io.odeeo.internal.c2.e eventTrackingManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Job f76441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final WeakReference<Activity> f76442g;
    public io.odeeo.internal.f2.a generateBidRequestDataUseCase;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.v1.b f76443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f76444i;
    public io.odeeo.internal.x1.l imageController;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public AdListener f76445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f76446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f76447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f76448m;
    public Executor mainThreadExecutor;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f76449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f76450o;
    public C4089r odeeoAudioManager;
    public io.odeeo.internal.h1.h odeeoSDKParameters;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public RewardType f76451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.h1.k<PopUpType> f76452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.c1.b f76453r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final g f76454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public AdUnitBase<?> f76455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public AdInfo f76456u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public Date f76457v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public RetryDelayType f76458w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f76459x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f76460y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public RetryTimer f76461z;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final Mutex R = MutexKt.Mutex$default(false, 1, null);

    @NotNull
    public static final Map<ErrorShowReason, String> S = kotlin.collections.o0.mapOf(TuplesKt.to(ErrorShowReason.NoInternetConnection, "Internet connection missing"), TuplesKt.to(ErrorShowReason.AnotherAdPlaying, "Unable to simultaneously play two different ad units"), TuplesKt.to(ErrorShowReason.CurrentAdPlaying, "Current ad already playing"), TuplesKt.to(ErrorShowReason.NoAd, "No ad to play"), TuplesKt.to(ErrorShowReason.SdkNotInitialized, "SDK not Initialized"), TuplesKt.to(ErrorShowReason.GeneralError, "General error"), TuplesKt.to(ErrorShowReason.ExternalAudioSessionPlaying, "External audio session is playing"), TuplesKt.to(ErrorShowReason.AnotherAdSuspended, "Another ad unit is active and suspended"));

    public enum ActionButtonPosition {
        TopRight("top_right"),
        TopLeft("top_left"),
        BottomRight("bottom_right"),
        BottomLeft("bottom_left");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76466a;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActionButtonPosition.values().length];
                iArr[ActionButtonPosition.TopRight.ordinal()] = 1;
                iArr[ActionButtonPosition.TopLeft.ordinal()] = 2;
                iArr[ActionButtonPosition.BottomRight.ordinal()] = 3;
                iArr[ActionButtonPosition.BottomLeft.ordinal()] = 4;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        ActionButtonPosition(String str) {
            this.f76466a = str;
        }

        public final int getGravity$odeeoSdk_release() {
            int i10 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i10 == 1) {
                return 8388661;
            }
            if (i10 == 2) {
                return 8388659;
            }
            if (i10 == 3) {
                return 8388693;
            }
            if (i10 == 4) {
                return 8388691;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final int getReverseGravity$odeeoSdk_release() {
            int i10 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i10 == 1) {
                return 8388691;
            }
            if (i10 == 2) {
                return 8388693;
            }
            if (i10 == 3) {
                return 8388659;
            }
            if (i10 == 4) {
                return 8388661;
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final String getValue() {
            return this.f76466a;
        }
    }

    public enum ActionButtonType {
        Mute,
        Close,
        None
    }

    public enum AdState {
        NO_ADS,
        LOADING,
        READY
    }

    public enum CloseReason {
        AdCompleted,
        AdExpired,
        UserClose,
        VolumeChanged,
        UserCancel,
        AdRemovedByDev,
        ActivityDestroyed,
        RewardedPopupTimeout,
        Other
    }

    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final Map<ErrorShowReason, String> getErrorShowMessages() {
            return AdUnit.S;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public enum ErrorShowReason {
        NoInternetConnection,
        AnotherAdPlaying,
        AnotherAdSuspended,
        CurrentAdPlaying,
        NoAd,
        SdkNotInitialized,
        GeneralError,
        ExternalAudioSessionPlaying
    }

    public enum PlacementType {
        AudioBannerAd("banner"),
        RewardedAudioBannerAd("rewarded_banner"),
        AudioIconAd("icon"),
        RewardedAudioIconAd("rewarded_icon"),
        DisplayBannerAd("display_banner");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76472a;

        PlacementType(String str) {
            this.f76472a = str;
        }

        @NotNull
        public final String getHeaderValue() {
            return this.f76472a;
        }
    }

    public enum PopUpType {
        IconPopUp("icon_pop_up"),
        BannerPopUp("banner_pop_up");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76474a;

        PopUpType(String str) {
            this.f76474a = str;
        }

        @NotNull
        public final String getValue() {
            return this.f76474a;
        }
    }

    public enum RequestType {
        STANDARD("standard"),
        RETRY("retry"),
        REFRESH(ToolBar.REFRESH);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76476a;

        RequestType(String str) {
            this.f76476a = str;
        }

        @NotNull
        public final String getValue() {
            return this.f76476a;
        }
    }

    public enum RetryDelayType {
        SHORT,
        INTERMEDIATE,
        LONG
    }

    public static abstract class RetryTimer extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f76478a;

        public RetryTimer(long j10) {
            super(j10, 300L);
            this.f76478a = j10 / ((long) 1000);
        }

        public final long getRemainingSeconds() {
            return this.f76478a;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            this.f76478a = j10 / ((long) 1000);
        }

        public final void setRemainingSeconds(long j10) {
            this.f76478a = j10;
        }
    }

    public enum RewardType {
        InLevel("inlevel"),
        EndLevel("endlevel"),
        Undefined(AdError.UNDEFINED_DOMAIN);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76480a;

        RewardType(String str) {
            this.f76480a = str;
        }

        @NotNull
        public final String getValue() {
            return this.f76480a;
        }
    }

    public enum StateChangeReason {
        AdCovered,
        AdUncovered,
        RewardedVolumeMinimum,
        RewardedVolumeIncrease,
        ApplicationInBackground,
        ApplicationInForeground,
        AudioSessionInterruption,
        AudioSessionInterruptionEnd,
        OtherOdeeoPlacementStart,
        OtherOdeeoPlacementEnd,
        AdSuspendedByFunction,
        AdResumedByFunction
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$loadAd$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$loadAd$1", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C40851 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76507a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RequestType f76509c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C40851(RequestType requestType, jc.c<? super C40851> cVar) {
            super(2, cVar);
            this.f76509c = requestType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AdUnit.this.new C40851(this.f76509c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Location lastKnownNetworkLocation;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76507a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!c.isSdkInitializedOrNotifyFailure()) {
                return kotlin.m.f77947a;
            }
            AdUnit.this.a();
            AdUnit.this.setOnResumeCallback$odeeoSdk_release(null);
            AdUnit.this.N = this.f76509c;
            if (AdUnit.this.f76444i.length() == 0) {
                io.odeeo.internal.w1.b.f76269a.w("Unable to create AdUnit with " + AdUnit.this.getAdRequestType$odeeoSdk_release() + ". PlacementID should not be empty.");
                return kotlin.m.f77947a;
            }
            Ref$DoubleRef ref$DoubleRef = new Ref$DoubleRef();
            Ref$DoubleRef ref$DoubleRef2 = new Ref$DoubleRef();
            Activity activity = AdUnit.this.getActivityRef$odeeoSdk_release().get();
            if (activity != null) {
                io.odeeo.internal.k2.o oVar = io.odeeo.internal.k2.o.f72891a;
                if (oVar.isAnyLocationProviderEnabled(activity) && (lastKnownNetworkLocation = oVar.getLastKnownNetworkLocation(activity)) != null) {
                    ref$DoubleRef.element = lastKnownNetworkLocation.getLatitude();
                    ref$DoubleRef2.element = lastKnownNetworkLocation.getLongitude();
                }
            }
            AdUnit.this.setCurrentState$odeeoSdk_release(AdState.LOADING);
            io.odeeo.internal.c.c cVar = (io.odeeo.internal.c.c) BuildersKt__BuildersKt.runBlocking$default(null, new AdUnit$loadAd$1$requestData$1(AdUnit.this, this.f76509c, ref$DoubleRef, ref$DoubleRef2, null), 1, null);
            if (cVar instanceof io.odeeo.internal.c.a) {
                io.odeeo.internal.w1.b.f76269a.d("Unable to create request data. Waiting for initialization before making request", (Throwable) ((io.odeeo.internal.c.a) cVar).getError());
            }
            AdUnit adUnit = AdUnit.this;
            if (cVar instanceof io.odeeo.internal.c.b) {
                AdLoader.m8217loadgfFLLNU$default(adUnit.getAdLoader$odeeoSdk_release(), (BidRequestData) ((io.odeeo.internal.c.b) cVar).getValue(), adUnit.getAdRequestType$odeeoSdk_release(), adUnit.f76444i, null, 8, null);
                if (adUnit.getAdRequestType$odeeoSdk_release().isRewardedAd()) {
                    adUnit.getImageController$odeeoSdk_release().loadImage(adUnit.getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getRewardInlevelPopup(), PopUpType.IconPopUp);
                    adUnit.getImageController$odeeoSdk_release().loadImage(adUnit.getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getRewardEndlevelPopup(), PopUpType.BannerPopUp);
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C40851) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$resumeAd$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$resumeAd$1", f = "AdUnit.kt", i = {}, l = {1331}, m = "invokeSuspend", n = {}, s = {})
    public static final class C40861 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76537a;

        /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$resumeAd$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$resumeAd$1$1", f = "AdUnit.kt", i = {}, l = {1347}, m = "invokeSuspend", n = {}, s = {})
        public static final class C10541 extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f76539a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AdUnit f76540b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10541(AdUnit adUnit, jc.c<? super C10541> cVar) {
                super(2, cVar);
                this.f76540b = adUnit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new C10541(this.f76540b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                io.odeeo.internal.l2.j rootViewChecker$odeeoSdk_release;
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f76539a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AdUnit adUnit = this.f76540b;
                    if (c.checkDateExpire$default(adUnit, adUnit.getAdExpireDate$odeeoSdk_release(), null, 0L, 6, null) || !this.f76540b.isSuspended$odeeoSdk_release()) {
                        io.odeeo.internal.w1.b.f76269a.d("The ad placement you are trying to resume is not suspended or it has expired");
                        return kotlin.m.f77947a;
                    }
                    AdUnitBase<?> adUnit$odeeoSdk_release = this.f76540b.getAdUnit$odeeoSdk_release();
                    if (adUnit$odeeoSdk_release != null) {
                        AdUnit adUnit2 = this.f76540b;
                        adUnit$odeeoSdk_release.resume(StateChangeReason.AdResumedByFunction);
                        adUnit$odeeoSdk_release.showAdView();
                        AdPlaybackStateManager.INSTANCE.resumeAd(adUnit2.getAdRequestType$odeeoSdk_release());
                        adUnit2.sendInternalTrackingEvent$odeeoSdk_release(p.B);
                        boolean zIsCurrentlyCovered = false;
                        adUnit2.setSuspended$odeeoSdk_release(false);
                        adUnit$odeeoSdk_release.checkIsVolumeReachedMinimum();
                        AdUnitBase<?> adUnit$odeeoSdk_release2 = adUnit2.getAdUnit$odeeoSdk_release();
                        if (adUnit$odeeoSdk_release2 != null && (rootViewChecker$odeeoSdk_release = adUnit$odeeoSdk_release2.getRootViewChecker$odeeoSdk_release()) != null) {
                            zIsCurrentlyCovered = rootViewChecker$odeeoSdk_release.isCurrentlyCovered();
                        }
                        this.f76539a = 1;
                        if (adUnit2.processCoverageStatus$odeeoSdk_release(zIsCurrentlyCovered, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return kotlin.m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((C10541) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }
        }

        public C40861(jc.c<? super C40861> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AdUnit.this.new C40861(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76537a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.r0 oDEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release = OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release();
                C10541 c10541 = new C10541(AdUnit.this, null);
                this.f76537a = 1;
                if (BuildersKt.withContext(oDEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release, c10541, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C40861) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$suspendAd$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$suspendAd$1", f = "AdUnit.kt", i = {}, l = {1315}, m = "invokeSuspend", n = {}, s = {})
    public static final class C40871 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76572a;

        /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$suspendAd$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$suspendAd$1$1", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C10551 extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f76574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AdUnit f76575b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10551(AdUnit adUnit, jc.c<? super C10551> cVar) {
                super(2, cVar);
                this.f76575b = adUnit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new C10551(this.f76575b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f76574a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AdUnitBase<?> adUnit$odeeoSdk_release = this.f76575b.getAdUnit$odeeoSdk_release();
                if (adUnit$odeeoSdk_release != null) {
                    AdUnit adUnit = this.f76575b;
                    adUnit$odeeoSdk_release.pause(StateChangeReason.AdSuspendedByFunction);
                    adUnit$odeeoSdk_release.suspendAdView$odeeoSdk_release();
                    AdPlaybackStateManager.INSTANCE.suspendAd(adUnit.getAdRequestType$odeeoSdk_release());
                    adUnit.sendInternalTrackingEvent$odeeoSdk_release(p.A);
                    adUnit.setSuspended$odeeoSdk_release(true);
                }
                return kotlin.m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((C10551) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }
        }

        public C40871(jc.c<? super C40871> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AdUnit.this.new C40871(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76572a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.r0 oDEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release = OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release();
                C10551 c10551 = new C10551(AdUnit.this, null);
                this.f76572a = 1;
                if (BuildersKt.withContext(oDEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release, c10551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C40871) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdUnit(@NotNull Activity activity, @NotNull io.odeeo.internal.v1.b adRequestType, @NotNull String placementId) {
        this(activity, adRequestType, placementId, RewardType.Undefined, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getActivityRef$odeeoSdk_release$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getComponentCallbacks2$odeeoSdk_release$annotations() {
    }

    public static /* synthetic */ void getMainThreadExecutor$odeeoSdk_release$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void isBeingDestroyed$odeeoSdk_release$annotations() {
    }

    public static /* synthetic */ void setRewardedPopupIconPosition$odeeoSdk_release$default(AdUnit adUnit, AdPosition.IconPosition iconPosition, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        adUnit.setRewardedPopupIconPosition$odeeoSdk_release(iconPosition, i10, i11);
    }

    public final void a(AdInfo adInfo) throws InterruptedException {
        io.odeeo.internal.i1.c cVarM8191getPlacementConfig00XPtyU = io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(this.f76444i);
        io.odeeo.internal.c1.b.f70755b.setAdFrequencyMillis$odeeoSdk_release(Math.max(cVarM8191getPlacementConfig00XPtyU.getPlacementAdFrequencyMillis(), ((long) getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getAppConfig().getAdFrequency()) * 1000));
        setUpPlacementConfig$odeeoSdk_release(cVarM8191getPlacementConfig00XPtyU);
        loadAd$odeeoSdk_release(adInfo);
    }

    public final Object b(jc.c<? super kotlin.m> cVar) {
        if (!isAdAvailable()) {
            logAndNotifyFailure$odeeoSdk_release("Ad is not available for showing yet. Use isAdAvailable() to check availability", ErrorShowReason.GeneralError);
        } else {
            if (getAdUnit$odeeoSdk_release() == null) {
                Activity activity = getActivityRef$odeeoSdk_release().get();
                if (activity == null) {
                    logAndNotifyFailure$odeeoSdk_release("Activity reference is null", ErrorShowReason.GeneralError);
                    return kotlin.m.f77947a;
                }
                io.odeeo.internal.d.o oVarBuildExoPlayer$odeeoSdk_release = getAdUnitBaseFactory$odeeoSdk_release().buildExoPlayer$odeeoSdk_release();
                Resources resources = activity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "activity.resources");
                Object objExecuteAdShowing$odeeoSdk_release = executeAdShowing$odeeoSdk_release(oVarBuildExoPlayer$odeeoSdk_release, createOdeeoViewModel$odeeoSdk_release(resources), cVar);
                return objExecuteAdShowing$odeeoSdk_release == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objExecuteAdShowing$odeeoSdk_release : kotlin.m.f77947a;
            }
            logAndNotifyFailure$odeeoSdk_release("Current ad already playing", ErrorShowReason.CurrentAdPlaying);
        }
        return kotlin.m.f77947a;
    }

    @NotNull
    public final e buildAudioAd$odeeoSdk_release(@NotNull io.odeeo.internal.c1.f adViewModel, @NotNull io.odeeo.internal.d.o player) {
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        Intrinsics.checkNotNullParameter(player, "player");
        io.odeeo.internal.f1.b bVar = new io.odeeo.internal.f1.b(player, adViewModel, this.f76442g);
        io.odeeo.internal.i1.c cVarM8191getPlacementConfig00XPtyU = io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(this.f76444i);
        return new e(bVar, adViewModel, getOdeeoAudioManager$odeeoSdk_release(), this.P, getEventTrackingManager$odeeoSdk_release(), this.f76443h, cVarM8191getPlacementConfig00XPtyU.getEnforceAudibility(), cVarM8191getPlacementConfig00XPtyU.getAudibilityEnforcementVolume(), new oc.a() { // from class: io.odeeo.sdk.AdUnit$buildAudioAd$1
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final Boolean invoke() {
                io.odeeo.internal.l2.j rootViewChecker$odeeoSdk_release;
                AdUnitBase<?> adUnit$odeeoSdk_release = this.f76482a.getAdUnit$odeeoSdk_release();
                return Boolean.valueOf((adUnit$odeeoSdk_release == null || (rootViewChecker$odeeoSdk_release = adUnit$odeeoSdk_release.getRootViewChecker$odeeoSdk_release()) == null) ? false : rootViewChecker$odeeoSdk_release.isCurrentlyCovered());
            }
        }, getOdeeoSDKParameters$odeeoSdk_release(), new oc.a() { // from class: io.odeeo.sdk.AdUnit$buildAudioAd$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.f76483a.isSuspended$odeeoSdk_release());
            }
        });
    }

    public final LifecycleOwner c() {
        ComponentCallbacks2 componentCallbacks2 = (Activity) this.f76442g.get();
        return componentCallbacks2 instanceof LifecycleOwner ? (LifecycleOwner) componentCallbacks2 : this.K;
    }

    public final void cancelLifecycleSubscription$odeeoSdk_release() {
        Job job = this.f76441f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f76441f = null;
    }

    public final boolean checkInternetConnection$odeeoSdk_release() {
        NetworkInfo activeNetworkInfo = getConnectivityManager$odeeoSdk_release().getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isConnectedOrConnecting();
    }

    public final void createAutoRefreshTimer$odeeoSdk_release() throws InterruptedException {
        int longRetryDelay;
        io.odeeo.internal.i1.b globalConfig = getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig();
        RetryDelayType retryDelayType = this.f76458w;
        if (retryDelayType == RetryDelayType.SHORT) {
            if (this.f76460y <= globalConfig.getShortRetryAmount()) {
                longRetryDelay = globalConfig.getShortRetryDelay();
            } else {
                this.f76458w = RetryDelayType.INTERMEDIATE;
                longRetryDelay = globalConfig.getIntermediateRetryDelay();
            }
        } else if (retryDelayType != RetryDelayType.INTERMEDIATE) {
            longRetryDelay = globalConfig.getLongRetryDelay();
        } else if (this.f76460y - globalConfig.getShortRetryAmount() <= globalConfig.getIntermediateRetryAmount()) {
            longRetryDelay = globalConfig.getIntermediateRetryDelay();
        } else {
            this.f76458w = RetryDelayType.LONG;
            longRetryDelay = globalConfig.getLongRetryDelay();
        }
        io.odeeo.internal.w1.b.f76269a.i("There is no ad to display. We will retry to request an ad in " + longRetryDelay + " sec. Detected device volume: " + OdeeoSDK.getDeviceVolumeLevel() + ". Detected request country: " + getOdeeoSDKParameters$odeeoSdk_release().getPersonalInfo().getCountry$odeeoSdk_release() + '.');
        a(this, longRetryDelay, null, 2, null);
    }

    @NotNull
    public final io.odeeo.internal.c1.f createOdeeoViewModel$odeeoSdk_release(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new io.odeeo.internal.c1.f(new WeakReference(c()), this.f76456u, resources);
    }

    @Nullable
    public final io.odeeo.internal.l2.j createRootChecker$odeeoSdk_release() {
        AdUnitBase<?> adUnitBase = this.f76455t;
        if (adUnitBase == null) {
            return null;
        }
        PopupWindow popupWindow$odeeoSdk_release = adUnitBase.getPopupWindow$odeeoSdk_release();
        Intrinsics.checkNotNull(popupWindow$odeeoSdk_release);
        return new io.odeeo.internal.l2.j(popupWindow$odeeoSdk_release, adUnitBase.getAdView$odeeoSdk_release());
    }

    public final void d() {
        Job job = this.f76440e;
        if (job != null && job.isActive()) {
            return;
        }
        this.f76440e = BuildersKt__Builders_commonKt.launch$default(this.f76439d, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$handleExpiredAdBidrequest$1(this, null), 2, null);
    }

    public final void e() {
        this.H.applyConfigColors(io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(this.f76444i));
    }

    @Nullable
    public final Object executeAdShowing$odeeoSdk_release(@NotNull io.odeeo.internal.d.o oVar, @NotNull io.odeeo.internal.c1.f fVar, @NotNull jc.c<? super kotlin.m> cVar) {
        io.odeeo.internal.i1.c cVarM8191getPlacementConfig00XPtyU = io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(this.f76444i);
        setStartedPlaying$odeeoSdk_release(true);
        return BuildersKt.withContext(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), new AdUnit$executeAdShowing$2(this, cVarM8191getPlacementConfig00XPtyU, oVar, fVar, null), cVar);
    }

    public final void executeAdShowingInternal$odeeoSdk_release(@NotNull jc.c<? super kotlin.m> cont, @NotNull io.odeeo.internal.d.o player, @NotNull io.odeeo.internal.c1.f odeeoViewModel, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(cont, "cont");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(odeeoViewModel, "odeeoViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        e();
        AdUnitBase<?> adUnitBaseA = a(player, odeeoViewModel, activity, provideHandlePageLoadFun$odeeoSdk_release(cont));
        this.f76455t = adUnitBaseA;
        if (adUnitBaseA != null) {
            getVisualizationManager$odeeoSdk_release().applyTo(adUnitBaseA);
        }
        AdUnitBase<?> adUnitBase = this.f76455t;
        if (adUnitBase != null) {
            adUnitBase.play();
        }
        this.f76453r.startCountingPacingTime$odeeoSdk_release();
        AdPlaybackStateManager.INSTANCE.addAdUnitType$odeeoSdk_release(this.f76443h);
    }

    public final boolean f() {
        if (!this.f76448m) {
            AdUnitBase<?> adUnitBase = this.f76455t;
            if (!(adUnitBase == null ? true : adUnitBase.isPausedWhenReady$odeeoSdk_release())) {
                return true;
            }
        }
        return false;
    }

    public final void flagForDestruction$odeeoSdk_release() {
        this.f76436a = true;
    }

    @NotNull
    public final ActionButtonType getActionButtonType$odeeoSdk_release() {
        return this.I;
    }

    @NotNull
    public final Application.ActivityLifecycleCallbacks getActivityLifecycleListener$odeeoSdk_release() {
        return new Application.ActivityLifecycleCallbacks() { // from class: io.odeeo.sdk.AdUnit$getActivityLifecycleListener$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity == this.f76493a.getActivityRef$odeeoSdk_release().get()) {
                    BuildersKt__Builders_commonKt.launch$default(this.f76493a.getAdUnitScope$odeeoSdk_release(), OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$getActivityLifecycleListener$1$onActivityCreated$1(this.f76493a, null), 2, null);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity == this.f76493a.getActivityRef$odeeoSdk_release().get()) {
                    AdUnitBase<?> adUnit$odeeoSdk_release = this.f76493a.getAdUnit$odeeoSdk_release();
                    if (adUnit$odeeoSdk_release != null) {
                        adUnit$odeeoSdk_release.onApplicationDestroy();
                    }
                    this.f76493a.K.onDestroyed();
                    this.f76493a.release$odeeoSdk_release();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity != this.f76493a.getActivityRef$odeeoSdk_release().get()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(this.f76493a.getAdUnitScope$odeeoSdk_release(), OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$getActivityLifecycleListener$1$onActivityResumed$1(this.f76493a, null), 2, null);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity == this.f76493a.getActivityRef$odeeoSdk_release().get()) {
                    BuildersKt__Builders_commonKt.launch$default(this.f76493a.getAdUnitScope$odeeoSdk_release(), OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$getActivityLifecycleListener$1$onActivityStarted$1(this.f76493a, null), 2, null);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
    }

    @NotNull
    public final WeakReference<Activity> getActivityRef$odeeoSdk_release() {
        return this.f76442g;
    }

    @NotNull
    public final kotlinx.coroutines.s getAdExpireCheckScope$odeeoSdk_release() {
        return this.f76439d;
    }

    @Nullable
    public final Date getAdExpireDate$odeeoSdk_release() {
        return this.f76457v;
    }

    @Nullable
    public final Job getAdExpireJob$odeeoSdk_release() {
        return this.f76440e;
    }

    @NotNull
    public final AdInfo getAdInfo$odeeoSdk_release() {
        return this.f76456u;
    }

    @Nullable
    public final AdListener getAdListener$odeeoSdk_release() {
        return this.f76445j;
    }

    @NotNull
    public final AdLoader getAdLoader$odeeoSdk_release() {
        AdLoader adLoader = this.adLoader;
        if (adLoader != null) {
            return adLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adLoader");
        return null;
    }

    @NotNull
    public final io.odeeo.internal.v1.b getAdRequestType$odeeoSdk_release() {
        return this.f76443h;
    }

    @Nullable
    public final AdUnitBase<?> getAdUnit$odeeoSdk_release() {
        return this.f76455t;
    }

    @NotNull
    public final b getAdUnitBaseFactory$odeeoSdk_release() {
        b bVar = this.adUnitBaseFactory;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adUnitBaseFactory");
        return null;
    }

    @NotNull
    public final kotlinx.coroutines.s getAdUnitScope$odeeoSdk_release() {
        return this.f76438c;
    }

    @NotNull
    public final io.odeeo.internal.y1.a getAvailabilityCallback$odeeoSdk_release() {
        io.odeeo.internal.y1.a aVar = this.availabilityCallback;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("availabilityCallback");
        return null;
    }

    @Nullable
    public final ComponentCallbacks2 getComponentCallbacks2$odeeoSdk_release() {
        return this.M;
    }

    @NotNull
    public final ConnectivityManager getConnectivityManager$odeeoSdk_release() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
        return null;
    }

    @NotNull
    public final RetryDelayType getCurrentRetryDelayType$odeeoSdk_release() {
        return this.f76458w;
    }

    @NotNull
    public final AdState getCurrentState$odeeoSdk_release() {
        return this.G;
    }

    @NotNull
    public final io.odeeo.internal.c2.e getEventTrackingManager$odeeoSdk_release() {
        io.odeeo.internal.c2.e eVar = this.eventTrackingManager;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventTrackingManager");
        return null;
    }

    @NotNull
    public final io.odeeo.internal.f2.a getGenerateBidRequestDataUseCase$odeeoSdk_release() {
        io.odeeo.internal.f2.a aVar = this.generateBidRequestDataUseCase;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("generateBidRequestDataUseCase");
        return null;
    }

    @NotNull
    public final io.odeeo.internal.x1.l getImageController$odeeoSdk_release() {
        io.odeeo.internal.x1.l lVar = this.imageController;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageController");
        return null;
    }

    public final int getLastErrorCode$odeeoSdk_release() {
        return this.B;
    }

    @NotNull
    public final n getMActivityListener$odeeoSdk_release() {
        return this.P;
    }

    @NotNull
    public final Executor getMainThreadExecutor$odeeoSdk_release() {
        Executor executor = this.mainThreadExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainThreadExecutor");
        return null;
    }

    @NotNull
    public final C4089r getOdeeoAudioManager$odeeoSdk_release() {
        C4089r c4089r = this.odeeoAudioManager;
        if (c4089r != null) {
            return c4089r;
        }
        Intrinsics.throwUninitializedPropertyAccessException("odeeoAudioManager");
        return null;
    }

    @NotNull
    public final io.odeeo.internal.h1.h getOdeeoSDKParameters$odeeoSdk_release() {
        io.odeeo.internal.h1.h hVar = this.odeeoSDKParameters;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("odeeoSDKParameters");
        return null;
    }

    @Nullable
    public final oc.a getOnResumeCallback$odeeoSdk_release() {
        return this.D;
    }

    @Nullable
    public final AdPosition getPopupPosition$odeeoSdk_release() {
        return this.f76454s.getPopupPosition(this.f76452q.getValue());
    }

    @NotNull
    public final g getPositionManager$odeeoSdk_release() {
        return this.f76454s;
    }

    @Nullable
    public final RetryTimer getProgressTick$odeeoSdk_release() {
        return this.f76461z;
    }

    @Nullable
    public final Job getRemoveAdJob$odeeoSdk_release() {
        return this.F;
    }

    public final int getRetryAmount$odeeoSdk_release() {
        return this.f76460y;
    }

    @NotNull
    public final RetryTimer getRetryTimer$odeeoSdk_release(final long j10, @NotNull final oc.a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new RetryTimer(j10, callback) { // from class: io.odeeo.sdk.AdUnit$getRetryTimer$1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f76501b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.a f76502c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(j10);
                this.f76501b = j10;
                this.f76502c = callback;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.f76502c.invoke();
            }
        };
    }

    @NotNull
    public final x getRewardedData$odeeoSdk_release() {
        return this.f76437b;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<PopUpType> getRewardedPopUpType$odeeoSdk_release() {
        return this.f76452q;
    }

    @Nullable
    public final Job getShowAdJob$odeeoSdk_release() {
        return this.E;
    }

    @NotNull
    public final i getVisualizationManager$odeeoSdk_release() {
        return this.H;
    }

    public final boolean getWasCovered$odeeoSdk_release() {
        return this.C;
    }

    public final void handleWindowFocusChanged$odeeoSdk_release(boolean z10) {
        if (z10 && this.f76447l && !getOdeeoAudioManager$odeeoSdk_release().isMuteEnabled()) {
            getOdeeoAudioManager$odeeoSdk_release().requestAudioFocus$odeeoSdk_release();
        }
    }

    public final void init$odeeoSdk_release() {
        kotlinx.coroutines.s sVar = this.f76438c;
        OdeeoSDK odeeoSDK = OdeeoSDK.INSTANCE;
        BuildersKt__Builders_commonKt.launch$default(sVar, odeeoSDK.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$init$1(this, null), 2, null);
        Activity activity = this.f76442g.get();
        if (activity == null || io.odeeo.internal.k2.e.f72877a.isChromeBook(activity)) {
            io.odeeo.internal.w1.b.f76269a.i("ChromeOS is not supported, dummy initialization. Ads are not available");
            initDi$odeeoSdk_release();
        } else {
            odeeoSDK.addAdUnit$odeeoSdk_release(this);
            if (OdeeoSDK.isInitialized()) {
                loadAd(RequestType.STANDARD);
            }
        }
    }

    public final void initDi$odeeoSdk_release() {
        OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getAppComponent$odeeoSdk_release().inject(this);
        if (this.H.getVisualizationData().getSizeIcon().isSetByUser() || this.odeeoSDKParameters == null) {
            return;
        }
        i iVar = this.H;
        iVar.setVisualizationData(h.copy$default(iVar.getVisualizationData(), null, null, null, null, new io.odeeo.internal.h1.d(Integer.valueOf(getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getDefaultIconSize())), 15, null));
    }

    public final void invokeOnResumeCallback$odeeoSdk_release() {
        oc.a aVar = this.D;
        if (aVar != null) {
            aVar.invoke();
        }
        this.D = null;
    }

    public final boolean isAdAvailable() {
        if (this.f76447l || this.G != AdState.READY) {
            return false;
        }
        if (!c.checkDateExpire$default(this, this.f76457v, null, 0L, 6, null)) {
            return true;
        }
        io.odeeo.internal.w1.b.f76269a.d("Ad expired and is now unavailable. Requesting another one.");
        d();
        return false;
    }

    public final boolean isAdCached() {
        return this.G == AdState.READY;
    }

    public final boolean isBeingDestroyed$odeeoSdk_release() {
        return this.f76436a;
    }

    public final boolean isPlaying$odeeoSdk_release() {
        AdUnitBase<?> adUnitBase = this.f76455t;
        if (adUnitBase == null) {
            return false;
        }
        return adUnitBase.isPlaying();
    }

    public final boolean isStartedPlaying$odeeoSdk_release() {
        return this.f76447l;
    }

    public final boolean isSuspended$odeeoSdk_release() {
        return this.f76448m;
    }

    public final void loadAd(@NotNull RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        BuildersKt__Builders_commonKt.launch$default(this.f76438c, null, null, new C40851(requestType, null), 3, null);
    }

    public final void loadAd$odeeoSdk_release(@NotNull AdInfo ad2) throws InterruptedException {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        a();
        this.B = 0;
        Activity activity = this.f76442g.get();
        if (ad2.getUrl$odeeoSdk_release().length() == 0) {
            onLoadError$odeeoSdk_release(8004);
            return;
        }
        int i10 = this.f76446k ? ERROR_LOAD_AFTER_RELEASE : activity == null ? 8003 : !io.odeeo.internal.k2.r.f72921a.isNetworkConnected(activity) ? 8054 : 0;
        if (i10 != 0) {
            onLoadError$odeeoSdk_release(i10);
            return;
        }
        this.f76456u = ad2;
        this.f76457v = Calendar.getInstance().getTime();
        if (this.f76447l) {
            return;
        }
        this.f76459x = 0L;
        this.f76460y = 0;
        this.f76458w = RetryDelayType.SHORT;
        if (this.f76453r.isPacingTimeElapsed$odeeoSdk_release()) {
            setReadyState$odeeoSdk_release();
        } else {
            setTimerWithDelay$odeeoSdk_release(this.f76453r.getPacingRemainingTime$odeeoSdk_release(), new oc.a() { // from class: io.odeeo.sdk.AdUnit.loadAd.2
                {
                    super(0);
                }

                @Override // oc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m8212invoke();
                    return kotlin.m.f77947a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m8212invoke() {
                    AdUnit.this.setReadyState$odeeoSdk_release();
                }
            });
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void loadAdIfEligible$odeeoSdk_release(@NotNull RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (this.f76447l || this.G != AdState.NO_ADS || this.f76436a) {
            return;
        }
        loadAd(requestType);
    }

    public final void logAndNotifyFailure$odeeoSdk_release(@NotNull String message, @NotNull ErrorShowReason reason) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(reason, "reason");
        io.odeeo.internal.w1.b.f76269a.w(message + ". Ad showing with placement " + this.f76444i + " is failed");
        AdListener adListener = this.f76445j;
        if (adListener == null) {
            return;
        }
        adListener.onShowFailed(this.f76444i, reason, S.get(reason));
    }

    public final void onLoadError$odeeoSdk_release(int i10) throws InterruptedException {
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        Activity activity = this.f76442g.get();
        if (activity == null) {
            return;
        }
        if (!rVar.isNetworkConnected(activity)) {
            io.odeeo.internal.w1.b.f76269a.w("Network not available, please check your internet connection");
            i10 = 8054;
        }
        this.B = i10;
        if (i10 == 8004) {
            this.G = AdState.NO_ADS;
            this.f76460y++;
            createAutoRefreshTimer$odeeoSdk_release();
        }
    }

    public final void onPause() {
        io.odeeo.internal.w1.b.f76269a.d("onPause ad unit");
        getMainThreadExecutor$odeeoSdk_release().execute(new Runnable() { // from class: io.odeeo.sdk.b0
            @Override // java.lang.Runnable
            public final void run() {
                AdUnit.b(this.f76692a);
            }
        });
    }

    public final void onResume() {
        io.odeeo.internal.w1.b.f76269a.d("onResume ad unit");
        AdUnitBase<?> adUnitBase = this.f76455t;
        if ((adUnitBase != null && adUnitBase.isCurrentlyCovered$odeeoSdk_release()) || this.f76448m) {
            return;
        }
        getMainThreadExecutor$odeeoSdk_release().execute(new Runnable() { // from class: io.odeeo.sdk.a0
            @Override // java.lang.Runnable
            public final void run() {
                AdUnit.c(this.f76655a);
            }
        });
    }

    @VisibleForTesting(otherwise = 2)
    public final void processConfigurationChange$odeeoSdk_release() {
        final AdUnitBase<?> adUnitBase = this.f76455t;
        if (adUnitBase == null) {
            return;
        }
        if (getAdRequestType$odeeoSdk_release().isIconAd()) {
            final View rootView$odeeoSdk_release = adUnitBase.getRootView$odeeoSdk_release();
            io.odeeo.internal.k2.k.doOnApplyWindowInsets(rootView$odeeoSdk_release, new oc.p() { // from class: io.odeeo.sdk.AdUnit$processConfigurationChange$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // oc.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((View) obj, (WindowInsetsCompat) obj2);
                    return kotlin.m.f77947a;
                }

                public final void invoke(@NotNull View noName_0, @NotNull WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    adUnitBase.updateIconPosition(this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getIconPosition(), this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getRewardedIconPopupPosition() != null ? this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getRewardedIconPopupPosition() : this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getIconPosition(), this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getIconXOffset(), this.f76520a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getIconYOffset(), rootView$odeeoSdk_release.getWidth(), rootView$odeeoSdk_release.getHeight(), insets);
                }
            });
        } else {
            final View rootView$odeeoSdk_release2 = adUnitBase.getRootView$odeeoSdk_release();
            io.odeeo.internal.k2.k.doOnApplyWindowInsets(rootView$odeeoSdk_release2, new oc.p() { // from class: io.odeeo.sdk.AdUnit$processConfigurationChange$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // oc.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((View) obj, (WindowInsetsCompat) obj2);
                    return kotlin.m.f77947a;
                }

                public final void invoke(@NotNull View noName_0, @NotNull WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    adUnitBase.updateBannerPosition(this.f76523a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getBannerPosition(), this.f76523a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getRewardedBannerPopupPosition() != null ? this.f76523a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getRewardedBannerPopupPosition() : this.f76523a.getPositionManager$odeeoSdk_release().getPositionData$odeeoSdk_release().getBannerPosition(), rootView$odeeoSdk_release2.getWidth(), rootView$odeeoSdk_release2.getHeight(), insets);
                }
            });
        }
    }

    @Nullable
    public final Object processCoverageStatus$odeeoSdk_release(boolean z10, @NotNull jc.c<? super kotlin.m> cVar) {
        AdUnitBase<?> adUnit$odeeoSdk_release = getAdUnit$odeeoSdk_release();
        if (adUnit$odeeoSdk_release == null) {
            return kotlin.m.f77947a;
        }
        Object objWithContext = BuildersKt.withContext(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), new AdUnit$processCoverageStatus$2(z10, this, adUnit$odeeoSdk_release, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @NotNull
    public final oc.a provideHandlePageLoadFun$odeeoSdk_release(@NotNull final jc.c<? super kotlin.m> cont) {
        Intrinsics.checkNotNullParameter(cont, "cont");
        return new oc.a() { // from class: io.odeeo.sdk.AdUnit$provideHandlePageLoadFun$1

            /* JADX INFO: renamed from: io.odeeo.sdk.AdUnit$provideHandlePageLoadFun$1$1, reason: invalid class name */
            @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$provideHandlePageLoadFun$1$1", f = "AdUnit.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f76532a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ jc.c<kotlin.m> f76533b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass1(jc.c<? super kotlin.m> cVar, jc.c<? super AnonymousClass1> cVar2) {
                    super(2, cVar2);
                    this.f76533b = cVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                    return new AnonymousClass1(this.f76533b, cVar);
                }

                /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(1:5)(2:6|7))(4:8|(2:10|(1:12))|17|18)|19|13|17|18) */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
                
                    r4 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
                
                    io.odeeo.internal.w1.a.C1045a.w$default(io.odeeo.internal.w1.b.f76269a, r4, null, 2, null);
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                    /*
                        r3 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                        int r1 = r3.f76532a
                        r2 = 1
                        if (r1 == 0) goto L17
                        if (r1 != r2) goto Lf
                        kotlin.ResultKt.throwOnFailure(r4)
                        goto L31
                    Lf:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r0)
                        throw r4
                    L17:
                        kotlin.ResultKt.throwOnFailure(r4)
                        jc.c<kotlin.m> r4 = r3.f76533b
                        kotlin.coroutines.CoroutineContext r4 = r4.getContext()
                        boolean r4 = kotlinx.coroutines.JobKt.isActive(r4)
                        if (r4 == 0) goto L47
                        r3.f76532a = r2
                        r1 = 500(0x1f4, double:2.47E-321)
                        java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r1, r3)
                        if (r4 != r0) goto L31
                        return r0
                    L31:
                        jc.c<kotlin.m> r4 = r3.f76533b     // Catch: java.lang.Exception -> L3f
                        kotlin.Result$a r0 = kotlin.Result.f77513a     // Catch: java.lang.Exception -> L3f
                        kotlin.m r0 = kotlin.m.f77947a     // Catch: java.lang.Exception -> L3f
                        java.lang.Object r0 = kotlin.Result.m8231constructorimpl(r0)     // Catch: java.lang.Exception -> L3f
                        r4.resumeWith(r0)     // Catch: java.lang.Exception -> L3f
                        goto L47
                    L3f:
                        r4 = move-exception
                        io.odeeo.internal.w1.b r0 = io.odeeo.internal.w1.b.f76269a
                        r1 = 2
                        r2 = 0
                        io.odeeo.internal.w1.a.C1045a.w$default(r0, r4, r2, r1, r2)
                    L47:
                        kotlin.m r4 = kotlin.m.f77947a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.AdUnit$provideHandlePageLoadFun$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // oc.p
                @Nullable
                public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                    return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8213invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8213invoke() {
                BuildersKt__Builders_commonKt.launch$default(this.f76530a.getAdUnitScope$odeeoSdk_release(), null, null, new AnonymousClass1(cont, null), 3, null);
            }
        };
    }

    public final void release$odeeoSdk_release() {
        io.odeeo.internal.w1.b.f76269a.d("release");
        if (c.isSdkInitializedOrNotifyFailure()) {
            b();
            cancelLifecycleSubscription$odeeoSdk_release();
            this.D = null;
            this.f76445j = null;
            this.f76446k = true;
            if (this.adLoader != null) {
                getAdLoader$odeeoSdk_release().forceCancelledStatus();
            }
            AdUnitBase<?> adUnitBase = this.f76455t;
            if (adUnitBase != null) {
                adUnitBase.releaseAudioAd$odeeoSdk_release();
            }
            CoroutineScopeKt.cancel$default(this.f76438c, null, 1, null);
            CoroutineScopeKt.cancel$default(this.f76439d, null, 1, null);
            this.f76436a = false;
        }
    }

    public final void removeAd$odeeoSdk_release() {
        if (c.isSdkInitializedOrNotifyFailure()) {
            Job job = this.F;
            if (job != null && job.isActive()) {
                io.odeeo.internal.w1.b.f76269a.d("removeAd already in progress. Ignoring duplicate call.");
            } else {
                this.F = BuildersKt__Builders_commonKt.launch$default(this.f76438c, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$removeAd$1(this, null), 2, null);
            }
        }
    }

    public final void resetCurrentRetryRequestType$odeeoSdk_release() {
        this.N = RequestType.STANDARD;
    }

    public final void resumeAd() {
        io.odeeo.internal.w1.b.f76269a.d("resumeAd");
        BuildersKt__Builders_commonKt.launch$default(this.f76438c, null, null, new C40861(null), 3, null);
    }

    public final void runRootViewChecker$odeeoSdk_release() {
        AdUnitBase<?> adUnitBase = this.f76455t;
        if (adUnitBase == null) {
            return;
        }
        io.odeeo.internal.l2.j rootViewChecker$odeeoSdk_release = adUnitBase.getRootViewChecker$odeeoSdk_release();
        if (rootViewChecker$odeeoSdk_release != null) {
            rootViewChecker$odeeoSdk_release.observeAdViewCoverageStatus();
        }
        BuildersKt__Builders_commonKt.launch$default(adUnitBase.getCoroutineScope$odeeoSdk_release(), OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$runRootViewChecker$1(adUnitBase, this, null), 2, null);
    }

    public final void sendInternalTrackingEvent$odeeoSdk_release(@NotNull p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        io.odeeo.internal.c2.e eventTrackingManager$odeeoSdk_release = getEventTrackingManager$odeeoSdk_release();
        String trackingEventApi = getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getTrackingEventApi();
        String strEventId = event.eventId();
        String trackingEventPayload$odeeoSdk_release = this.f76456u.getTrackingEventPayload$odeeoSdk_release();
        Integer numValueOf = Integer.valueOf(event.getCode());
        Float fValueOf = Float.valueOf(io.odeeo.internal.k2.j.roundTwo(OdeeoSDK.getDeviceVolumeLevel()));
        io.odeeo.internal.c2.d dVar = io.odeeo.internal.c2.d.f70787a;
        AdUnitBase<?> adUnitBase = this.f76455t;
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(eventTrackingManager$odeeoSdk_release, new io.odeeo.internal.c2.b(trackingEventApi, new io.odeeo.internal.c2.c(strEventId, trackingEventPayload$odeeoSdk_release, numValueOf, null, null, null, fValueOf, null, null, 0L, dVar.map(event, adUnitBase == null ? false : adUnitBase.getAudibilityEnforced(), this.f76443h.isRewardedAd()), null, null, 7096, null)), null, 2, null);
    }

    public final void setActionButtonType$odeeoSdk_release(@NotNull ActionButtonType actionButtonType) {
        Intrinsics.checkNotNullParameter(actionButtonType, "<set-?>");
        this.I = actionButtonType;
    }

    public final void setAdExpireCheckScope$odeeoSdk_release(@NotNull kotlinx.coroutines.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.f76439d = sVar;
    }

    public final void setAdExpireDate$odeeoSdk_release(@Nullable Date date) {
        this.f76457v = date;
    }

    public final void setAdExpireJob$odeeoSdk_release(@Nullable Job job) {
        this.f76440e = job;
    }

    public final void setAdInfo$odeeoSdk_release(@NotNull AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "<set-?>");
        this.f76456u = adInfo;
    }

    public final void setAdListener$odeeoSdk_release(@Nullable AdListener adListener) {
        this.f76445j = adListener;
    }

    public final void setAdLoader$odeeoSdk_release(@NotNull AdLoader adLoader) {
        Intrinsics.checkNotNullParameter(adLoader, "<set-?>");
        this.adLoader = adLoader;
    }

    public final void setAdUnit$odeeoSdk_release(@Nullable AdUnitBase<?> adUnitBase) {
        this.f76455t = adUnitBase;
    }

    public final void setAdUnitBaseFactory$odeeoSdk_release(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.adUnitBaseFactory = bVar;
    }

    public final void setAdUnitScope$odeeoSdk_release(@NotNull kotlinx.coroutines.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.f76438c = sVar;
    }

    public final void setAudioAdListener$odeeoSdk_release(@Nullable AdListener adListener) {
        this.f76445j = adListener;
    }

    public final void setAvailabilityCallback$odeeoSdk_release(@NotNull io.odeeo.internal.y1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.availabilityCallback = aVar;
    }

    public final void setBannerPosition$odeeoSdk_release(@NotNull AdPosition.BannerPosition newPosition) {
        Intrinsics.checkNotNullParameter(newPosition, "newPosition");
        this.f76454s.setBannerPosition(newPosition);
    }

    public final void setBeingDestroyed$odeeoSdk_release(boolean z10) {
        this.f76436a = z10;
    }

    public final void setComponentCallbacks2$odeeoSdk_release(@Nullable ComponentCallbacks2 componentCallbacks2) {
        this.M = componentCallbacks2;
    }

    public final void setConnectivityManager$odeeoSdk_release(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<set-?>");
        this.connectivityManager = connectivityManager;
    }

    public final void setCurrentRetryDelayType$odeeoSdk_release(@NotNull RetryDelayType retryDelayType) {
        Intrinsics.checkNotNullParameter(retryDelayType, "<set-?>");
        this.f76458w = retryDelayType;
    }

    public final void setCurrentState$odeeoSdk_release(@NotNull AdState adState) {
        Intrinsics.checkNotNullParameter(adState, "<set-?>");
        this.G = adState;
    }

    public final void setCustomTag$odeeoSdk_release(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.Q = tag;
    }

    public final void setEventTrackingManager$odeeoSdk_release(@NotNull io.odeeo.internal.c2.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.eventTrackingManager = eVar;
    }

    public final void setGenerateBidRequestDataUseCase$odeeoSdk_release(@NotNull io.odeeo.internal.f2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.generateBidRequestDataUseCase = aVar;
    }

    public final void setIconActionButtonPosition$odeeoSdk_release(@Nullable ActionButtonPosition actionButtonPosition) {
        if (!this.f76443h.isIconAd() || this.f76443h.isRewardedAd()) {
            return;
        }
        g.setIconActionButtonPosition$default(this.f76454s, this, actionButtonPosition, false, 4, null);
    }

    public final void setIconPosition$odeeoSdk_release(@NotNull AdPosition.IconPosition pos, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76454s.applyIconPosition(this, pos, i10, i11);
    }

    public final void setIconSize$odeeoSdk_release(int i10) {
        i iVar = this.H;
        iVar.setVisualizationData(h.copy$default(iVar.getVisualizationData(), null, null, null, null, new io.odeeo.internal.h1.l(Integer.valueOf(i10)), 15, null));
    }

    public final void setImageController$odeeoSdk_release(@NotNull io.odeeo.internal.x1.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.imageController = lVar;
    }

    public final void setLastErrorCode$odeeoSdk_release(int i10) {
        this.B = i10;
    }

    public final void setMainThreadExecutor$odeeoSdk_release(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "<set-?>");
        this.mainThreadExecutor = executor;
    }

    public final void setOdeeoAudioManager$odeeoSdk_release(@NotNull C4089r c4089r) {
        Intrinsics.checkNotNullParameter(c4089r, "<set-?>");
        this.odeeoAudioManager = c4089r;
    }

    public final void setOdeeoSDKParameters$odeeoSdk_release(@NotNull io.odeeo.internal.h1.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.odeeoSDKParameters = hVar;
    }

    public final void setOnResumeCallback$odeeoSdk_release(@Nullable oc.a aVar) {
        this.D = aVar;
    }

    public final void setProgressTick$odeeoSdk_release(@Nullable RetryTimer retryTimer) {
        this.f76461z = retryTimer;
    }

    public final void setReadyState$odeeoSdk_release() {
        this.G = AdState.READY;
        String sessionID$odeeoSdk_release = getOdeeoSDKParameters$odeeoSdk_release().getSessionManager().getSessionID$odeeoSdk_release();
        String str = this.f76444i;
        String country$odeeoSdk_release = getOdeeoSDKParameters$odeeoSdk_release().getPersonalInfo().getCountry$odeeoSdk_release();
        AdData adData = new AdData(io.odeeo.internal.k2.l.f72887a.map(this.f76443h), sessionID$odeeoSdk_release, str, country$odeeoSdk_release, this.f76456u.getPricing$odeeoSdk_release(), io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(this.f76444i).getTransactionId(), this.Q);
        AdListener adListener = this.f76445j;
        if (adListener == null) {
            return;
        }
        adListener.onAvailabilityChanged(true, adData);
    }

    public final void setRemoveAdJob$odeeoSdk_release(@Nullable Job job) {
        this.F = job;
    }

    public final void setRetryAmount$odeeoSdk_release(int i10) {
        this.f76460y = i10;
    }

    public final void setRewardedData$odeeoSdk_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.f76437b = xVar;
    }

    public final void setRewardedPopUpType$odeeoSdk_release(@NotNull io.odeeo.internal.h1.k<PopUpType> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.f76452q = kVar;
    }

    public final void setRewardedPopupBannerPosition$odeeoSdk_release(@NotNull AdPosition.BannerPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76454s.setRewardedPopupBannerPosition(this, pos);
    }

    public final void setRewardedPopupIconPosition$odeeoSdk_release(@NotNull AdPosition.IconPosition pos, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76454s.setRewardedPopupIconPosition(this, pos, i10, i11, this.odeeoSDKParameters != null ? getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getAppConfig().getAllowUnsafeZone() : false);
    }

    public final void setShowAdJob$odeeoSdk_release(@Nullable Job job) {
        this.E = job;
    }

    public final void setStartedPlaying$odeeoSdk_release(boolean z10) {
        this.f76447l = z10;
    }

    public final void setSuspended$odeeoSdk_release(boolean z10) {
        this.f76448m = z10;
    }

    public final void setTimerWithDelay$odeeoSdk_release(long j10, @NotNull oc.a callback) throws InterruptedException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f76459x = j10 / ((long) 1000);
        io.odeeo.internal.w1.b.f76269a.d("setTimerWithDelay: setting up timer with delay=" + j10 + "ms, retryDelay=" + this.f76459x + 's');
        BuildersKt.runBlocking(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release().getImmediate(), new AdUnit$setTimerWithDelay$2(this, j10, callback, null));
    }

    public final void setUpPlacementConfig$odeeoSdk_release(@NotNull io.odeeo.internal.i1.c config) {
        Intrinsics.checkNotNullParameter(config, "config");
        io.odeeo.internal.w1.b.f76269a.d("Placement with ID=" + this.f76444i + " received " + config);
        if (this.f76443h.isPlainAd()) {
            this.I = config.getActionButtonType$odeeoSdk_release();
            if (!this.f76454s.getPositionData$odeeoSdk_release().getIconActionButtonPosition().isSetByUser()) {
                this.f76454s.setIconActionButtonPosition(this, config.getActionButtonPosition$odeeoSdk_release(), false);
            }
            this.J = config.getActionButtonDelaySec() * 1000.0f;
        } else {
            this.I = ActionButtonType.None;
        }
        if (this.f76451p == RewardType.Undefined) {
            this.f76451p = config.getRewardType$odeeoSdk_release();
        }
        this.f76450o = config.getRewardItem$odeeoSdk_release();
        this.f76449n = (float) config.getRewardAmount();
        if (!this.f76452q.isSetByUser()) {
            PopUpType rewardedPopUpType = config.getRewardedPopUpType();
            if (rewardedPopUpType == null) {
                rewardedPopUpType = this.f76443h.getRewardedPopUpType();
            }
            this.f76452q = new io.odeeo.internal.h1.d(rewardedPopUpType);
        }
        this.f76437b = new x(this.f76451p, this.f76452q.getValue(), this.f76449n, getPopupPosition$odeeoSdk_release(), this.f76454s.getPositionData$odeeoSdk_release().getRewardedPopupXOffset(), this.f76454s.getPositionData$odeeoSdk_release().getRewardedPopupYOffset());
    }

    public final void setWasCovered$odeeoSdk_release(boolean z10) {
        this.C = z10;
    }

    public final void showAd$odeeoSdk_release() {
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("showAd");
        if (OdeeoSDK.INSTANCE.isSdkCurrenlyPaused$odeeoSdk_release()) {
            return;
        }
        Job job = this.E;
        if (job == null || !job.isActive()) {
            this.E = BuildersKt__Builders_commonKt.launch$default(this.f76438c, null, null, new AdUnit$showAd$1(this, null), 3, null);
            return;
        }
        bVar.d("showAd already in progress. Ignoring duplicate call.");
        AdListener adListener = this.f76445j;
        if (adListener == null) {
            return;
        }
        String str = this.f76444i;
        ErrorShowReason errorShowReason = ErrorShowReason.CurrentAdPlaying;
        adListener.onShowFailed(str, errorShowReason, S.get(errorShowReason));
    }

    public final void startSubscriptionToLifecycleState$odeeoSdk_release() {
        cancelLifecycleSubscription$odeeoSdk_release();
        this.f76441f = BuildersKt__Builders_commonKt.launch$default(this.f76438c, null, null, new AdUnit$startSubscriptionToLifecycleState$1(this, null), 3, null);
    }

    public final void suspendAd() {
        Job job;
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("suspendAd");
        if (!this.f76447l || (((job = this.E) != null && job.isActive()) || this.f76455t == null || this.f76448m)) {
            bVar.w("The ad placement you are trying to suspend is not currently in play");
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.f76438c, null, null, new C40871(null), 3, null);
        }
    }

    @NotNull
    public String toString() {
        return "AdUnit(" + this.f76443h.name() + ',' + this.G.name() + ')';
    }

    public final void trackAdShowBlocked() {
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("trackAdShowBlocked");
        if (!this.f76456u.isInitialized()) {
            bVar.i("The 'trackAdShowBlocked' function should only be used when an ad is available and can be displayed to the user.");
        } else if (getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getTrackingEventApi().length() == 0 || this.f76456u.getTrackingEventPayload$odeeoSdk_release().length() == 0) {
            bVar.i("Unable to receive tracking URL.");
        } else {
            sendInternalTrackingEvent$odeeoSdk_release(p.f76820q);
        }
    }

    public final void trackRewardedOffer$odeeoSdk_release() {
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("trackRewardedOffer");
        if (!isAdAvailable()) {
            bVar.w("The 'trackRewardedOffer' function should only be used when an ad is available and reward trigger can be displayed to the user. Please make sure that 'isAdAvailable' to show before showing your Reward trigger.");
            return;
        }
        bVar.d("ad is available");
        try {
            String trackingEventPayload$odeeoSdk_release = this.f76456u.getTrackingEventPayload$odeeoSdk_release();
            String trackingEventApi = getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getTrackingEventApi();
            if (TextUtils.isEmpty(trackingEventPayload$odeeoSdk_release)) {
                bVar.w("Unable to receive tracking event Payload");
            } else if (TextUtils.isEmpty(trackingEventApi)) {
                bVar.w("Unable to receive tracking event URL");
            } else {
                sendInternalTrackingEvent$odeeoSdk_release(p.f76819p);
            }
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Post exception: ", e10.getMessage()));
        }
    }

    @NotNull
    public final ComponentCallbacks2 getComponentCallbacks2$odeeoSdk_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AdUnit$getComponentCallbacks2$1(this);
    }

    public final void setRewardedPopUpType$odeeoSdk_release(@NotNull PopUpType rewardPopUpType) {
        Intrinsics.checkNotNullParameter(rewardPopUpType, "rewardPopUpType");
        this.f76452q = new io.odeeo.internal.h1.l(rewardPopUpType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdUnit(Activity activity, io.odeeo.internal.v1.b bVar, String str, RewardType rewardType, PopUpType popUpType) {
        io.odeeo.internal.h1.k<PopUpType> dVar;
        this.f76437b = new x(null, null, 0.0f, null, 0, 0, 63, null);
        this.f76438c = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.f76439d = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.f76451p = RewardType.Undefined;
        io.odeeo.internal.c1.c cVar = io.odeeo.internal.c1.c.f70758a;
        this.f76453r = cVar.m8169build00XPtyU(PlacementId.m8222constructorimpl(BuildConfig.FLAVOR));
        this.f76454s = new g();
        this.f76456u = new AdInfo(null, 1, 0 == true ? 1 : 0);
        this.f76458w = RetryDelayType.SHORT;
        this.G = AdState.NO_ADS;
        this.H = new i();
        this.I = ActionButtonType.Mute;
        this.K = new t();
        this.N = RequestType.STANDARD;
        this.O = new AdLoader.b() { // from class: io.odeeo.sdk.AdUnit$mAdLoaderListener$1
            @Override // io.odeeo.sdk.advertisement.AdLoader.b
            public void onAdLoaded(@NotNull AdLoader adLoader, @NotNull AdInfo ad2) throws InterruptedException {
                Intrinsics.checkNotNullParameter(adLoader, "adLoader");
                Intrinsics.checkNotNullParameter(ad2, "ad");
                this.f76519a.a(ad2);
            }

            @Override // io.odeeo.sdk.advertisement.AdLoader.b
            public void onAdLoadingError(@Nullable AdLoader adLoader, int i10) throws InterruptedException {
                this.f76519a.onLoadError$odeeoSdk_release(i10);
            }
        };
        this.P = new n() { // from class: io.odeeo.sdk.AdUnit$mActivityListener$1
            @Override // io.odeeo.sdk.n
            public void onClick() {
                io.odeeo.internal.w1.b.f76269a.d("onClick");
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onClick();
            }

            @Override // io.odeeo.sdk.n
            public void onClose(@NotNull AdUnit.CloseReason adResultData) {
                Intrinsics.checkNotNullParameter(adResultData, "adResultData");
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onClose adResultData: ", adResultData));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release != null) {
                    adListener$odeeoSdk_release.onClose(adResultData);
                }
                this.f76516a.setStartedPlaying$odeeoSdk_release(false);
                Job adExpireJob$odeeoSdk_release = this.f76516a.getAdExpireJob$odeeoSdk_release();
                if (adExpireJob$odeeoSdk_release != null && adExpireJob$odeeoSdk_release.isActive()) {
                    return;
                }
                AdUnit adUnit = this.f76516a;
                adUnit.setAdExpireJob$odeeoSdk_release(BuildersKt__Builders_commonKt.launch$default(adUnit.getAdExpireCheckScope$odeeoSdk_release(), OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new AdUnit$mActivityListener$1$onClose$1(this.f76516a, null), 2, null));
            }

            @Override // io.odeeo.sdk.n
            public void onImpression(@NotNull ImpressionData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onImpression data: ", data));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onImpression(data.copy((127 & 1) != 0 ? data.placementType : null, (127 & 2) != 0 ? data.placementID : null, (127 & 4) != 0 ? data.sessionID : null, (127 & 8) != 0 ? data.country : null, (127 & 16) != 0 ? data.transactionID : null, (127 & 32) != 0 ? data.payableAmount : 0.0d, (127 & 64) != 0 ? data.eCPM : 0.0d, (127 & 128) != 0 ? data.customTag : this.f76516a.Q));
            }

            @Override // io.odeeo.sdk.n
            public void onMute(boolean z10) {
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onMute isEnabled: ", Boolean.valueOf(z10)));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onMute(z10);
            }

            @Override // io.odeeo.sdk.n
            public void onPause(@NotNull AdUnit.StateChangeReason pauseReason) {
                Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onPause pauseReason: ", pauseReason));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onPause(pauseReason);
            }

            @Override // io.odeeo.sdk.n
            public void onResume(@NotNull AdUnit.StateChangeReason resumeReason) {
                Intrinsics.checkNotNullParameter(resumeReason, "resumeReason");
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onResume resumeReason: ", resumeReason));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onResume(resumeReason);
            }

            @Override // io.odeeo.sdk.n
            public void onReward(float f10) {
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onReward value: ", Float.valueOf(f10)));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onReward(f10);
            }

            @Override // io.odeeo.sdk.n
            public void onRewardedPopupAppear() {
                io.odeeo.internal.w1.b.f76269a.d("onRewardedPopupAppear");
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onRewardedPopupAppear();
            }

            @Override // io.odeeo.sdk.n
            public void onRewardedPopupClosed(@NotNull AdUnit.CloseReason closeReason) {
                Intrinsics.checkNotNullParameter(closeReason, "closeReason");
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onRewardedPopupClosed closeReason: ", closeReason));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onRewardedPopupClosed(closeReason);
            }

            @Override // io.odeeo.sdk.n
            public void onShow() {
                io.odeeo.internal.w1.b.f76269a.d("onShow");
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onShow();
            }

            @Override // io.odeeo.sdk.n
            public void onShowFailed(@NotNull String placementID, @NotNull AdUnit.ErrorShowReason reason, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(placementID, "placementID");
                Intrinsics.checkNotNullParameter(reason, "reason");
                io.odeeo.internal.w1.b.f76269a.w("onShowFailed placementID: " + placementID + ", reason: " + reason + ", description: " + ((Object) str2));
                AdListener adListener$odeeoSdk_release = this.f76516a.getAdListener$odeeoSdk_release();
                if (adListener$odeeoSdk_release == null) {
                    return;
                }
                adListener$odeeoSdk_release.onShowFailed(placementID, reason, str2);
            }
        };
        this.Q = "";
        this.f76442g = new WeakReference<>(activity);
        if (activity.getWindow() != null && activity.getWindow().getCallback() != null) {
            activity.getWindow().setCallback(new Window.Callback(activity.getWindow().getCallback(), this) { // from class: io.odeeo.sdk.AdUnit.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Window.Callback f76462a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Window.Callback f76463b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ AdUnit f76464c;

                {
                    this.f76463b = callback;
                    this.f76464c = this;
                    this.f76462a = callback;
                }

                @Override // android.view.Window.Callback
                public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    return this.f76462a.dispatchGenericMotionEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    return this.f76462a.dispatchKeyEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                    return this.f76462a.dispatchKeyShortcutEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                    return this.f76462a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                }

                @Override // android.view.Window.Callback
                public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    return this.f76462a.dispatchTouchEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                    return this.f76462a.dispatchTrackballEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public void onActionModeFinished(ActionMode actionMode) {
                    this.f76462a.onActionModeFinished(actionMode);
                }

                @Override // android.view.Window.Callback
                public void onActionModeStarted(ActionMode actionMode) {
                    this.f76462a.onActionModeStarted(actionMode);
                }

                @Override // android.view.Window.Callback
                public void onAttachedToWindow() {
                    this.f76462a.onAttachedToWindow();
                }

                @Override // android.view.Window.Callback
                public void onContentChanged() {
                    this.f76462a.onContentChanged();
                }

                @Override // android.view.Window.Callback
                public boolean onCreatePanelMenu(int i10, @NonNull @NotNull Menu p12) {
                    Intrinsics.checkNotNullParameter(p12, "p1");
                    return this.f76462a.onCreatePanelMenu(i10, p12);
                }

                @Override // android.view.Window.Callback
                @android.annotation.Nullable
                @Nullable
                public View onCreatePanelView(int i10) {
                    return this.f76462a.onCreatePanelView(i10);
                }

                @Override // android.view.Window.Callback
                public void onDetachedFromWindow() {
                    this.f76462a.onDetachedFromWindow();
                }

                @Override // android.view.Window.Callback
                public boolean onMenuItemSelected(int i10, @NonNull @NotNull MenuItem p12) {
                    Intrinsics.checkNotNullParameter(p12, "p1");
                    return this.f76462a.onMenuItemSelected(i10, p12);
                }

                @Override // android.view.Window.Callback
                public boolean onMenuOpened(int i10, @NonNull @NotNull Menu p12) {
                    Intrinsics.checkNotNullParameter(p12, "p1");
                    return this.f76462a.onMenuOpened(i10, p12);
                }

                @Override // android.view.Window.Callback
                public void onPanelClosed(int i10, @NonNull @NotNull Menu p12) {
                    Intrinsics.checkNotNullParameter(p12, "p1");
                    this.f76462a.onPanelClosed(i10, p12);
                }

                @Override // android.view.Window.Callback
                public boolean onPreparePanel(int i10, @android.annotation.Nullable @Nullable View view, @NonNull @NotNull Menu p22) {
                    Intrinsics.checkNotNullParameter(p22, "p2");
                    return this.f76462a.onPreparePanel(i10, view, p22);
                }

                @Override // android.view.Window.Callback
                public boolean onSearchRequested() {
                    return this.f76462a.onSearchRequested();
                }

                @Override // android.view.Window.Callback
                public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                    this.f76462a.onWindowAttributesChanged(layoutParams);
                }

                @Override // android.view.Window.Callback
                public void onWindowFocusChanged(boolean z10) {
                    this.f76464c.handleWindowFocusChanged$odeeoSdk_release(z10);
                    this.f76463b.onWindowFocusChanged(z10);
                }

                @Override // android.view.Window.Callback
                @android.annotation.Nullable
                @Nullable
                public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
                    return this.f76462a.onWindowStartingActionMode(callback);
                }

                @Override // android.view.Window.Callback
                public boolean onSearchRequested(SearchEvent searchEvent) {
                    return this.f76462a.onSearchRequested(searchEvent);
                }

                @Override // android.view.Window.Callback
                @android.annotation.Nullable
                @Nullable
                public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
                    return this.f76462a.onWindowStartingActionMode(callback, i10);
                }
            });
        }
        this.f76443h = bVar;
        String strM8222constructorimpl = PlacementId.m8222constructorimpl(str);
        this.f76444i = strM8222constructorimpl;
        this.f76451p = rewardType;
        if (popUpType != null) {
            dVar = new io.odeeo.internal.h1.l<>(popUpType);
        } else {
            dVar = new io.odeeo.internal.h1.d(bVar.getRewardedPopUpType());
        }
        this.f76452q = dVar;
        this.f76453r = cVar.m8169build00XPtyU(strM8222constructorimpl);
        if (!io.odeeo.internal.v1.c.m8207isPidValid00XPtyU(strM8222constructorimpl)) {
            io.odeeo.internal.w1.b.f76269a.w("PlacementID is empty or incorrect");
        } else {
            init$odeeoSdk_release();
        }
    }

    public static final void c(AdUnit this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.f76447l) {
                return;
            }
            if (c.checkDateExpire$default(this$0, this$0.f76457v, null, 0L, 6, null)) {
                io.odeeo.internal.w1.b.f76269a.d("Ad expired while being inactive for too long.");
                AdListener adListener = this$0.f76445j;
                if (adListener != null) {
                    adListener.onAvailabilityChanged(false, new AdData(io.odeeo.internal.k2.l.f72887a.map(this$0.f76443h), null, null, null, 0.0d, null, null, 126, null));
                }
                this$0.d();
            }
            if (this$0.D == null) {
                RetryTimer retryTimer = this$0.f76461z;
                if (retryTimer == null) {
                    return;
                }
                this$0.a((int) Math.max(0L, retryTimer.getRemainingSeconds() - ((SystemClock.elapsedRealtime() - this$0.A) / ((long) 1000))), this$0.N);
                return;
            }
            this$0.invokeOnResumeCallback$odeeoSdk_release();
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onResume exception:", e10.getMessage()));
        }
    }

    public final Object a(jc.c<? super Boolean> cVar) {
        if (getLastErrorCode$odeeoSdk_release() == 8004) {
            logAndNotifyFailure$odeeoSdk_release("No ad to play", ErrorShowReason.NoAd);
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }

    public final AdUnitBase<?> a(io.odeeo.internal.d.o oVar, io.odeeo.internal.c1.f fVar, Activity activity, oc.a aVar) {
        e eVarBuildAudioAd$odeeoSdk_release = buildAudioAd$odeeoSdk_release(fVar, oVar);
        b adUnitBaseFactory$odeeoSdk_release = getAdUnitBaseFactory$odeeoSdk_release();
        String str = this.f76444i;
        io.odeeo.internal.v1.b bVar = this.f76443h;
        n nVar = this.P;
        g gVar = this.f76454s;
        i iVar = this.H;
        return adUnitBaseFactory$odeeoSdk_release.m8220createqD2lw1A(str, bVar, nVar, fVar, activity, eVarBuildAudioAd$odeeoSdk_release, gVar, iVar, iVar.getVisualizationData().getSizeIcon().getValue().intValue(), this.I, this.J, this.f76437b, aVar);
    }

    public final void b() {
        kotlinx.coroutines.s coroutineScope$odeeoSdk_release;
        io.odeeo.internal.w1.b.f76269a.d("dispose");
        if (c.isSdkInitializedOrNotifyFailure()) {
            AdUnitBase<?> adUnitBase = this.f76455t;
            if (adUnitBase != null && (coroutineScope$odeeoSdk_release = adUnitBase.getCoroutineScope$odeeoSdk_release()) != null) {
                CoroutineScopeKt.cancel$default(coroutineScope$odeeoSdk_release, null, 1, null);
            }
            OdeeoSDK.INSTANCE.removeAdUnit$odeeoSdk_release(this);
            this.f76455t = null;
            this.f76448m = false;
            this.G = AdState.NO_ADS;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.odeeo.sdk.c0
                @Override // java.lang.Runnable
                public final void run() {
                    AdUnit.a(this.f76698a);
                }
            });
            Job job = this.E;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.E = null;
            Mutex mutex = R;
            if (mutex.isLocked()) {
                Mutex.DefaultImpls.unlock$default(mutex, null, 1, null);
            }
        }
    }

    public final void a(Exception exc) {
        Application application;
        this.f76447l = false;
        io.odeeo.internal.w1.b.f76269a.w("General exception. Ad showing with placement " + this.f76444i + " is failed", exc);
        AdListener adListener = this.f76445j;
        if (adListener != null) {
            String str = this.f76444i;
            ErrorShowReason errorShowReason = ErrorShowReason.GeneralError;
            adListener.onShowFailed(str, errorShowReason, S.get(errorShowReason));
        }
        Activity activity = this.f76442g.get();
        if (activity != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this.L);
        }
        Activity activity2 = this.f76442g.get();
        if (activity2 == null) {
            return;
        }
        activity2.unregisterComponentCallbacks(this.M);
    }

    public static final void b(AdUnit this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            RetryTimer retryTimer = this$0.f76461z;
            if (retryTimer == null) {
                return;
            }
            this$0.A = SystemClock.elapsedRealtime();
            retryTimer.cancel();
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onPause exception:", e10.getMessage()));
        }
    }

    public static /* synthetic */ void a(AdUnit adUnit, int i10, RequestType requestType, int i11, Object obj) throws InterruptedException {
        if ((i11 & 2) != 0) {
            requestType = RequestType.RETRY;
        }
        adUnit.a(i10, requestType);
    }

    public final void a(int i10, final RequestType requestType) throws InterruptedException {
        setTimerWithDelay$odeeoSdk_release(((long) i10) * 1000, new oc.a() { // from class: io.odeeo.sdk.AdUnit$setTimerWithDelay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8215invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8215invoke() {
                this.f76559a.loadAdIfEligible$odeeoSdk_release(requestType);
            }
        });
    }

    public final synchronized void a() {
        try {
            if (this.adLoader == null || this.mainThreadExecutor == null || this.connectivityManager == null || this.eventTrackingManager == null || this.imageController == null || this.odeeoAudioManager == null || this.availabilityCallback == null || this.generateBidRequestDataUseCase == null || this.adUnitBaseFactory == null) {
                initDi$odeeoSdk_release();
                startSubscriptionToLifecycleState$odeeoSdk_release();
                getAdLoader$odeeoSdk_release().setListener(this.O);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void a(AdUnit this$0) {
        Application application;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AdPlaybackStateManager.INSTANCE.disposeAd(this$0.f76443h);
        Activity activity = this$0.f76442g.get();
        if (activity != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this$0.L);
        }
        Activity activity2 = this$0.f76442g.get();
        if (activity2 == null) {
            return;
        }
        activity2.unregisterComponentCallbacks(this$0.M);
    }
}

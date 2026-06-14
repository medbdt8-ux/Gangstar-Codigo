package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.D0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.mediation.R;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ca implements InterfaceC3749v2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f34500n = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final UUID f34501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f34502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final V2 f34503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final LevelPlayBannerAdView.Config f34504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3612n0 f34505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final R8 f34506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdSize f34507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private LevelPlayBannerAdViewListener f34508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final String f34509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private C3825za f34510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Boolean f34511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C3454dd f34512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f34513m;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Pair<String, LevelPlayBannerAdView.Config> a(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = "";
            if (attributeSet == null) {
                return TuplesKt.to("", LevelPlayBannerAdView.Config.Companion.empty());
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LevelPlayBannerAdView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.LevelPlayBannerAdView)");
            try {
                LevelPlayBannerAdView.Config.Builder builder = new LevelPlayBannerAdView.Config.Builder();
                if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LevelPlayBannerAdView_bidFloor)) {
                    builder.setBidFloor(typedArrayObtainStyledAttributes.getFloat(R.styleable.LevelPlayBannerAdView_bidFloor, -1.0f));
                }
                String string = typedArrayObtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adSize);
                if (string != null) {
                    builder.setAdSize(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(string));
                }
                String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adUnitId);
                if (string2 != null) {
                    str = string2;
                }
                Pair<String, LevelPlayBannerAdView.Config> pair = TuplesKt.to(str, builder.build());
                typedArrayObtainStyledAttributes.recycle();
                return pair;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }

        private a() {
        }
    }

    public Ca(@NotNull UUID adId, @NotNull String adUnitId, @NotNull V2 bannerContainer, @NotNull LevelPlayBannerAdView.Config config, @NotNull C3612n0 adTools) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        this.f34501a = adId;
        this.f34502b = adUnitId;
        this.f34503c = bannerContainer;
        this.f34504d = config;
        this.f34505e = adTools;
        this.f34506f = Ib.f35102s.d().A();
        LevelPlayAdSize adSize = config.getAdSize();
        this.f34507g = adSize == null ? LevelPlayAdSize.BANNER : adSize;
        String placementName = config.getPlacementName();
        this.f34509i = placementName == null ? "" : placementName;
        adTools.e().a(new C3611n(IronSource.a.BANNER, adId, adUnitId));
        Double bidFloor = config.getBidFloor();
        if (bidFloor != null) {
            adTools.e().f().a(bidFloor.doubleValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(final Ca this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.f34513m) {
            IronLog.INTERNAL.warning(C3612n0.a(this$0.f34505e, "Banner not loaded", (String) null, 2, (Object) null));
            return;
        }
        if (this$0.f34510j == null) {
            IronLog.INTERNAL.warning(C3612n0.a(this$0.f34505e, "Banner already destroyed", (String) null, 2, (Object) null));
            return;
        }
        C3724tb.a(this$0.f34505e, new Runnable() { // from class: com.ironsource.gh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.b(this.f37234a);
            }
        }, 0L, 2, (Object) null);
        C3825za c3825za = this$0.f34510j;
        if (c3825za != null) {
            c3825za.c();
        }
        this$0.f34510j = null;
        this$0.f34511k = null;
        this$0.f34508h = null;
    }

    public final void b() {
        IronLog.API.info("LevelPlayBannerAdView.destroyBanner()");
        this.f34505e.d(new Runnable() { // from class: com.ironsource.lh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.a(this.f37614a);
            }
        });
    }

    @NotNull
    public final LevelPlayAdSize d() {
        return this.f34507g;
    }

    @NotNull
    public final String e() {
        return this.f34502b;
    }

    private final boolean h() {
        if (this.f34502b.length() == 0) {
            String string = this.f34501a.toString();
            Intrinsics.checkNotNullExpressionValue(string, "adId.toString()");
            a(new LevelPlayAdError(string, this.f34502b, LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified"));
            return false;
        }
        if (!this.f34505e.g()) {
            String string2 = this.f34501a.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "adId.toString()");
            a(new LevelPlayAdError(string2, this.f34502b, LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "load must be called after init success callback"));
            return false;
        }
        Xa xaA = Ib.f35102s.d().e().a();
        if (xaA != null && xaA.a(this.f34502b, LevelPlay.AdFormat.BANNER)) {
            return true;
        }
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            String string3 = this.f34501a.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "adId.toString()");
            levelPlayBannerAdViewListener.onAdLoadFailed(new LevelPlayAdError(string3, this.f34502b, LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"));
        }
        return false;
    }

    @NotNull
    public final UUID c() {
        return this.f34501a;
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void d(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.fh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.a(adInfo, this);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void e(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.ih
            @Override // java.lang.Runnable
            public final void run() {
                Ca.c(adInfo, this);
            }
        });
    }

    @Nullable
    public final LevelPlayBannerAdViewListener f() {
        return this.f34508h;
    }

    @NotNull
    public final String g() {
        return this.f34509i;
    }

    public final void i() {
        IronLog.API.info("LevelPlayBannerAdView.loadAd()");
        this.f34505e.d(new Runnable() { // from class: com.ironsource.mh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.c(this.f38455a);
            }
        });
    }

    public final void j() {
        kotlin.m mVar;
        IronLog.API.info("LevelPlayBannerAdView.pauseAutoRefresh()");
        final C3825za c3825za = this.f34510j;
        if (c3825za != null) {
            this.f34505e.d(new Runnable() { // from class: com.ironsource.kh
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.a(this.f37527a, c3825za);
                }
            });
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            this.f34511k = Boolean.FALSE;
        }
    }

    public final void k() {
        kotlin.m mVar;
        IronLog.API.info("LevelPlayBannerAdView.resumeAutoRefresh()");
        final C3825za c3825za = this.f34510j;
        if (c3825za != null) {
            this.f34505e.d(new Runnable() { // from class: com.ironsource.ah
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.b(this.f36456a, c3825za);
                }
            });
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            this.f34511k = Boolean.TRUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Ca this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f34503c.removeAllViews();
        ViewParent parent = this$0.f34503c.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this$0.f34503c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Ca this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f34513m) {
            IronLog.INTERNAL.warning(C3612n0.a(this$0.f34505e, "Banner load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.f34513m = true;
        if (this$0.h()) {
            C3825za c3825zaA = this$0.a();
            this$0.f34510j = c3825zaA;
            Boolean bool = this$0.f34511k;
            if (bool != null) {
                if (bool.booleanValue()) {
                    c3825zaA.f();
                } else {
                    c3825zaA.d();
                }
            }
            c3825zaA.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdCollapsed(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdExpanded(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Ca this$0, C3825za it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        this$0.f34505e.e().f().c();
        it.f();
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void b(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.nh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.b(adInfo, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayed(adInfo);
        }
    }

    public final void a(@Nullable final LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        IronLog.API.info("LevelPlayBannerAdView.setBannerListener()");
        this.f34505e.d(new Runnable() { // from class: com.ironsource.hh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.a(this.f37324a, levelPlayBannerAdViewListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Ca this$0, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f34508h = levelPlayBannerAdViewListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLeftApplication(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Ca this$0, C3825za it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        this$0.f34505e.e().f().b();
        it.d();
    }

    public /* synthetic */ Ca(UUID uuid, String str, V2 v22, LevelPlayBannerAdView.Config config, C3612n0 c3612n0, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? C3771w7.f39738a.a() : uuid, str, v22, config, (i10 & 16) != 0 ? new C3612n0(IronSource.a.BANNER, D0.b.MEDIATION) : c3612n0);
    }

    private final C3825za a() {
        C3454dd c3454dd;
        this.f34512l = this.f34505e.a(this.f34509i);
        Context context = this.f34503c.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        UUID uuid = this.f34501a;
        String str = this.f34502b;
        C3454dd c3454dd2 = this.f34512l;
        C3454dd c3454dd3 = null;
        if (c3454dd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerPlacement");
            c3454dd = null;
        } else {
            c3454dd = c3454dd2;
        }
        I2 i22 = new I2(uuid, str, c3454dd, this.f34507g, null, null, this.f34506f.a(), this.f34504d.getBidFloor(), 48, null);
        this.f34505e.e().a(new B0(this.f34505e, i22, null, 4, null));
        ISBannerSize iSBannerSizeA = this.f34505e.a(i22.h());
        B5 b5E = this.f34505e.e();
        C3612n0 c3612n0 = this.f34505e;
        C3454dd c3454dd4 = this.f34512l;
        if (c3454dd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerPlacement");
        } else {
            c3454dd3 = c3454dd4;
        }
        b5E.a(new X2(c3612n0, iSBannerSizeA, c3454dd3.c()));
        return new C3825za(this, this.f34505e, i22, this.f34503c);
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void c(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.ch
            @Override // java.lang.Runnable
            public final void run() {
                Ca.d(adInfo, this);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void a(@NotNull final LevelPlayAdInfo adInfo, final boolean z10) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.bh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.a(z10, adInfo, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(boolean z10, LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: " + z10 + " adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoaded(adInfo);
        }
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void a(@Nullable final LevelPlayAdError levelPlayAdError) {
        if (levelPlayAdError != null) {
            this.f34505e.e(new Runnable() { // from class: com.ironsource.jh
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.a(levelPlayAdError, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdError it, Ca this$0) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: " + it);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoadFailed(it);
        }
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void a(@NotNull final LevelPlayAdInfo adInfo, @Nullable final LevelPlayAdError levelPlayAdError) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (levelPlayAdError != null) {
            this.f34505e.e(new Runnable() { // from class: com.ironsource.eh
                @Override // java.lang.Runnable
                public final void run() {
                    Ca.a(adInfo, levelPlayAdError, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo adInfo, LevelPlayAdError it, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo " + adInfo + " error: " + it);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayFailed(adInfo, it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo adInfo, Ca this$0) {
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f34508h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdClicked(adInfo);
        }
    }

    @Override // com.ironsource.InterfaceC3749v2
    public void a(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34505e.e(new Runnable() { // from class: com.ironsource.dh
            @Override // java.lang.Runnable
            public final void run() {
                Ca.e(adInfo, this);
            }
        });
    }
}

package com.ironsource;

import android.app.Activity;
import com.ironsource.C3515h6;
import com.ironsource.C3612n0;
import com.ironsource.D0;
import com.ironsource.InterfaceC3526i0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Za implements InterfaceC3498g6 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f36265n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final String f36266o = "Fullscreen Ad Internal";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final LevelPlay.AdFormat f36267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f36268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final b f36269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final C3612n0 f36270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3481f6 f36271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3764w0 f36272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final I7 f36273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f36274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f36275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private InterfaceC3400ab f36276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final UUID f36277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private InterfaceC3652p6 f36278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private C3531i5 f36279m;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final boolean a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
            Intrinsics.checkNotNullParameter(placementName, "placementName");
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            C3612n0 c3612n0A = C3612n0.a.a(com.unity3d.mediation.a.a(adFormat), D0.b.MEDIATION);
            if (!c3612n0A.g()) {
                c3612n0A.e().a().a(placementName, "SDK is not initialized", false);
                return false;
            }
            L3 l3A = Ib.f35102s.d().p().a(placementName, adFormat);
            boolean zD = l3A.d();
            c3612n0A.e().a().a(placementName, l3A.e(), zD);
            return zD;
        }

        private a() {
        }
    }

    public interface b {
        @Nullable
        Double getBidFloor();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final C3612n0 f36280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final C3481f6 f36281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final I7 f36282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final InterfaceC3667q4 f36283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        private final C3771w7 f36284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        private final b f36285f;

        public c(@NotNull C3612n0 adTools, @NotNull C3481f6 adControllerFactory, @NotNull I7 provider, @NotNull InterfaceC3667q4 currentTimeProvider, @NotNull C3771w7 idFactory, @NotNull b config) {
            Intrinsics.checkNotNullParameter(adTools, "adTools");
            Intrinsics.checkNotNullParameter(adControllerFactory, "adControllerFactory");
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
            Intrinsics.checkNotNullParameter(idFactory, "idFactory");
            Intrinsics.checkNotNullParameter(config, "config");
            this.f36280a = adTools;
            this.f36281b = adControllerFactory;
            this.f36282c = provider;
            this.f36283d = currentTimeProvider;
            this.f36284e = idFactory;
            this.f36285f = config;
        }

        @NotNull
        public final C3481f6 a() {
            return this.f36281b;
        }

        @NotNull
        public final C3612n0 b() {
            return this.f36280a;
        }

        @NotNull
        public final b c() {
            return this.f36285f;
        }

        @NotNull
        public final InterfaceC3667q4 d() {
            return this.f36283d;
        }

        @NotNull
        public final C3771w7 e() {
            return this.f36284e;
        }

        @NotNull
        public final I7 f() {
            return this.f36282c;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3464e6 invoke() {
            return Za.this.b();
        }
    }

    public static final class e implements InterfaceC3685r6 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3475f0 f36288b;

        e(C3475f0 c3475f0) {
            this.f36288b = c3475f0;
        }

        @Override // com.ironsource.InterfaceC3685r6
        @NotNull
        public C3669q6 a(boolean z10, @NotNull InterfaceC3719t6 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            AbstractC3747v0 abstractC3747v0A = Za.this.g().a(z10, this.f36288b);
            return new C3669q6(Ib.f35102s.c(), new V0(Za.this.f(), abstractC3747v0A, D0.b.MEDIATION), abstractC3747v0A, listener, null, null, null, null, 240, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Za(@NotNull LevelPlay.AdFormat adFormat, @NotNull String adUnitId, @NotNull b config, @NotNull C3612n0 adTools, @NotNull C3481f6 fullscreenAdControllerFactory, @NotNull InterfaceC3764w0 adUnitDataFactory, @NotNull I7 mediationServicesProvider, @NotNull InterfaceC3667q4 currentTimeProvider, @NotNull C3771w7 idFactory) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(fullscreenAdControllerFactory, "fullscreenAdControllerFactory");
        Intrinsics.checkNotNullParameter(adUnitDataFactory, "adUnitDataFactory");
        Intrinsics.checkNotNullParameter(mediationServicesProvider, "mediationServicesProvider");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(idFactory, "idFactory");
        this.f36267a = adFormat;
        this.f36268b = adUnitId;
        this.f36269c = config;
        this.f36270d = adTools;
        this.f36271e = fullscreenAdControllerFactory;
        this.f36272f = adUnitDataFactory;
        this.f36273g = mediationServicesProvider;
        this.f36274h = currentTimeProvider;
        this.f36275i = kotlin.g.lazy(new d());
        UUID uuidA = idFactory.a();
        this.f36277k = uuidA;
        this.f36278l = new C3515h6(this, null, 2, 0 == true ? 1 : 0);
        adTools.e().a(new C3611n(com.unity3d.mediation.a.a(adFormat), uuidA, adUnitId));
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Za this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f36270d.e().f().a();
        this$0.f36278l.loadAd();
    }

    @NotNull
    public final C3464e6 c() {
        return (C3464e6) this.f36275i.getValue();
    }

    @NotNull
    public final LevelPlay.AdFormat d() {
        return this.f36267a;
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdClicked() {
        this.f36270d.d(new Runnable() { // from class: com.ironsource.uj
            @Override // java.lang.Runnable
            public final void run() {
                Za.c(this.f39615a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdClosed() {
        this.f36270d.d(new Runnable() { // from class: com.ironsource.kj
            @Override // java.lang.Runnable
            public final void run() {
                Za.d(this.f37530a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdDisplayed(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.vj
            @Override // java.lang.Runnable
            public final void run() {
                Za.b(this.f39699a, adInfo);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdInfoChanged(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.mj
            @Override // java.lang.Runnable
            public final void run() {
                Za.c(this.f38459a, adInfo);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdLoadFailed(@NotNull final LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.ij
            @Override // java.lang.Runnable
            public final void run() {
                Za.c(this.f37417a, error);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void onAdLoaded(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.pj
            @Override // java.lang.Runnable
            public final void run() {
                Za.d(this.f38685a, adInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Za this$0, LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        this$0.f36278l.onAdLoadFailed(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Za this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        this$0.f36278l.onAdLoaded(adInfo);
    }

    private final void p() {
        Double bidFloor = this.f36269c.getBidFloor();
        if (bidFloor != null) {
            this.f36270d.e().f().a(bidFloor.doubleValue());
        }
    }

    public final void a(@Nullable InterfaceC3400ab interfaceC3400ab) {
        this.f36276j = interfaceC3400ab;
    }

    @NotNull
    public final UUID e() {
        return this.f36277k;
    }

    @NotNull
    public final C3612n0 f() {
        return this.f36270d;
    }

    @NotNull
    public final InterfaceC3764w0 g() {
        return this.f36272f;
    }

    @NotNull
    public final String h() {
        return this.f36268b;
    }

    @NotNull
    public final b i() {
        return this.f36269c;
    }

    @NotNull
    public final InterfaceC3667q4 j() {
        return this.f36274h;
    }

    @Nullable
    public final InterfaceC3400ab k() {
        return this.f36276j;
    }

    @NotNull
    public final I7 l() {
        return this.f36273g;
    }

    public final boolean m() {
        InterfaceC3526i0 interfaceC3526i0C = this.f36278l.c();
        this.f36270d.e().e().a(Boolean.valueOf(interfaceC3526i0C.a()), interfaceC3526i0C instanceof InterfaceC3526i0.a ? ((InterfaceC3526i0.a) interfaceC3526i0C).c() : null);
        return interfaceC3526i0C.a();
    }

    public final void n() {
        this.f36279m = new C3531i5();
        this.f36270d.d(new Runnable() { // from class: com.ironsource.oj
            @Override // java.lang.Runnable
            public final void run() {
                Za.b(this.f38603a);
            }
        });
    }

    public final void o() {
        a(new C3599m6(this, this.f36274h));
        c().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Za this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        this$0.f36278l.onAdDisplayed(adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Za this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f36278l.onAdClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Za this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f36278l.onAdClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Za this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f36278l.a();
    }

    public final void a(@NotNull InterfaceC3652p6 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f36278l = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Za this$0, LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        this$0.f36278l.a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Za this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        this$0.f36278l.onAdInfoChanged(adInfo);
    }

    public final void a(@NotNull final Activity activity, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.lj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(activity, this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Activity activity, Za this$0, String str) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ContextProvider.getInstance().updateActivity(activity);
        this$0.f36270d.e().h().d();
        this$0.f36278l.a(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3464e6 b() {
        C3475f0 c3475f0 = new C3475f0(com.unity3d.mediation.a.a(this.f36267a), this.f36277k, this.f36268b, null, this.f36273g.A().a(), this.f36269c.getBidFloor(), 8, null);
        e eVar = new e(c3475f0);
        B5 b5E = this.f36270d.e();
        C3612n0 c3612n0 = this.f36270d;
        b5E.a(new B0(c3612n0, c3475f0, c3612n0.b(this.f36267a, this.f36268b).b().b()));
        return this.f36271e.a(this, this.f36270d, c3475f0, eVar);
    }

    public final void a(@NotNull C3515h6.a status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f36278l = new C3515h6(this, status);
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void a(@NotNull final LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f36270d.d(new Runnable() { // from class: com.ironsource.gj
            @Override // java.lang.Runnable
            public final void run() {
                Za.b(this.f37237a, error);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void a() {
        this.f36270d.d(new Runnable() { // from class: com.ironsource.jj
            @Override // java.lang.Runnable
            public final void run() {
                Za.e(this.f37462a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3498g6
    public void a(@NotNull final LevelPlayReward reward) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f36270d, "onAdRewarded adInfo: " + this.f36278l.b() + " reward: " + reward, (String) null, 2, (Object) null));
        this.f36270d.e(new Runnable() { // from class: com.ironsource.nj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f38520a, reward);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, LevelPlayReward reward) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(reward, "$reward");
        InterfaceC3400ab interfaceC3400ab = this$0.f36276j;
        if (interfaceC3400ab != null) {
            interfaceC3400ab.onAdRewarded(reward, this$0.f36278l.b());
        }
    }

    public final void a(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f36270d, "onAdLoaded adInfo: " + adInfo, (String) null, 2, (Object) null));
        final long jA = C3531i5.a(this.f36279m);
        this.f36270d.d(new Runnable() { // from class: com.ironsource.wj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f39821a, jA);
            }
        });
        this.f36270d.e(new Runnable() { // from class: com.ironsource.hj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f37327a, adInfo);
            }
        });
    }

    public /* synthetic */ Za(LevelPlay.AdFormat adFormat, String str, b bVar, C3612n0 c3612n0, C3481f6 c3481f6, InterfaceC3764w0 interfaceC3764w0, I7 i72, InterfaceC3667q4 interfaceC3667q4, C3771w7 c3771w7, int i10, kotlin.jvm.internal.l lVar) {
        this(adFormat, str, bVar, c3612n0, c3481f6, interfaceC3764w0, (i10 & 64) != 0 ? Ib.f35102s.d() : i72, interfaceC3667q4, c3771w7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, long j10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f36270d.e().f().a(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        InterfaceC3400ab interfaceC3400ab = this$0.f36276j;
        if (interfaceC3400ab != null) {
            interfaceC3400ab.onAdLoaded(adInfo);
        }
    }

    public static /* synthetic */ void a(Za za2, LevelPlayAdError levelPlayAdError, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        za2.a(levelPlayAdError, j10);
    }

    public final void a(@Nullable final LevelPlayAdError levelPlayAdError, final long j10) {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f36270d, "onAdLoadFailed error: " + levelPlayAdError, (String) null, 2, (Object) null));
        this.f36270d.d(new Runnable() { // from class: com.ironsource.sj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f39450a, j10, levelPlayAdError);
            }
        });
        this.f36270d.e(new Runnable() { // from class: com.ironsource.tj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(levelPlayAdError, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, long j10, LevelPlayAdError levelPlayAdError) {
        String errorMessage;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Qc qcF = this$0.f36270d.e().f();
        int errorCode = levelPlayAdError != null ? levelPlayAdError.getErrorCode() : 0;
        if (levelPlayAdError == null || (errorMessage = levelPlayAdError.getErrorMessage()) == null) {
            errorMessage = "";
        }
        qcF.a(j10, errorCode, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayAdError levelPlayAdError, Za this$0) {
        InterfaceC3400ab interfaceC3400ab;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (levelPlayAdError == null || (interfaceC3400ab = this$0.f36276j) == null) {
            return;
        }
        interfaceC3400ab.onAdLoadFailed(levelPlayAdError);
    }

    public final void a(@NotNull final LevelPlayAdError error, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f36270d, "onAdDisplayFailed error: " + error + ", adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.f36270d.d(new Runnable() { // from class: com.ironsource.qj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f38784a, error);
            }
        });
        this.f36270d.e(new Runnable() { // from class: com.ironsource.rj
            @Override // java.lang.Runnable
            public final void run() {
                Za.a(this.f38874a, error, adInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        this$0.f36270d.e().h().a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Za this$0, LevelPlayAdError error, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        InterfaceC3400ab interfaceC3400ab = this$0.f36276j;
        if (interfaceC3400ab != null) {
            interfaceC3400ab.onAdDisplayFailed(error, adInfo);
        }
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f36270d.e().h().f("Fullscreen Ad Internal - " + message);
    }
}

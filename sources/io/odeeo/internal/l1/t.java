package io.odeeo.internal.l1;

import android.app.Activity;
import android.content.Context;
import io.odeeo.internal.c1.g;
import io.odeeo.internal.d1.b;
import io.odeeo.internal.d1.e;
import io.odeeo.internal.d1.g;
import io.odeeo.internal.d1.i;
import io.odeeo.internal.l1.b;
import io.odeeo.internal.l1.b0;
import io.odeeo.internal.l1.e;
import io.odeeo.internal.l1.n;
import io.odeeo.internal.l1.t;
import io.odeeo.internal.l1.v;
import io.odeeo.internal.l1.y;
import io.odeeo.internal.m1.a;
import io.odeeo.internal.n1.a;
import io.odeeo.internal.o1.a;
import io.odeeo.internal.q2.s;
import io.odeeo.internal.r1.a;
import io.odeeo.internal.s1.b;
import io.odeeo.internal.t1.d;
import io.odeeo.internal.t1.f;
import io.odeeo.sdk.displaybanner.listener.DisplayListenerStore;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class t {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final a f73106r = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.m1.a f73107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final v f73108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b0 f73109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f73110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f73111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final n f73112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f73113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.d1.b f73114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.w1.a f73115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.x1.f f73116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.t1.f f73117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final r f73118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final h f73119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.o1.a f73120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f73121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f73122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f73123q;

    public static final class a {
        public a() {
        }

        public static final long a() {
            return io.odeeo.internal.k2.e.f72877a.getDeviceTime();
        }

        @NotNull
        public final t createDefault(@NotNull kotlinx.coroutines.s coroutineScope, @NotNull io.odeeo.internal.h1.a configManager, @NotNull io.odeeo.internal.e1.d sessionManager, @NotNull io.odeeo.internal.j2.a personalInfoManager, @NotNull io.odeeo.internal.a2.b clientMetadata, @NotNull io.odeeo.internal.x1.f networkChecker, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull String appKey, @NotNull String bundleId, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(configManager, "configManager");
            Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
            Intrinsics.checkNotNullParameter(personalInfoManager, "personalInfoManager");
            Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
            Intrinsics.checkNotNullParameter(networkChecker, "networkChecker");
            Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(bundleId, "bundleId");
            Intrinsics.checkNotNullParameter(context, "context");
            f.a aVar = new f.a();
            r rVar = new r(eventTrackingManager, configManager, new j() { // from class: nb.a
                @Override // io.odeeo.internal.l1.j
                public final long currentTimeMillis() {
                    return t.a.a();
                }
            });
            a.C0989a c0989a = new a.C0989a(configManager);
            a0 a0Var = new a0();
            a.C0994a c0994a = new a.C0994a(sessionManager, personalInfoManager);
            io.odeeo.internal.k1.b bVar = new io.odeeo.internal.k1.b();
            bVar.setAppKey(appKey);
            io.odeeo.internal.w1.b bVar2 = io.odeeo.internal.w1.b.f76269a;
            v.a aVar2 = new v.a(c0989a);
            b0.a aVar3 = new b0.a();
            b.a aVar4 = new b.a();
            io.odeeo.internal.f2.b bVar3 = new io.odeeo.internal.f2.b(personalInfoManager, clientMetadata, sessionManager);
            io.odeeo.internal.q2.s retrofit = new s.b().baseUrl("https://example.com/").addConverterFactory(io.odeeo.internal.r2.a.create()).client(new OkHttpClient()).build();
            io.odeeo.internal.x1.k api = (io.odeeo.internal.x1.k) retrofit.create(io.odeeo.internal.x1.k.class);
            Intrinsics.checkNotNullExpressionValue(api, "api");
            Intrinsics.checkNotNullExpressionValue(retrofit, "retrofit");
            return new t(c0989a, aVar2, aVar3, aVar4, new e.a(bVar3, new io.odeeo.internal.f2.e(new io.odeeo.internal.x1.h(api, retrofit), bVar, bundleId), new g.a(), c0989a, new y.a()), new n.a(), coroutineScope, new b.a(bVar2, new io.odeeo.internal.k2.d(), new g.a(context), new e.a(new g.a(context), bVar2), new i.a(bVar2)), bVar2, networkChecker, aVar, rVar, a0Var, c0994a, configManager, sessionManager, personalInfoManager);
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public t(@NotNull io.odeeo.internal.m1.a displayBannerConfig, @NotNull v displayBannerViewFactory, @NotNull b0 urlLauncher, @NotNull b activityProviderFactory, @NotNull e adInfoCacheProviderFactory, @NotNull n displayBannerAdUnitStateProviderFactory, @NotNull kotlinx.coroutines.s coroutineScope, @NotNull io.odeeo.internal.d1.b displayOmSdkFactory, @NotNull io.odeeo.internal.w1.a logger, @NotNull io.odeeo.internal.x1.f networkChecker, @NotNull io.odeeo.internal.t1.f viewabilityTrackerFactory, @NotNull r eventTracker, @NotNull h applicationStateProvider, @NotNull io.odeeo.internal.o1.a displayBannerTrackingMapper, @NotNull io.odeeo.internal.h1.a configManager, @NotNull io.odeeo.internal.e1.d sessionManager, @NotNull io.odeeo.internal.j2.a personalInfo) {
        Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
        Intrinsics.checkNotNullParameter(displayBannerViewFactory, "displayBannerViewFactory");
        Intrinsics.checkNotNullParameter(urlLauncher, "urlLauncher");
        Intrinsics.checkNotNullParameter(activityProviderFactory, "activityProviderFactory");
        Intrinsics.checkNotNullParameter(adInfoCacheProviderFactory, "adInfoCacheProviderFactory");
        Intrinsics.checkNotNullParameter(displayBannerAdUnitStateProviderFactory, "displayBannerAdUnitStateProviderFactory");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(displayOmSdkFactory, "displayOmSdkFactory");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(networkChecker, "networkChecker");
        Intrinsics.checkNotNullParameter(viewabilityTrackerFactory, "viewabilityTrackerFactory");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(applicationStateProvider, "applicationStateProvider");
        Intrinsics.checkNotNullParameter(displayBannerTrackingMapper, "displayBannerTrackingMapper");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        this.f73107a = displayBannerConfig;
        this.f73108b = displayBannerViewFactory;
        this.f73109c = urlLauncher;
        this.f73110d = activityProviderFactory;
        this.f73111e = adInfoCacheProviderFactory;
        this.f73112f = displayBannerAdUnitStateProviderFactory;
        this.f73113g = coroutineScope;
        this.f73114h = displayOmSdkFactory;
        this.f73115i = logger;
        this.f73116j = networkChecker;
        this.f73117k = viewabilityTrackerFactory;
        this.f73118l = eventTracker;
        this.f73119m = applicationStateProvider;
        this.f73120n = displayBannerTrackingMapper;
        this.f73121o = configManager;
        this.f73122p = sessionManager;
        this.f73123q = personalInfo;
    }

    @NotNull
    public final k create(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        io.odeeo.internal.u1.c cVarCreate = this.f73108b.create(activity);
        io.odeeo.internal.l1.a aVarCreate = this.f73110d.create();
        aVarCreate.setActivity(activity);
        b.a aVar = new b.a();
        DisplayListenerStore.Base base = new DisplayListenerStore.Base();
        d.a aVar2 = new d.a(this.f73117k);
        a.C1009a c1009a = new a.C1009a(this.f73114h, this.f73115i);
        return new l(this.f73107a, placementID, cVarCreate, this.f73109c, aVarCreate, this.f73111e.create(), this.f73112f.create(), null, this.f73113g, base, c1009a, this.f73115i, this.f73116j, new a.C0993a(), aVar, null, aVar2, this.f73118l, this.f73119m, this.f73120n, this.f73121o, this.f73122p, this.f73123q, 32896, null);
    }

    public /* synthetic */ t(io.odeeo.internal.m1.a aVar, v vVar, b0 b0Var, b bVar, e eVar, n nVar, kotlinx.coroutines.s sVar, io.odeeo.internal.d1.b bVar2, io.odeeo.internal.w1.a aVar2, io.odeeo.internal.x1.f fVar, io.odeeo.internal.t1.f fVar2, r rVar, h hVar, io.odeeo.internal.o1.a aVar3, io.odeeo.internal.h1.a aVar4, io.odeeo.internal.e1.d dVar, io.odeeo.internal.j2.a aVar5, int i10, kotlin.jvm.internal.l lVar) {
        this(aVar, vVar, b0Var, bVar, eVar, nVar, (i10 & 64) != 0 ? new io.odeeo.internal.s1.a() : sVar, bVar2, aVar2, fVar, fVar2, rVar, hVar, aVar3, aVar4, dVar, aVar5);
    }
}

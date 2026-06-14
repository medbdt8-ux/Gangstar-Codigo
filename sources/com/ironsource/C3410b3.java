package com.ironsource;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.C3411b4;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.Lf;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3410b3 implements InterfaceC3826zb, InterfaceC3817z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final BannerAdRequest f36485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AdSize f36486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3578l2 f36487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Ab f36488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final InterfaceC3691rc f36489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f36490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final T<BannerAdView> f36491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final C2 f36492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Lf.c f36493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final Executor f36494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C3531i5 f36495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Lf f36496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private V1 f36497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f36498n;

    /* JADX INFO: renamed from: com.ironsource.b3$a */
    public static final class a implements Lf.a {
        a() {
        }

        @Override // com.ironsource.Lf.a
        public void a() {
            C3410b3.this.a(C3769w5.f39730a.s());
        }
    }

    public C3410b3(@NotNull BannerAdRequest adRequest, @NotNull AdSize size, @NotNull InterfaceC3578l2 auctionResponseFetcher, @NotNull Ab loadTaskConfig, @NotNull InterfaceC3691rc networkLoadApi, @NotNull InterfaceC3647p1 analytics, @NotNull T<BannerAdView> adLoadTaskListener, @NotNull C2 adLayoutFactory, @NotNull Lf.c timerFactory, @NotNull Executor taskFinishedExecutor) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(auctionResponseFetcher, "auctionResponseFetcher");
        Intrinsics.checkNotNullParameter(loadTaskConfig, "loadTaskConfig");
        Intrinsics.checkNotNullParameter(networkLoadApi, "networkLoadApi");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(adLayoutFactory, "adLayoutFactory");
        Intrinsics.checkNotNullParameter(timerFactory, "timerFactory");
        Intrinsics.checkNotNullParameter(taskFinishedExecutor, "taskFinishedExecutor");
        this.f36485a = adRequest;
        this.f36486b = size;
        this.f36487c = auctionResponseFetcher;
        this.f36488d = loadTaskConfig;
        this.f36489e = networkLoadApi;
        this.f36490f = analytics;
        this.f36491g = adLoadTaskListener;
        this.f36492h = adLayoutFactory;
        this.f36493i = timerFactory;
        this.f36494j = taskFinishedExecutor;
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> mapA = R5.f35675a.a(bundle);
        for (String str : mapA.keySet()) {
            String strValueOf = String.valueOf(mapA.get(str));
            InterfaceC3527i1.c.f37355a.a(new C3577l1.l(str + C3411b4.j.f36696b + strValueOf)).a(this.f36490f);
        }
    }

    @Override // com.ironsource.InterfaceC3817z2
    public void onBannerLoadFail(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        a(C3769w5.f39730a.c(description));
    }

    @Override // com.ironsource.InterfaceC3817z2
    public void onBannerLoadSuccess(@NotNull final L9 adInstance, @NotNull final C3517h8 adContainer) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        this.f36494j.execute(new Runnable() { // from class: com.ironsource.zj
            @Override // java.lang.Runnable
            public final void run() {
                C3410b3.a(this.f40001a, adInstance, adContainer);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        this.f36495k = new C3531i5();
        this.f36490f.a(new C3577l1.s(this.f36488d.f()), new C3577l1.n(this.f36488d.g().b()), new C3577l1.c(this.f36486b), new C3577l1.b(this.f36485a.getAdId$mediationsdk_release()));
        InterfaceC3527i1.c.f37355a.a().a(this.f36490f);
        a(this.f36485a.getExtraParams());
        long jH = this.f36488d.h();
        Lf.c cVar = this.f36493i;
        Lf.b bVar = new Lf.b();
        bVar.b(jH);
        kotlin.m mVar = kotlin.m.f77947a;
        Lf lfA = cVar.a(bVar);
        this.f36496l = lfA;
        if (lfA != null) {
            lfA.a(new a());
        }
        Object objA = this.f36487c.a();
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
        if (thM8234exceptionOrNullimpl != null) {
            Intrinsics.checkNotNull(thM8234exceptionOrNullimpl, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.error.ISException");
            a(((C3432c8) thM8234exceptionOrNullimpl).a());
            objA = null;
        }
        C3528i2 c3528i2 = (C3528i2) objA;
        if (c3528i2 == null) {
            return;
        }
        InterfaceC3647p1 interfaceC3647p1 = this.f36490f;
        String strB = c3528i2.b();
        if (strB != null) {
            interfaceC3647p1.a(new C3577l1.d(strB));
        }
        JSONObject jSONObjectF = c3528i2.f();
        if (jSONObjectF != null) {
            interfaceC3647p1.a(new C3577l1.m(jSONObjectF));
        }
        String strA = c3528i2.a();
        if (strA != null) {
            interfaceC3647p1.a(new C3577l1.g(strA));
        }
        EnumC3602m9 enumC3602m9G = this.f36488d.g();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        C3483f8 c3483f8 = new C3483f8(AdapterUtils.dpToPixels(applicationContext, this.f36486b.getWidth()), AdapterUtils.dpToPixels(applicationContext, this.f36486b.getHeight()), this.f36486b.getSizeDescription());
        Gc gc2 = new Gc();
        gc2.a(this);
        L9 adInstance = new M9(this.f36485a.getProviderName$mediationsdk_release().value(), gc2).a(enumC3602m9G.b(EnumC3602m9.Bidder)).a(c3483f8).b(this.f36488d.i()).a(this.f36485a.getAdId$mediationsdk_release()).a(kotlin.collections.o0.plus(new C3571kc().a(), R5.f35675a.a(this.f36485a.getExtraParams()))).a();
        C3725tc c3725tc = new C3725tc(c3528i2, this.f36488d.j());
        this.f36497m = new V1(new C3585l9(this.f36485a.getInstanceId(), enumC3602m9G.b(), c3528i2.a()), new com.ironsource.mediationsdk.d(), c3528i2.c());
        InterfaceC3527i1.d.f37364a.c().a(this.f36490f);
        InterfaceC3691rc interfaceC3691rc = this.f36489e;
        Intrinsics.checkNotNullExpressionValue(adInstance, "adInstance");
        interfaceC3691rc.a(adInstance, c3725tc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3410b3 this$0, L9 adInstance, C3517h8 adContainer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInstance, "$adInstance");
        Intrinsics.checkNotNullParameter(adContainer, "$adContainer");
        if (this$0.f36498n) {
            return;
        }
        this$0.f36498n = true;
        Lf lf = this$0.f36496l;
        if (lf != null) {
            lf.cancel();
        }
        C3531i5 c3531i5 = this$0.f36495k;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        InterfaceC3527i1.c.f37355a.a(new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f36490f);
        V1 v12 = this$0.f36497m;
        if (v12 != null) {
            v12.c("onBannerLoadSuccess");
        }
        C2 c22 = this$0.f36492h;
        V1 v13 = this$0.f36497m;
        Intrinsics.checkNotNull(v13);
        this$0.f36491g.a(c22.a(adInstance, adContainer, v13));
    }

    public /* synthetic */ C3410b3(BannerAdRequest bannerAdRequest, AdSize adSize, InterfaceC3578l2 interfaceC3578l2, Ab ab2, InterfaceC3691rc interfaceC3691rc, InterfaceC3647p1 interfaceC3647p1, T t10, C2 c22, Lf.c cVar, Executor executor, int i10, kotlin.jvm.internal.l lVar) {
        this(bannerAdRequest, adSize, interfaceC3578l2, ab2, interfaceC3691rc, interfaceC3647p1, t10, c22, (i10 & 256) != 0 ? new Lf.d() : cVar, (i10 & 512) != 0 ? S7.f35745a.c() : executor);
    }

    public final void a(@NotNull final IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f36494j.execute(new Runnable() { // from class: com.ironsource.ak
            @Override // java.lang.Runnable
            public final void run() {
                C3410b3.a(this.f36460a, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3410b3 this$0, IronSourceError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        if (this$0.f36498n) {
            return;
        }
        this$0.f36498n = true;
        Lf lf = this$0.f36496l;
        if (lf != null) {
            lf.cancel();
        }
        InterfaceC3527i1.c.a aVar = InterfaceC3527i1.c.f37355a;
        C3577l1.j jVar = new C3577l1.j(error.getErrorCode());
        C3577l1.k kVar = new C3577l1.k(error.getErrorMessage());
        C3531i5 c3531i5 = this$0.f36495k;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        aVar.a(jVar, kVar, new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f36490f);
        V1 v12 = this$0.f36497m;
        if (v12 != null) {
            v12.a("onBannerLoadFail");
        }
        this$0.f36491g.b(error);
    }
}

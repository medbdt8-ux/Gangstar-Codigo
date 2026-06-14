package com.ironsource;

import android.os.Bundle;
import com.ironsource.C3411b4;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.Lf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAd;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Hd implements InterfaceC3826zb, InterfaceC3430c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final RewardedAdRequest f35062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Ab f35063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final T<RewardedAd> f35064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3578l2 f35065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final InterfaceC3691rc f35066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f35067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final InterfaceC3424c0<RewardedAd> f35068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Lf.c f35069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Executor f35070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C3531i5 f35071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Lf f35072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private V1 f35073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35074m;

    public static final class a implements Lf.a {
        a() {
        }

        @Override // com.ironsource.Lf.a
        public void a() {
            Hd.this.a(C3769w5.f39730a.s());
        }
    }

    public Hd(@NotNull RewardedAdRequest adRequest, @NotNull Ab loadTaskConfig, @NotNull T<RewardedAd> adLoadTaskListener, @NotNull InterfaceC3578l2 auctionResponseFetcher, @NotNull InterfaceC3691rc networkLoadApi, @NotNull InterfaceC3647p1 analytics, @NotNull InterfaceC3424c0<RewardedAd> adObjectFactory, @NotNull Lf.c timerFactory, @NotNull Executor taskFinishedExecutor) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(loadTaskConfig, "loadTaskConfig");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(auctionResponseFetcher, "auctionResponseFetcher");
        Intrinsics.checkNotNullParameter(networkLoadApi, "networkLoadApi");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(adObjectFactory, "adObjectFactory");
        Intrinsics.checkNotNullParameter(timerFactory, "timerFactory");
        Intrinsics.checkNotNullParameter(taskFinishedExecutor, "taskFinishedExecutor");
        this.f35062a = adRequest;
        this.f35063b = loadTaskConfig;
        this.f35064c = adLoadTaskListener;
        this.f35065d = auctionResponseFetcher;
        this.f35066e = networkLoadApi;
        this.f35067f = analytics;
        this.f35068g = adObjectFactory;
        this.f35069h = timerFactory;
        this.f35070i = taskFinishedExecutor;
    }

    @Override // com.ironsource.InterfaceC3430c6
    public void a(@NotNull final L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        this.f35070i.execute(new Runnable() { // from class: com.ironsource.xh
            @Override // java.lang.Runnable
            public final void run() {
                Hd.a(this.f39857a, adInstance);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        this.f35071j = new C3531i5();
        this.f35067f.a(new C3577l1.s(this.f35063b.f()), new C3577l1.n(this.f35063b.g().b()), new C3577l1.b(this.f35062a.getAdId$mediationsdk_release()));
        InterfaceC3527i1.c.f37355a.a().a(this.f35067f);
        a(this.f35062a.getExtraParams());
        long jH = this.f35063b.h();
        Lf.c cVar = this.f35069h;
        Lf.b bVar = new Lf.b();
        bVar.b(jH);
        kotlin.m mVar = kotlin.m.f77947a;
        Lf lfA = cVar.a(bVar);
        this.f35072k = lfA;
        if (lfA != null) {
            lfA.a(new a());
        }
        Object objA = this.f35065d.a();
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
        InterfaceC3647p1 interfaceC3647p1 = this.f35067f;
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
        EnumC3602m9 enumC3602m9G = this.f35063b.g();
        C3413b6 c3413b6 = new C3413b6();
        c3413b6.a(this);
        L9 adInstance = new M9(this.f35062a.getProviderName$mediationsdk_release().value(), c3413b6).a(enumC3602m9G.b(EnumC3602m9.Bidder)).b(this.f35063b.i()).c().a(this.f35062a.getAdId$mediationsdk_release()).a(kotlin.collections.o0.plus(new C3571kc().a(), R5.f35675a.a(this.f35062a.getExtraParams()))).a();
        InterfaceC3647p1 interfaceC3647p12 = this.f35067f;
        String strE = adInstance.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        interfaceC3647p12.a(new C3577l1.b(strE));
        C3725tc c3725tc = new C3725tc(c3528i2, this.f35063b.j());
        this.f35073l = new V1(new C3585l9(this.f35062a.getInstanceId(), enumC3602m9G.b(), c3528i2.a()), new com.ironsource.mediationsdk.d(), c3528i2.c());
        InterfaceC3527i1.d.f37364a.c().a(this.f35067f);
        InterfaceC3691rc interfaceC3691rc = this.f35066e;
        Intrinsics.checkNotNullExpressionValue(adInstance, "adInstance");
        interfaceC3691rc.a(adInstance, c3725tc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Hd this$0, L9 adInstance) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInstance, "$adInstance");
        if (this$0.f35074m) {
            return;
        }
        this$0.f35074m = true;
        Lf lf = this$0.f35072k;
        if (lf != null) {
            lf.cancel();
        }
        C3531i5 c3531i5 = this$0.f35071j;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        InterfaceC3527i1.c.f37355a.a(new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f35067f);
        V1 v12 = this$0.f35073l;
        if (v12 != null) {
            v12.c("onAdInstanceLoadSuccess");
        }
        InterfaceC3424c0<RewardedAd> interfaceC3424c0 = this$0.f35068g;
        V1 v13 = this$0.f35073l;
        Intrinsics.checkNotNull(v13);
        this$0.f35064c.a(interfaceC3424c0.a(adInstance, v13));
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> mapA = R5.f35675a.a(bundle);
        for (String str : mapA.keySet()) {
            String strValueOf = String.valueOf(mapA.get(str));
            InterfaceC3527i1.c.f37355a.a(new C3577l1.l(str + C3411b4.j.f36696b + strValueOf)).a(this.f35067f);
        }
    }

    public /* synthetic */ Hd(RewardedAdRequest rewardedAdRequest, Ab ab2, T t10, InterfaceC3578l2 interfaceC3578l2, InterfaceC3691rc interfaceC3691rc, InterfaceC3647p1 interfaceC3647p1, InterfaceC3424c0 interfaceC3424c0, Lf.c cVar, Executor executor, int i10, kotlin.jvm.internal.l lVar) {
        this(rewardedAdRequest, ab2, t10, interfaceC3578l2, interfaceC3691rc, interfaceC3647p1, interfaceC3424c0, (i10 & 128) != 0 ? new Lf.d() : cVar, (i10 & 256) != 0 ? S7.f35745a.c() : executor);
    }

    @Override // com.ironsource.InterfaceC3430c6
    public void a(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        a(C3769w5.f39730a.c(description));
    }

    public final void a(@NotNull final IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f35070i.execute(new Runnable() { // from class: com.ironsource.yh
            @Override // java.lang.Runnable
            public final void run() {
                Hd.a(this.f39929a, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Hd this$0, IronSourceError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        if (this$0.f35074m) {
            return;
        }
        this$0.f35074m = true;
        Lf lf = this$0.f35072k;
        if (lf != null) {
            lf.cancel();
        }
        InterfaceC3527i1.c.a aVar = InterfaceC3527i1.c.f37355a;
        C3577l1.j jVar = new C3577l1.j(error.getErrorCode());
        C3577l1.k kVar = new C3577l1.k(error.getErrorMessage());
        C3531i5 c3531i5 = this$0.f35071j;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        aVar.a(jVar, kVar, new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f35067f);
        V1 v12 = this$0.f35073l;
        if (v12 != null) {
            v12.a("onAdInstanceLoadFail");
        }
        this$0.f35064c.b(error);
    }
}

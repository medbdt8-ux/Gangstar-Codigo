package com.ironsource;

import android.os.Bundle;
import com.ironsource.C3411b4;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.Lf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.v9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3756v9 implements InterfaceC3826zb, InterfaceC3430c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterstitialAdRequest f39655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Ab f39656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final T<InterstitialAd> f39657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3578l2 f39658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final InterfaceC3691rc f39659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f39660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final InterfaceC3424c0<InterstitialAd> f39661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Lf.c f39662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Executor f39663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C3531i5 f39664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Lf f39665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private V1 f39666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39667m;

    /* JADX INFO: renamed from: com.ironsource.v9$a */
    public static final class a implements Lf.a {
        a() {
        }

        @Override // com.ironsource.Lf.a
        public void a() {
            C3756v9.this.a(C3769w5.f39730a.s());
        }
    }

    public C3756v9(@NotNull InterstitialAdRequest adRequest, @NotNull Ab loadTaskConfig, @NotNull T<InterstitialAd> adLoadTaskListener, @NotNull InterfaceC3578l2 auctionResponseFetcher, @NotNull InterfaceC3691rc networkLoadApi, @NotNull InterfaceC3647p1 analytics, @NotNull InterfaceC3424c0<InterstitialAd> adObjectFactory, @NotNull Lf.c timerFactory, @NotNull Executor taskFinishedExecutor) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(loadTaskConfig, "loadTaskConfig");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(auctionResponseFetcher, "auctionResponseFetcher");
        Intrinsics.checkNotNullParameter(networkLoadApi, "networkLoadApi");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(adObjectFactory, "adObjectFactory");
        Intrinsics.checkNotNullParameter(timerFactory, "timerFactory");
        Intrinsics.checkNotNullParameter(taskFinishedExecutor, "taskFinishedExecutor");
        this.f39655a = adRequest;
        this.f39656b = loadTaskConfig;
        this.f39657c = adLoadTaskListener;
        this.f39658d = auctionResponseFetcher;
        this.f39659e = networkLoadApi;
        this.f39660f = analytics;
        this.f39661g = adObjectFactory;
        this.f39662h = timerFactory;
        this.f39663i = taskFinishedExecutor;
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> mapA = R5.f35675a.a(bundle);
        for (String str : mapA.keySet()) {
            String strValueOf = String.valueOf(mapA.get(str));
            InterfaceC3527i1.c.f37355a.a(new C3577l1.l(str + C3411b4.j.f36696b + strValueOf)).a(this.f39660f);
        }
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        this.f39664j = new C3531i5();
        this.f39660f.a(new C3577l1.s(this.f39656b.f()), new C3577l1.n(this.f39656b.g().b()), new C3577l1.b(this.f39655a.getAdId$mediationsdk_release()));
        InterfaceC3527i1.c.f37355a.a().a(this.f39660f);
        a(this.f39655a.getExtraParams());
        long jH = this.f39656b.h();
        Lf.c cVar = this.f39662h;
        Lf.b bVar = new Lf.b();
        bVar.b(jH);
        kotlin.m mVar = kotlin.m.f77947a;
        Lf lfA = cVar.a(bVar);
        this.f39665k = lfA;
        if (lfA != null) {
            lfA.a(new a());
        }
        Object objA = this.f39658d.a();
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
        InterfaceC3647p1 interfaceC3647p1 = this.f39660f;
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
        EnumC3602m9 enumC3602m9G = this.f39656b.g();
        C3413b6 c3413b6 = new C3413b6();
        c3413b6.a(this);
        L9 adInstance = new M9(this.f39655a.getProviderName$mediationsdk_release().value(), c3413b6).a(enumC3602m9G.b(EnumC3602m9.Bidder)).b(this.f39656b.i()).a(this.f39655a.getAdId$mediationsdk_release()).a(kotlin.collections.o0.plus(new C3571kc().a(), R5.f35675a.a(this.f39655a.getExtraParams()))).a();
        InterfaceC3647p1 interfaceC3647p12 = this.f39660f;
        String strE = adInstance.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        interfaceC3647p12.a(new C3577l1.b(strE));
        C3725tc c3725tc = new C3725tc(c3528i2, this.f39656b.j());
        this.f39666l = new V1(new C3585l9(this.f39655a.getInstanceId(), enumC3602m9G.b(), c3528i2.a()), new com.ironsource.mediationsdk.d(), c3528i2.c());
        InterfaceC3527i1.d.f37364a.c().a(this.f39660f);
        InterfaceC3691rc interfaceC3691rc = this.f39659e;
        Intrinsics.checkNotNullExpressionValue(adInstance, "adInstance");
        interfaceC3691rc.a(adInstance, c3725tc);
    }

    @Override // com.ironsource.InterfaceC3430c6
    public void a(@NotNull final L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        this.f39663i.execute(new Runnable() { // from class: com.ironsource.pm
            @Override // java.lang.Runnable
            public final void run() {
                C3756v9.a(this.f38691a, adInstance);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3756v9 this$0, L9 adInstance) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInstance, "$adInstance");
        if (this$0.f39667m) {
            return;
        }
        this$0.f39667m = true;
        Lf lf = this$0.f39665k;
        if (lf != null) {
            lf.cancel();
        }
        C3531i5 c3531i5 = this$0.f39664j;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        InterfaceC3527i1.c.f37355a.a(new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f39660f);
        V1 v12 = this$0.f39666l;
        if (v12 != null) {
            v12.c("onAdInstanceDidLoad");
        }
        InterfaceC3424c0<InterstitialAd> interfaceC3424c0 = this$0.f39661g;
        V1 v13 = this$0.f39666l;
        Intrinsics.checkNotNull(v13);
        this$0.f39657c.a(interfaceC3424c0.a(adInstance, v13));
    }

    public /* synthetic */ C3756v9(InterstitialAdRequest interstitialAdRequest, Ab ab2, T t10, InterfaceC3578l2 interfaceC3578l2, InterfaceC3691rc interfaceC3691rc, InterfaceC3647p1 interfaceC3647p1, InterfaceC3424c0 interfaceC3424c0, Lf.c cVar, Executor executor, int i10, kotlin.jvm.internal.l lVar) {
        this(interstitialAdRequest, ab2, t10, interfaceC3578l2, interfaceC3691rc, interfaceC3647p1, interfaceC3424c0, (i10 & 128) != 0 ? new Lf.d() : cVar, (i10 & 256) != 0 ? S7.f35745a.c() : executor);
    }

    @Override // com.ironsource.InterfaceC3430c6
    public void a(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        a(C3769w5.f39730a.c(description));
    }

    public final void a(@NotNull final IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f39663i.execute(new Runnable() { // from class: com.ironsource.om
            @Override // java.lang.Runnable
            public final void run() {
                C3756v9.a(this.f38607a, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3756v9 this$0, IronSourceError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        if (this$0.f39667m) {
            return;
        }
        this$0.f39667m = true;
        Lf lf = this$0.f39665k;
        if (lf != null) {
            lf.cancel();
        }
        InterfaceC3527i1.c.a aVar = InterfaceC3527i1.c.f37355a;
        C3577l1.j jVar = new C3577l1.j(error.getErrorCode());
        C3577l1.k kVar = new C3577l1.k(error.getErrorMessage());
        C3531i5 c3531i5 = this$0.f39664j;
        if (c3531i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskStartedTime");
            c3531i5 = null;
        }
        aVar.a(jVar, kVar, new C3577l1.f(C3531i5.a(c3531i5))).a(this$0.f39660f);
        V1 v12 = this$0.f39666l;
        if (v12 != null) {
            v12.a("onAdInstanceDidFailToLoad");
        }
        this$0.f39657c.b(error);
    }
}

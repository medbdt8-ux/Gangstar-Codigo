package com.ironsource;

import android.app.Activity;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.M8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.t9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3722t9 implements InterfaceC3447d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private L9 f39510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private InterfaceC3389a0 f39511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private W1 f39512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private InterfaceC3647p1 f39513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private InterfaceC3538ic f39514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Kf f39515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private M8 f39516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private M8.a f39517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Map<String, C3722t9> f39518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private InterstitialAdInfo f39519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private InterfaceC3739u9 f39520k;

    public C3722t9(@NotNull L9 adInstance, @NotNull InterfaceC3389a0 adNetworkShow, @NotNull W1 auctionDataReporter, @NotNull InterfaceC3647p1 analytics, @NotNull InterfaceC3538ic networkDestroyAPI, @NotNull Kf threadManager, @NotNull M8 sessionDepthService, @NotNull M8.a sessionDepthServiceEditor, @NotNull Map<String, C3722t9> retainer) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(adNetworkShow, "adNetworkShow");
        Intrinsics.checkNotNullParameter(auctionDataReporter, "auctionDataReporter");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(networkDestroyAPI, "networkDestroyAPI");
        Intrinsics.checkNotNullParameter(threadManager, "threadManager");
        Intrinsics.checkNotNullParameter(sessionDepthService, "sessionDepthService");
        Intrinsics.checkNotNullParameter(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        Intrinsics.checkNotNullParameter(retainer, "retainer");
        this.f39510a = adInstance;
        this.f39511b = adNetworkShow;
        this.f39512c = auctionDataReporter;
        this.f39513d = analytics;
        this.f39514e = networkDestroyAPI;
        this.f39515f = threadManager;
        this.f39516g = sessionDepthService;
        this.f39517h = sessionDepthServiceEditor;
        this.f39518i = retainer;
        String strF = adInstance.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adInstance.instanceId");
        String strE = this.f39510a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        this.f39519j = new InterstitialAdInfo(strF, strE);
        C3413b6 c3413b6 = new C3413b6();
        this.f39510a.a(c3413b6);
        c3413b6.a(this);
    }

    public final void a(@NotNull InterstitialAdInfo interstitialAdInfo) {
        Intrinsics.checkNotNullParameter(interstitialAdInfo, "<set-?>");
        this.f39519j = interstitialAdInfo;
    }

    @NotNull
    public final InterstitialAdInfo b() {
        return this.f39519j;
    }

    @Nullable
    public final InterfaceC3739u9 c() {
        return this.f39520k;
    }

    public final boolean d() {
        boolean zA = this.f39511b.a(this.f39510a);
        InterfaceC3527i1.a.f37341a.a(zA).a(this.f39513d);
        return zA;
    }

    protected final void finalize() {
        a();
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC3527i1.a.f37341a.f(new InterfaceC3594m1[0]).a(this.f39513d);
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidClick() {
        InterfaceC3527i1.a.f37341a.a().a(this.f39513d);
        this.f39515f.a(new Runnable() { // from class: com.ironsource.cm
            @Override // java.lang.Runnable
            public final void run() {
                C3722t9.b(this.f36885a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidDismiss() {
        this.f39518i.remove(this.f39519j.getAdId());
        InterfaceC3527i1.a.f37341a.a(new InterfaceC3594m1[0]).a(this.f39513d);
        this.f39515f.a(new Runnable() { // from class: com.ironsource.em
            @Override // java.lang.Runnable
            public final void run() {
                C3722t9.c(this.f37066a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidReward(@Nullable String str, int i10) {
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidShow() {
        M8 m82 = this.f39516g;
        IronSource.a aVar = IronSource.a.INTERSTITIAL;
        InterfaceC3527i1.a.f37341a.b(new C3577l1.w(m82.a(aVar))).a(this.f39513d);
        this.f39517h.b(aVar);
        this.f39512c.b("onAdInstanceDidShow");
        this.f39515f.a(new Runnable() { // from class: com.ironsource.dm
            @Override // java.lang.Runnable
            public final void run() {
                C3722t9.d(this.f36975a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3722t9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3739u9 interfaceC3739u9 = this$0.f39520k;
        if (interfaceC3739u9 != null) {
            interfaceC3739u9.onAdInstanceDidClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C3722t9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3739u9 interfaceC3739u9 = this$0.f39520k;
        if (interfaceC3739u9 != null) {
            interfaceC3739u9.onAdInstanceDidDismiss();
        }
    }

    public final void a(@Nullable InterfaceC3739u9 interfaceC3739u9) {
        this.f39520k = interfaceC3739u9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C3722t9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3739u9 interfaceC3739u9 = this$0.f39520k;
        if (interfaceC3739u9 != null) {
            interfaceC3739u9.onAdInstanceDidShow();
        }
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f39518i.put(this.f39519j.getAdId(), this);
        if (!this.f39511b.a(this.f39510a)) {
            a(C3769w5.f39730a.t());
        } else {
            InterfaceC3527i1.a.f37341a.d(new InterfaceC3594m1[0]).a(this.f39513d);
            this.f39511b.a(activity, this.f39510a);
        }
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void a(@Nullable String str) {
        a(C3769w5.f39730a.c(new IronSourceError(0, str)));
    }

    private final void a(final IronSourceError ironSourceError) {
        this.f39518i.remove(this.f39519j.getAdId());
        InterfaceC3527i1.a.f37341a.a(new C3577l1.j(ironSourceError.getErrorCode()), new C3577l1.k(ironSourceError.getErrorMessage())).a(this.f39513d);
        this.f39515f.a(new Runnable() { // from class: com.ironsource.fm
            @Override // java.lang.Runnable
            public final void run() {
                C3722t9.a(this.f37178a, ironSourceError);
            }
        });
    }

    public /* synthetic */ C3722t9(L9 l92, InterfaceC3389a0 interfaceC3389a0, W1 w12, InterfaceC3647p1 interfaceC3647p1, InterfaceC3538ic interfaceC3538ic, Kf kf, M8 m82, M8.a aVar, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this(l92, interfaceC3389a0, w12, interfaceC3647p1, (i10 & 16) != 0 ? new C3554jc() : interfaceC3538ic, (i10 & 32) != 0 ? S7.f35745a : kf, (i10 & 64) != 0 ? Ib.f35102s.d().s() : m82, (i10 & 128) != 0 ? Ib.f35102s.a().h() : aVar, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3722t9 this$0, IronSourceError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        InterfaceC3739u9 interfaceC3739u9 = this$0.f39520k;
        if (interfaceC3739u9 != null) {
            interfaceC3739u9.onAdInstanceDidFailedToShow(error);
        }
    }

    public final void a() {
        Kf.a(this.f39515f, new Runnable() { // from class: com.ironsource.gm
            @Override // java.lang.Runnable
            public final void run() {
                C3722t9.a(this.f37242a);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3722t9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3527i1.d.f37364a.b().a(this$0.f39513d);
        this$0.f39514e.a(this$0.f39510a);
    }
}

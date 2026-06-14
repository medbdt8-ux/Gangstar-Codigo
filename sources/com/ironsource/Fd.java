package com.ironsource;

import android.app.Activity;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.M8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Fd implements InterfaceC3447d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private L9 f34927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private InterfaceC3389a0 f34928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private W1 f34929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private InterfaceC3647p1 f34930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private InterfaceC3538ic f34931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Kf f34932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private M8 f34933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private M8.a f34934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Map<String, Fd> f34935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private RewardedAdInfo f34936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Gd f34937k;

    public Fd(@NotNull L9 adInstance, @NotNull InterfaceC3389a0 adNetworkShow, @NotNull W1 auctionDataReporter, @NotNull InterfaceC3647p1 analytics, @NotNull InterfaceC3538ic networkDestroyAPI, @NotNull Kf threadManager, @NotNull M8 sessionDepthService, @NotNull M8.a sessionDepthServiceEditor, @NotNull Map<String, Fd> retainer) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(adNetworkShow, "adNetworkShow");
        Intrinsics.checkNotNullParameter(auctionDataReporter, "auctionDataReporter");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(networkDestroyAPI, "networkDestroyAPI");
        Intrinsics.checkNotNullParameter(threadManager, "threadManager");
        Intrinsics.checkNotNullParameter(sessionDepthService, "sessionDepthService");
        Intrinsics.checkNotNullParameter(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        Intrinsics.checkNotNullParameter(retainer, "retainer");
        this.f34927a = adInstance;
        this.f34928b = adNetworkShow;
        this.f34929c = auctionDataReporter;
        this.f34930d = analytics;
        this.f34931e = networkDestroyAPI;
        this.f34932f = threadManager;
        this.f34933g = sessionDepthService;
        this.f34934h = sessionDepthServiceEditor;
        this.f34935i = retainer;
        String strF = adInstance.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adInstance.instanceId");
        String strE = this.f34927a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        this.f34936j = new RewardedAdInfo(strF, strE);
        C3413b6 c3413b6 = new C3413b6();
        this.f34927a.a(c3413b6);
        c3413b6.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Fd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Gd gd2 = this$0.f34937k;
        if (gd2 != null) {
            gd2.onRewardedAdShown();
        }
    }

    public final void a(@NotNull RewardedAdInfo rewardedAdInfo) {
        Intrinsics.checkNotNullParameter(rewardedAdInfo, "<set-?>");
        this.f34936j = rewardedAdInfo;
    }

    @NotNull
    public final RewardedAdInfo b() {
        return this.f34936j;
    }

    @Nullable
    public final Gd c() {
        return this.f34937k;
    }

    public final boolean d() {
        boolean zA = this.f34928b.a(this.f34927a);
        InterfaceC3527i1.a.f37341a.a(zA).a(this.f34930d);
        return zA;
    }

    protected final void finalize() {
        a();
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC3527i1.a.f37341a.f(new InterfaceC3594m1[0]).a(this.f34930d);
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidClick() {
        InterfaceC3527i1.a.f37341a.a().a(this.f34930d);
        this.f34932f.a(new Runnable() { // from class: com.ironsource.rh
            @Override // java.lang.Runnable
            public final void run() {
                Fd.b(this.f38871a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidDismiss() {
        this.f34935i.remove(this.f34936j.getAdId());
        InterfaceC3527i1.a.f37341a.a(new InterfaceC3594m1[0]).a(this.f34930d);
        this.f34932f.a(new Runnable() { // from class: com.ironsource.sh
            @Override // java.lang.Runnable
            public final void run() {
                Fd.c(this.f39448a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidReward(@Nullable String str, int i10) {
        C3577l1.u uVar = new C3577l1.u("Virtual Item");
        C3577l1.t tVar = new C3577l1.t(1);
        C3577l1.q qVar = new C3577l1.q("DefaultRewardedVideo");
        String strA = IronSourceUtils.a(System.currentTimeMillis(), this.f34927a.g());
        Intrinsics.checkNotNullExpressionValue(strA, "getTransId(System.curren…illis(), adInstance.name)");
        InterfaceC3527i1.a.f37341a.c(uVar, tVar, qVar, new C3577l1.y(strA)).a(this.f34930d);
        this.f34932f.a(new Runnable() { // from class: com.ironsource.qh
            @Override // java.lang.Runnable
            public final void run() {
                Fd.d(this.f38780a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void onAdInstanceDidShow() {
        M8 m82 = this.f34933g;
        IronSource.a aVar = IronSource.a.REWARDED_VIDEO;
        InterfaceC3527i1.a.f37341a.b(new C3577l1.w(m82.a(aVar))).a(this.f34930d);
        this.f34934h.b(aVar);
        this.f34929c.b("onAdInstanceDidShow");
        this.f34932f.a(new Runnable() { // from class: com.ironsource.uh
            @Override // java.lang.Runnable
            public final void run() {
                Fd.e(this.f39613a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Fd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Gd gd2 = this$0.f34937k;
        if (gd2 != null) {
            gd2.onRewardedAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Fd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Gd gd2 = this$0.f34937k;
        if (gd2 != null) {
            gd2.onRewardedAdDismissed();
        }
    }

    public final void a(@Nullable Gd gd2) {
        this.f34937k = gd2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Fd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Gd gd2 = this$0.f34937k;
        if (gd2 != null) {
            gd2.onUserEarnedReward();
        }
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34935i.put(this.f34936j.getAdId(), this);
        if (!this.f34928b.a(this.f34927a)) {
            a(C3769w5.f39730a.t());
        } else {
            InterfaceC3527i1.a.f37341a.d(new InterfaceC3594m1[0]).a(this.f34930d);
            this.f34928b.a(activity, this.f34927a);
        }
    }

    @Override // com.ironsource.InterfaceC3447d6
    public void a(@Nullable String str) {
        a(C3769w5.f39730a.c(new IronSourceError(0, str)));
    }

    private final void a(final IronSourceError ironSourceError) {
        this.f34935i.remove(this.f34936j.getAdId());
        InterfaceC3527i1.a.f37341a.a(new C3577l1.j(ironSourceError.getErrorCode()), new C3577l1.k(ironSourceError.getErrorMessage())).a(this.f34930d);
        this.f34932f.a(new Runnable() { // from class: com.ironsource.th
            @Override // java.lang.Runnable
            public final void run() {
                Fd.a(this.f39547a, ironSourceError);
            }
        });
    }

    public /* synthetic */ Fd(L9 l92, InterfaceC3389a0 interfaceC3389a0, W1 w12, InterfaceC3647p1 interfaceC3647p1, InterfaceC3538ic interfaceC3538ic, Kf kf, M8 m82, M8.a aVar, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this(l92, interfaceC3389a0, w12, interfaceC3647p1, (i10 & 16) != 0 ? new C3554jc() : interfaceC3538ic, (i10 & 32) != 0 ? S7.f35745a : kf, (i10 & 64) != 0 ? Ib.f35102s.d().s() : m82, (i10 & 128) != 0 ? Ib.f35102s.a().h() : aVar, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Fd this$0, IronSourceError error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        Gd gd2 = this$0.f34937k;
        if (gd2 != null) {
            gd2.onRewardedAdFailedToShow(error);
        }
    }

    public final void a() {
        Kf.a(this.f34932f, new Runnable() { // from class: com.ironsource.ph
            @Override // java.lang.Runnable
            public final void run() {
                Fd.a(this.f38679a);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Fd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3527i1.d.f37364a.b().a(this$0.f34930d);
        this$0.f34931e.a(this$0.f34927a);
    }
}

package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.M8;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class O2 implements B2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final L9 f35497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3517h8 f35498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final V1 f35499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f35500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final InterfaceC3538ic f35501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Kf f35502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final M8 f35503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final M8.a f35504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private BannerAdInfo f35505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private WeakReference<P2> f35506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private WeakReference<FrameLayout> f35507k;

    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            C3483f8 size = O2.this.d().getSize();
            ((FrameLayout) v10).addView(O2.this.d(), 0, new FrameLayout.LayoutParams(size.c(), size.a(), 17));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            ((FrameLayout) v10).removeAllViews();
        }
    }

    public O2(@NotNull L9 adInstance, @NotNull C3517h8 container, @NotNull V1 auctionDataReporter, @NotNull InterfaceC3647p1 analytics, @NotNull InterfaceC3538ic networkDestroyAPI, @NotNull Kf threadManager, @NotNull M8 sessionDepthService, @NotNull M8.a sessionDepthServiceEditor) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(auctionDataReporter, "auctionDataReporter");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(networkDestroyAPI, "networkDestroyAPI");
        Intrinsics.checkNotNullParameter(threadManager, "threadManager");
        Intrinsics.checkNotNullParameter(sessionDepthService, "sessionDepthService");
        Intrinsics.checkNotNullParameter(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        this.f35497a = adInstance;
        this.f35498b = container;
        this.f35499c = auctionDataReporter;
        this.f35500d = analytics;
        this.f35501e = networkDestroyAPI;
        this.f35502f = threadManager;
        this.f35503g = sessionDepthService;
        this.f35504h = sessionDepthServiceEditor;
        String strF = adInstance.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adInstance.instanceId");
        String strE = adInstance.e();
        Intrinsics.checkNotNullExpressionValue(strE, "adInstance.id");
        this.f35505i = new BannerAdInfo(strF, strE);
        this.f35506j = new WeakReference<>(null);
        this.f35507k = new WeakReference<>(null);
        Gc gc2 = new Gc();
        adInstance.a(gc2);
        gc2.a(this);
    }

    public final void a(@NotNull BannerAdInfo bannerAdInfo) {
        Intrinsics.checkNotNullParameter(bannerAdInfo, "<set-?>");
        this.f35505i = bannerAdInfo;
    }

    public final void b(@NotNull WeakReference<FrameLayout> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f35507k = value;
        FrameLayout frameLayout = value.get();
        if (frameLayout != null) {
            frameLayout.addOnAttachStateChangeListener(a());
        }
    }

    @NotNull
    public final BannerAdInfo c() {
        return this.f35505i;
    }

    protected final void finalize() {
        b();
    }

    @Override // com.ironsource.B2
    public void onBannerClick() {
        InterfaceC3527i1.a.f37341a.a().a(this.f35500d);
        this.f35502f.a(new Runnable() { // from class: com.ironsource.ki
            @Override // java.lang.Runnable
            public final void run() {
                O2.b(this.f37529a);
            }
        });
    }

    @Override // com.ironsource.B2
    public void onBannerShowSuccess() {
        M8 m82 = this.f35503g;
        IronSource.a aVar = IronSource.a.BANNER;
        InterfaceC3527i1.a.f37341a.f(new C3577l1.w(m82.a(aVar))).a(this.f35500d);
        this.f35504h.b(aVar);
        this.f35499c.b("onBannerShowSuccess");
        this.f35502f.a(new Runnable() { // from class: com.ironsource.ji
            @Override // java.lang.Runnable
            public final void run() {
                O2.c(this.f37461a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(O2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        P2 p22 = this$0.f35506j.get();
        if (p22 != null) {
            p22.onBannerAdShown();
        }
    }

    public final void a(@NotNull WeakReference<P2> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.f35506j = weakReference;
    }

    @NotNull
    public final C3517h8 d() {
        return this.f35498b;
    }

    @NotNull
    public final WeakReference<P2> e() {
        return this.f35506j;
    }

    @NotNull
    public final WeakReference<FrameLayout> f() {
        return this.f35507k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(O2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3527i1.d.f37364a.b().a(this$0.f35500d);
        this$0.f35501e.a(this$0.f35497a);
    }

    public final void b() {
        Kf.a(this.f35502f, new Runnable() { // from class: com.ironsource.ii
            @Override // java.lang.Runnable
            public final void run() {
                O2.a(this.f37416a);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(O2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        P2 p22 = this$0.f35506j.get();
        if (p22 != null) {
            p22.onBannerAdClicked();
        }
    }

    private final a a() {
        return new a();
    }

    public /* synthetic */ O2(L9 l92, C3517h8 c3517h8, V1 v12, InterfaceC3647p1 interfaceC3647p1, InterfaceC3538ic interfaceC3538ic, Kf kf, M8 m82, M8.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this(l92, c3517h8, v12, interfaceC3647p1, (i10 & 16) != 0 ? new C3554jc() : interfaceC3538ic, (i10 & 32) != 0 ? S7.f35745a : kf, (i10 & 64) != 0 ? Ib.f35102s.d().s() : m82, (i10 & 128) != 0 ? Ib.f35102s.a().h() : aVar);
    }
}

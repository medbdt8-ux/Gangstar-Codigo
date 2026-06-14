package com.ironsource;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ea implements Aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f34710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final V2 f34711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f34713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final I2 f34714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Ba f34715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final M2 f34716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final InterfaceC3610mf f34717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f34718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private L0 f34719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private InterfaceC3781x0 f34720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private N2 f34721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private Oa f34722m;

    public static final class a implements N2 {
        a() {
        }

        public void a() {
            Ea.this.n().onAdLeftApplication();
        }

        public void b() {
            Ea.this.n().k();
        }

        public void c() {
            Ea.this.n().i();
        }

        @Override // com.ironsource.J0
        public void e() {
            Ea.this.n().onAdClicked();
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m g() {
            a();
            return kotlin.m.f77947a;
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m h() {
            c();
            return kotlin.m.f77947a;
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m j() {
            b();
            return kotlin.m.f77947a;
        }
    }

    public static final class b implements L0 {
        b() {
        }

        @Override // com.ironsource.L0
        public void a(@NotNull C3696s0 adUnitCallback) {
            Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
            Ea.this.m().a(adUnitCallback);
        }

        @Override // com.ironsource.L0
        public void a(@Nullable IronSourceError ironSourceError) {
            Ea.this.m().a(ironSourceError);
        }
    }

    public static final class c implements InterfaceC3781x0 {
        c() {
        }

        @Override // com.ironsource.InterfaceC3781x0
        public void a(@NotNull LevelPlayAdInfo adInfo) {
            Intrinsics.checkNotNullParameter(adInfo, "adInfo");
            Ea.this.n().onAdDisplayed(adInfo);
        }

        @Override // com.ironsource.InterfaceC3781x0
        public void c(@Nullable IronSourceError ironSourceError) {
            Ea.this.n().d(ironSourceError);
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K2 f34727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC3512h3 f34728c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(K2 k22, AbstractC3512h3 abstractC3512h3) {
            super(0);
            this.f34727b = k22;
            this.f34728c = abstractC3512h3;
        }

        public final void a() {
            Ea.this.a(this.f34727b, this.f34728c);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K2 f34730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Long f34731c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(K2 k22, Long l10) {
            super(0);
            this.f34730b = k22;
            this.f34731c = l10;
        }

        public final void a() {
            Ea ea2 = Ea.this;
            ea2.a((Oa) new Ia(ea2, this.f34730b, this.f34731c));
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public static final class f implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K2 f34733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC3512h3 f34734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Long f34735d;

        static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ea f34736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ K2 f34737b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AbstractC3512h3 f34738c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ea ea2, K2 k22, AbstractC3512h3 abstractC3512h3) {
                super(0);
                this.f34736a = ea2;
                this.f34737b = k22;
                this.f34738c = abstractC3512h3;
            }

            public final void a() {
                this.f34736a.a(this.f34737b, this.f34738c);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        static final class b extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ea f34739a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ K2 f34740b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Long f34741c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Ea ea2, K2 k22, Long l10) {
                super(0);
                this.f34739a = ea2;
                this.f34740b = k22;
                this.f34741c = l10;
            }

            public final void a() {
                Ea ea2 = this.f34739a;
                ea2.a((Oa) new Ia(ea2, this.f34740b, this.f34741c));
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        f(K2 k22, AbstractC3512h3 abstractC3512h3, Long l10) {
            this.f34733b = k22;
            this.f34734c = abstractC3512h3;
            this.f34735d = l10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Ea.this.k().getViewTreeObserver().isAlive()) {
                Ea.this.k().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (ig.a(Ea.this.k(), new Rect())) {
                C3724tb.a((C3724tb) Ea.this.a(), AbstractRunnableC3403ae.f36448a.a(new a(Ea.this, this.f34733b, this.f34734c)), 0L, 2, (Object) null);
            } else {
                C3724tb.a((C3724tb) Ea.this.a(), AbstractRunnableC3403ae.f36448a.a(new b(Ea.this, this.f34733b, this.f34735d)), 0L, 2, (Object) null);
            }
        }
    }

    public Ea(@NotNull C3612n0 adTools, @NotNull V2 bannerContainer, long j10, long j11, @NotNull I2 bannerAdProperties, @NotNull Ba strategyListener, @NotNull M2 bannerAdUnitFactory, @NotNull InterfaceC3610mf taskScheduler, @NotNull InterfaceC3667q4 timeProvider) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        Intrinsics.checkNotNullParameter(bannerAdProperties, "bannerAdProperties");
        Intrinsics.checkNotNullParameter(strategyListener, "strategyListener");
        Intrinsics.checkNotNullParameter(bannerAdUnitFactory, "bannerAdUnitFactory");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f34710a = adTools;
        this.f34711b = bannerContainer;
        this.f34712c = j10;
        this.f34713d = j11;
        this.f34714e = bannerAdProperties;
        this.f34715f = strategyListener;
        this.f34716g = bannerAdUnitFactory;
        this.f34717h = taskScheduler;
        this.f34718i = timeProvider;
        this.f34719j = new b();
        this.f34720k = new c();
        this.f34721l = new a();
        this.f34722m = new Ga(this, false, 2, null);
    }

    @NotNull
    public final C3612n0 a() {
        return this.f34710a;
    }

    @Override // com.ironsource.Aa
    public void c() {
        this.f34722m.c();
    }

    @Override // com.ironsource.Aa
    public void d() {
        this.f34722m.d();
    }

    @NotNull
    public final N2 e() {
        return this.f34721l;
    }

    @Override // com.ironsource.Aa
    public void f() {
        this.f34722m.f();
    }

    @NotNull
    public final L0 g() {
        return this.f34719j;
    }

    @NotNull
    public final InterfaceC3781x0 h() {
        return this.f34720k;
    }

    @NotNull
    public final I2 i() {
        return this.f34714e;
    }

    @NotNull
    public final M2 j() {
        return this.f34716g;
    }

    @NotNull
    public final V2 k() {
        return this.f34711b;
    }

    public final long l() {
        return this.f34712c;
    }

    @NotNull
    public final Oa m() {
        return this.f34722m;
    }

    @NotNull
    public final Ba n() {
        return this.f34715f;
    }

    @NotNull
    public final InterfaceC3610mf o() {
        return this.f34717h;
    }

    @NotNull
    public final InterfaceC3667q4 p() {
        return this.f34718i;
    }

    public final long q() {
        return this.f34713d;
    }

    public final void r() {
        this.f34710a.e().h().h("Banner view is not visible");
    }

    public final void a(@NotNull L0 l02) {
        Intrinsics.checkNotNullParameter(l02, "<set-?>");
        this.f34719j = l02;
    }

    public final void b(@NotNull Ba ba2) {
        Intrinsics.checkNotNullParameter(ba2, "<set-?>");
        this.f34715f = ba2;
    }

    public final void a(@NotNull InterfaceC3781x0 interfaceC3781x0) {
        Intrinsics.checkNotNullParameter(interfaceC3781x0, "<set-?>");
        this.f34720k = interfaceC3781x0;
    }

    @Override // com.ironsource.Aa
    public void b() {
        this.f34722m.b();
    }

    public final void a(@NotNull N2 n22) {
        Intrinsics.checkNotNullParameter(n22, "<set-?>");
        this.f34721l = n22;
    }

    public final void a(@NotNull Oa oa2) {
        Intrinsics.checkNotNullParameter(oa2, "<set-?>");
        this.f34722m = oa2;
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f34710a.e().h().f("Banner Reload Strategy - " + message);
    }

    public final void a(@NotNull C3696s0 adUnitCallback, @NotNull K2 currentAdUnit, @Nullable K2 k22, @NotNull AbstractC3512h3 reloadReason, boolean z10, @Nullable Long l10) {
        kotlin.m mVar;
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadReason, "reloadReason");
        currentAdUnit.a(this.f34711b.getViewBinder(), this.f34720k);
        LevelPlayAdInfo levelPlayAdInfoC = adUnitCallback.c();
        if (levelPlayAdInfoC != null) {
            this.f34715f.onAdLoaded(levelPlayAdInfoC);
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            IronLog.INTERNAL.error(C3612n0.a(this.f34710a, "adInfo is null in handleLoadSuccess", (String) null, 2, (Object) null));
        }
        if (k22 != null) {
            k22.a(false);
        }
        if (z10) {
            this.f34722m = new Ka(this, currentAdUnit);
        } else {
            a(currentAdUnit, reloadReason, l10);
        }
    }

    public /* synthetic */ Ea(C3612n0 c3612n0, V2 v22, long j10, long j11, I2 i22, Ba ba2, M2 m22, InterfaceC3610mf interfaceC3610mf, InterfaceC3667q4 interfaceC3667q4, int i10, kotlin.jvm.internal.l lVar) {
        this(c3612n0, v22, j10, j11, i22, ba2, m22, (i10 & 128) != 0 ? new T6(U6.a(c3612n0.a())) : interfaceC3610mf, interfaceC3667q4);
    }

    public final void a(@Nullable IronSourceError ironSourceError, @NotNull K2 currentAdUnit, @NotNull AbstractC3512h3 reloadReason, boolean z10, boolean z11, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadReason, "reloadReason");
        this.f34715f.b(ironSourceError);
        if (z11) {
            this.f34722m = new Ka(this, currentAdUnit);
        } else if (z10) {
            a(currentAdUnit, reloadReason, l10);
        } else {
            a(currentAdUnit, reloadReason);
        }
    }

    public final void a(@NotNull final K2 currentAdUnit, @NotNull final AbstractC3512h3 reloadReason, @Nullable final Long l10) {
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadReason, "reloadReason");
        C3724tb.a(this.f34710a, new Runnable() { // from class: com.ironsource.oh
            @Override // java.lang.Runnable
            public final void run() {
                Ea.a(this.f38596a, currentAdUnit, reloadReason, l10);
            }
        }, 0L, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Ea this$0, K2 currentAdUnit, AbstractC3512h3 reloadReason, Long l10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(currentAdUnit, "$currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadReason, "$reloadReason");
        if (ig.a(this$0.f34711b, new Rect())) {
            C3724tb.a((C3724tb) this$0.f34710a, AbstractRunnableC3403ae.f36448a.a(this$0.new d(currentAdUnit, reloadReason)), 0L, 2, (Object) null);
        } else if (!this$0.f34711b.getViewTreeObserver().isAlive()) {
            C3724tb.a((C3724tb) this$0.f34710a, AbstractRunnableC3403ae.f36448a.a(this$0.new e(currentAdUnit, l10)), 0L, 2, (Object) null);
        } else {
            this$0.f34711b.getViewTreeObserver().addOnGlobalLayoutListener(this$0.new f(currentAdUnit, reloadReason, l10));
        }
    }

    public final void a(@NotNull K2 currentAdUnit, @NotNull AbstractC3512h3 reloadReason) {
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadReason, "reloadReason");
        K2 k2A = this.f34716g.a(false);
        La la2 = new La(this, currentAdUnit, k2A, this.f34718i.a());
        a(reloadReason);
        this.f34722m = la2;
        k2A.a(this.f34719j);
    }

    private final void a(AbstractC3512h3 abstractC3512h3) {
        this.f34710a.e().h().a(abstractC3512h3.c(), abstractC3512h3.b(), abstractC3512h3.a());
    }

    @Override // com.ironsource.Aa
    public void a(@NotNull Ba listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f34715f = listener;
    }
}

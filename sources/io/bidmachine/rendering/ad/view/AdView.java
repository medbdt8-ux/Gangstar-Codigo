package io.bidmachine.rendering.ad.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import e9.r;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.animation.i;
import io.bidmachine.rendering.internal.c;
import io.bidmachine.rendering.internal.controller.s;
import io.bidmachine.rendering.internal.controller.u;
import io.bidmachine.rendering.internal.g;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.internal.z;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UiUtils;
import io.bidmachine.util.UiUtilsKt;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.util.ViewUtilsKt;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.q;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t9.e;
import t9.k;
import w9.d;

/* JADX INFO: loaded from: classes9.dex */
public final class AdView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f63557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f63558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FrameLayout f63559c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.rendering.view.b f63560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.state.a f63561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.controller.a f63562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f63563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.c f63564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y f63565j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f63566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f63567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WeakReference f63568m;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f63569l = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFileCacheManager invoke() {
            oc.a mediaFileCacheManagerProvider = Rendering.getMediaFileCacheManagerProvider();
            if (mediaFileCacheManagerProvider != null) {
                return (MediaFileCacheManager) mediaFileCacheManagerProvider.invoke();
            }
            return null;
        }
    }

    private static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f63570a;

        public b(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            this.f63570a = new WeakReference(adView);
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(io.bidmachine.rendering.internal.controller.a adController, Error error) {
            Intrinsics.checkNotNullParameter(adController, "adController");
            Intrinsics.checkNotNullParameter(error, "error");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.M(error);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void b(io.bidmachine.rendering.internal.controller.a adController) {
            Intrinsics.checkNotNullParameter(adController, "adController");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.c0();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void c(io.bidmachine.rendering.internal.controller.a adController) {
            Intrinsics.checkNotNullParameter(adController, "adController");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.a0();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void d() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.i0();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void f() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.K();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void g() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.d0();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void h() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.H(new Error("Ad loading timeout after display"));
                adView.r();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void onAdClicked() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.Q();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(io.bidmachine.rendering.internal.controller.a adController) {
            Intrinsics.checkNotNullParameter(adController, "adController");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.U();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void b(k placeholderView) {
            Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.C(placeholderView);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void c() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.E();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(u adPhaseController) {
            Intrinsics.checkNotNullParameter(adPhaseController, "adPhaseController");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.x(adPhaseController);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void b() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.r();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(u uVar, Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.P(error);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(k placeholderView) {
            Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.J(placeholderView);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(PrivacySheetParams privacySheetParams) {
            Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.I(privacySheetParams);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.z(brokenCreativeEvent);
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.s
        public void a() {
            AdView adView = (AdView) this.f63570a.get();
            if (adView != null) {
                adView.collapse();
            }
        }
    }

    private static final class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f63571a;

        public c(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            this.f63571a = new WeakReference(adView);
        }

        @Override // io.bidmachine.rendering.internal.c.a
        public void a() {
            AdView adView = (AdView) this.f63571a.get();
            if (adView != null) {
                adView.e0();
            }
        }

        @Override // io.bidmachine.rendering.internal.c.a
        public void b() {
            AdView adView = (AdView) this.f63571a.get();
            if (adView != null) {
                adView.f0();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(@NotNull Context context, @NotNull v9.a adParams) {
        y yVarA;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adParams, "adParams");
        d dVar = new d("AdView");
        this.f63557a = dVar;
        this.f63558b = new q();
        FrameLayout frameLayout = new FrameLayout(context);
        this.f63559c = frameLayout;
        io.bidmachine.rendering.view.b bVar = new io.bidmachine.rendering.view.b(context);
        this.f63560e = bVar;
        addView(frameLayout, ViewUtils.createMatchParentParams());
        addView(bVar, ViewUtils.createMatchParentParams());
        g gVarA = g.f63965i.a();
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "tag.toString()");
        io.bidmachine.rendering.internal.state.c cVar = new io.bidmachine.rendering.internal.state.c(string, gVarA);
        this.f63561f = cVar;
        io.bidmachine.rendering.internal.state.b bVarO = cVar.o();
        this.f63562g = new io.bidmachine.rendering.internal.controller.r(context, adParams, new b(this), new i(bVarO, gVarA));
        e eVar = new e(context);
        this.f63563h = eVar;
        addView(eVar, ViewUtils.createMatchParentParams());
        eVar.a();
        this.f63564i = new io.bidmachine.rendering.internal.d(this, adParams.getVisibilityParams(), new c(this));
        Context appContext = context.getApplicationContext();
        v9.c background = adParams.getBackground();
        if (background != null) {
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            yVarA = z.a(background, appContext, new io.bidmachine.rendering.internal.repository.a(a.f63569l, bVarO, gVarA));
        } else {
            yVarA = null;
        }
        this.f63565j = yVarA;
        this.f63567l = false;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    private final void A(final Error error) {
        if (this.f63561f.a(false)) {
            n.a(this.f63557a, "notifyAdFailToLoad - %s", error);
            UiUtils.onUiThread(new Runnable() { // from class: e9.q
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.u(this.f54647a, error);
                }
            });
        }
    }

    private final void B(final PrivacySheetParams privacySheetParams) {
        UiUtils.onUiThread(new Runnable() { // from class: e9.i
            @Override // java.lang.Runnable
            public final void run() {
                AdView.v(this.f54634a, privacySheetParams);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(final k kVar) {
        n.b(this.f63557a, "hidePlaceholder (%s)", kVar);
        UiUtils.onUiThread(new t() { // from class: e9.o
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.w(this.f54643a, kVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(k placeholderView, AdView this$0) {
        Intrinsics.checkNotNullParameter(placeholderView, "$placeholderView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (placeholderView.getParent() == this$0) {
            return;
        }
        Utils.removeFromParent(placeholderView);
        this$0.addView(placeholderView, ViewUtils.createMatchParentParams());
        placeholderView.bringToFront();
        placeholderView.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        UiUtils.onUiThread(new t() { // from class: e9.g
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.L(this.f54631a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f63559c.removeAllViews();
        this$0.removeAllViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(AdView this$0, Error error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdFailToShow(this$0, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(final Error error) {
        if (this.f63561f.f()) {
            n.a(this.f63557a, "notifyAdFailToShow - %s", error);
            UiUtils.onUiThread(new Runnable() { // from class: e9.j
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.G(this.f54636a, error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(PrivacySheetParams privacySheetParams) {
        n.b(this.f63557a, "onOpenPrivacySheet", new Object[0]);
        B(privacySheetParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(final k kVar) {
        n.b(this.f63557a, "showPlaceholder (%s)", kVar);
        UiUtils.onUiThread(new t() { // from class: e9.p
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.D(kVar, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K() {
        this.f63563h.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f63558b.saveViewShowState(this$0);
        ExpandActivityKt.startExpandActivity(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(Error error) {
        A(error);
    }

    private final void N() {
        if (this.f63561f.b(true)) {
            n.b(this.f63557a, "notifyAdAppeared", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.d
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.O(this.f54628a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdAppeared(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(Error error) {
        n.a(this.f63557a, "onPreparingForShowFail - %s", error);
        H(new Error("No phase loaded"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        this.f63561f.e();
        n.b(this.f63557a, "notifyAdClicked", new Object[0]);
        UiUtils.onUiThread(new Runnable() { // from class: e9.n
            @Override // java.lang.Runnable
            public final void run() {
                AdView.R(this.f54642a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdClicked(this$0);
        }
    }

    private final void S() {
        if (this.f63561f.b(false)) {
            n.b(this.f63557a, "notifyAdDisappeared", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.a
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.T(this.f54625a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdDisappeared(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U() {
        if (this.f63561f.k()) {
            n.b(this.f63557a, "notifyAdExpired", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.b
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.V(this.f54626a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdExpired(this$0);
        }
    }

    private final void W() {
        if (this.f63561f.j()) {
            n.b(this.f63557a, "notifyAdFinished", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.f
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.X(this.f54630a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdFinished(this$0);
        }
    }

    private final void Y() {
        if (this.f63561f.a(true)) {
            n.b(this.f63557a, "notifyAdLoaded", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.l
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.Z(this.f54639a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdLoaded(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0() {
        if (this.f63561f.i()) {
            n.b(this.f63557a, "notifyAdShown", new Object[0]);
            UiUtils.onUiThread(new Runnable() { // from class: e9.k
                @Override // java.lang.Runnable
                public final void run() {
                    AdView.b0(this.f54638a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdShown(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0() {
        n.b(this.f63557a, "onPreparingForShowStarted", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        n.b(this.f63557a, "onViewOnScreen", new Object[0]);
        y yVar = this.f63565j;
        if (yVar != null) {
            yVar.a(this.f63557a, this, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : new y.a(0L, null, 3, null));
        }
        this.f63562g.d();
        this.f63562g.onShown();
        N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        n.b(this.f63557a, "onViewOutOfScreen", new Object[0]);
        g0();
    }

    private final void g0() {
        this.f63564i.stop();
        this.f63562g.f();
        S();
    }

    private final void h0() {
        if (this.f63567l && ViewUtils.isViewVisible(this)) {
            this.f63561f.l();
            this.f63564i.start();
            if (this.f63564i.b()) {
                e0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        this.f63563h.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(AdView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f63558b.restoreViewShowState(this$0);
        this$0.f63562g.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(AdView this$0, BrokenCreativeEvent brokenCreativeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(brokenCreativeEvent, "$brokenCreativeEvent");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onBrokenCreativeEvent(this$0, brokenCreativeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(AdView this$0, Error error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onAdFailToLoad(this$0, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(AdView this$0, PrivacySheetParams privacySheetParams) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(privacySheetParams, "$privacySheetParams");
        r rVar = this$0.f63566k;
        if (rVar != null) {
            rVar.onOpenPrivacySheet(this$0, privacySheetParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(AdView this$0, k placeholderView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(placeholderView, "$placeholderView");
        this$0.removeView(placeholderView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(final u uVar) {
        n.b(this.f63557a, "onPreparingForShowComplete", new Object[0]);
        UiUtils.onUiThread(new t() { // from class: e9.m
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.y(uVar, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(u adPhaseController, AdView this$0) {
        Intrinsics.checkNotNullParameter(adPhaseController, "$adPhaseController");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (adPhaseController.a(this$0.f63559c)) {
            this$0.K();
            this$0.h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(final BrokenCreativeEvent brokenCreativeEvent) {
        if (this.f63561f.h()) {
            return;
        }
        UiUtils.onUiThread(new Runnable() { // from class: e9.h
            @Override // java.lang.Runnable
            public final void run() {
                AdView.t(this.f54632a, brokenCreativeEvent);
            }
        });
    }

    public final void attachActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63568m = new WeakReference(activity);
    }

    public final void closeActivity() {
        UiUtilsKt.finishActivityWithoutAnimationSafely(getAttachedActivity());
        detachActivity();
    }

    public final void collapse() {
        closeActivity();
        UiUtils.onUiThread(new t() { // from class: e9.e
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.s(this.f54629a);
            }
        });
    }

    public final void destroy() {
        n.b(this.f63557a, "destroy", new Object[0]);
        y yVar = this.f63565j;
        if (yVar != null) {
            yVar.a();
        }
        this.f63566k = null;
        this.f63558b.clear();
        this.f63562g.a();
        this.f63564i.a();
        UiUtils.onUiThread(new t() { // from class: e9.c
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                AdView.F(this.f54627a);
            }
        });
        this.f63561f.a();
        closeActivity();
    }

    public final void detachActivity() {
        WeakReference weakReference = this.f63568m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f63568m = null;
    }

    @Nullable
    public final r getAdViewListener() {
        return this.f63566k;
    }

    @Nullable
    public final Activity getAttachedActivity() {
        WeakReference weakReference = this.f63568m;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @Nullable
    public final Orientation getRequiredOrientation() {
        return this.f63562g.h();
    }

    public final boolean isLoaded() {
        return this.f63561f.b();
    }

    public final void load() {
        if (this.f63561f.c()) {
            y yVar = this.f63565j;
            if (yVar != null) {
                yVar.a(this.f63557a, this, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : null);
            }
            this.f63562g.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n.b(this.f63557a, "onAttachedToWindow", new Object[0]);
        this.f63567l = true;
        h0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n.b(this.f63557a, "onDetachedFromWindow", new Object[0]);
        this.f63567l = false;
        g0();
    }

    public final void onExpanded() {
        this.f63562g.g();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int i10) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i10);
        n.b(this.f63557a, "onVisibilityChanged - %s", io.bidmachine.rendering.utils.UiUtils.toString(i10));
        if (ViewUtils.isViewVisible(i10)) {
            h0();
        } else {
            g0();
        }
    }

    public final void setAdViewListener(@Nullable r rVar) {
        this.f63566k = rVar;
    }

    public final void setWatermark(@Nullable Drawable drawable) {
        this.f63560e.setWatermark(drawable);
    }

    public final void showInActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        closeActivity();
        attachActivity(activity);
        io.bidmachine.rendering.utils.UiUtilsKt.setupActivityOrientation(activity, getRequiredOrientation());
        UiUtilsKt.applyFullscreenActivity$default(activity, false, 1, null);
        ViewUtilsKt.removeFromParent(this);
        io.bidmachine.rendering.utils.UiUtilsKt.applyInsets(activity, this, false);
        activity.setContentView(this, ViewUtils.createMatchParentParams());
    }

    @Override // android.view.View
    @NotNull
    public String toString() {
        String string = this.f63557a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "tag.toString()");
        return string;
    }
}

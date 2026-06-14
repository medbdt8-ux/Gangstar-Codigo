package io.bidmachine.rendering.ad.fullscreen;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import d9.l;
import e9.r;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.state.d;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UiUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FullScreenAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.state.a f63553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdView f63554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l f63555c;

    private final class a implements r {
        public a() {
        }

        @Override // e9.r, c9.a
        public void onAdAppeared(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.t();
        }

        @Override // e9.r, c9.a
        public void onAdClicked(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.w();
        }

        @Override // e9.r, c9.a
        public void onAdDisappeared(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.y();
        }

        @Override // e9.r, c9.a
        public void onAdExpired(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.A();
        }

        @Override // e9.r, c9.a
        public void onAdFailToLoad(AdView adView, Error error) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            Intrinsics.checkNotNullParameter(error, "error");
            FullScreenAd.this.r(error);
        }

        @Override // e9.r, c9.a
        public void onAdFailToShow(AdView adView, Error error) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            Intrinsics.checkNotNullParameter(error, "error");
            FullScreenAd.this.notifyAdFailToShow(error);
        }

        @Override // e9.r, c9.a
        public void onAdFinished(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.processAdClosed();
        }

        @Override // e9.r, c9.a
        public void onAdLoaded(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.E();
        }

        @Override // e9.r, c9.a
        public void onAdShown(AdView adView) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            FullScreenAd.this.G();
        }

        @Override // e9.r, c9.a
        public void onBrokenCreativeEvent(AdView adView, BrokenCreativeEvent brokenCreativeEvent) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
            FullScreenAd.this.q(brokenCreativeEvent);
        }

        @Override // e9.r, c9.a
        public void onOpenPrivacySheet(AdView adView, PrivacySheetParams privacySheetParams) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
            FullScreenAd.this.s(privacySheetParams);
        }
    }

    public FullScreenAd(@NotNull Context context, @NotNull v9.a adParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adParams, "adParams");
        this.f63553a = new d("FullScreenAd");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f63554b = new AdView(applicationContext, adParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        if (this.f63553a.k()) {
            UiUtils.onUiThread(new t() { // from class: d9.g
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.z(this.f54317a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdFinished(this$0);
        }
    }

    private final void C() {
        if (this.f63553a.j()) {
            UiUtils.onUiThread(new t() { // from class: d9.h
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.B(this.f54318a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdLoaded(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        if (this.f63553a.a(true)) {
            UiUtils.onUiThread(new t() { // from class: d9.e
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.D(this.f54315a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdShown(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        if (this.f63553a.i()) {
            UiUtils.onUiThread(new t() { // from class: d9.d
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.F(this.f54314a);
                }
            });
        }
    }

    private final void l() {
        this.f63554b.closeActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdAppeared(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(FullScreenAd this$0, BrokenCreativeEvent brokenCreativeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(brokenCreativeEvent, "$brokenCreativeEvent");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onBrokenCreativeEvent(this$0, brokenCreativeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(FullScreenAd this$0, Error error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdFailToLoad(this$0, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(FullScreenAd this$0, PrivacySheetParams privacySheetParams) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(privacySheetParams, "$privacySheetParams");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onOpenPrivacySheet(this$0, privacySheetParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(final BrokenCreativeEvent brokenCreativeEvent) {
        if (this.f63553a.h()) {
            return;
        }
        UiUtils.onUiThread(new t() { // from class: d9.i
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                FullScreenAd.n(this.f54319a, brokenCreativeEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(final Error error) {
        if (this.f63553a.a(false)) {
            UiUtils.onUiThread(new t() { // from class: d9.c
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.o(this.f54312a, error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(final PrivacySheetParams privacySheetParams) {
        UiUtils.onUiThread(new t() { // from class: d9.b
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                FullScreenAd.p(this.f54310a, privacySheetParams);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (this.f63553a.b(true)) {
            UiUtils.onUiThread(new t() { // from class: d9.f
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.m(this.f54316a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdClicked(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(FullScreenAd this$0, Error error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdFailToShow(this$0, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        this.f63553a.e();
        UiUtils.onUiThread(new t() { // from class: d9.a
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                FullScreenAd.u(this.f54309a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdDisappeared(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        if (this.f63553a.b(false)) {
            UiUtils.onUiThread(new t() { // from class: d9.j
                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    FullScreenAd.x(this.f54321a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(FullScreenAd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        l lVar = this$0.f63555c;
        if (lVar != null) {
            lVar.onAdExpired(this$0);
        }
    }

    public final void destroy() {
        this.f63553a.a();
        this.f63554b.destroy();
    }

    @Nullable
    public final l getFullScreenAdListener() {
        return this.f63555c;
    }

    public final boolean isFinished() {
        return this.f63553a.g();
    }

    public final boolean isLoaded() {
        return this.f63553a.b();
    }

    public final void load() {
        if (this.f63553a.c()) {
            this.f63554b.setAdViewListener(new a());
            this.f63554b.load();
        }
    }

    public final void notifyAdFailToShow(@NotNull final Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        UiUtils.onUiThread(new t() { // from class: d9.k
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                FullScreenAd.v(this.f54322a, error);
            }
        });
    }

    public final void processAdClosed() {
        l();
        y();
        C();
    }

    public final void setFullScreenAdListener(@Nullable l lVar) {
        this.f63555c = lVar;
    }

    public final void setWatermark(@Nullable Drawable drawable) {
        this.f63554b.setWatermark(drawable);
    }

    public final void show(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isLoaded()) {
            FullScreenActivityKt.startActivity(this, context);
        } else {
            notifyAdFailToShow(new Error("FullScreenAd not loaded"));
        }
    }

    public final void showInActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63554b.showInActivity(activity);
    }
}

package io.odeeo.internal.l1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.material.MenuKt;
import io.odeeo.internal.d1.a;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends FrameLayout implements io.odeeo.internal.u1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.m1.a f73131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.u1.c f73132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.m2.a f73133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final q f73134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final View f73135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final kotlin.f f73136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlin.f f73137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f73138h;

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f73139a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.f73139a = context;
        }

        @Override // oc.a
        @NotNull
        public final Float invoke() {
            return Float.valueOf(io.odeeo.internal.k2.r.f72921a.getDeviceDensityPixelScale(this.f73139a));
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerWrapper$events$1", f = "DisplayBannerWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f73141b;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            b bVar = x.this.new b(cVar);
            bVar.f73141b = obj;
            return bVar;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull u uVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(uVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f73140a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            x.this.f73134d.handleEvent((u) this.f73141b);
            return kotlin.m.f77947a;
        }
    }

    public static final class c extends Lambda implements oc.a {
        public c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final FrameLayout.LayoutParams invoke() {
            io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
            return new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(x.this.getDensityPixelsToPixelScale(), x.this.f73131a.getBannerWidthDp()), rVar.densityPixelsToPixels(x.this.getDensityPixelsToPixelScale(), x.this.f73131a.getBannerHeightDp()), 17);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config) {
        this(context, config, null, 0, null, null, null, 124, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getDensityPixelsToPixelScale() {
        return ((Number) this.f73136f.getValue()).floatValue();
    }

    private final FrameLayout.LayoutParams getWebViewParams() {
        return (FrameLayout.LayoutParams) this.f73137g.getValue();
    }

    public final void a() {
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        int iDensityPixelsToPixels = rVar.densityPixelsToPixels(getDensityPixelsToPixelScale(), this.f73131a.getAdMarkMarginDp());
        int iDensityPixelsToPixels2 = rVar.densityPixelsToPixels(getDensityPixelsToPixelScale(), this.f73131a.getAdMarkSizeDp());
        int iDensityPixelsToPixels3 = rVar.densityPixelsToPixels(getDensityPixelsToPixelScale(), this.f73131a.getBannerWidthDp());
        float f10 = iDensityPixelsToPixels2 / 2.0f;
        this.f73133c.setTranslationX((iDensityPixelsToPixels3 / 2.0f) - f10);
        this.f73133c.setTranslationY(((rVar.densityPixelsToPixels(getDensityPixelsToPixelScale(), this.f73131a.getBannerHeightDp()) / 2.0f) - f10) - iDensityPixelsToPixels);
    }

    @Override // io.odeeo.internal.u1.c, io.odeeo.internal.d1.d
    public void addFriendlyObstruction(@NotNull io.odeeo.internal.d1.a omSdk) {
        Intrinsics.checkNotNullParameter(omSdk, "omSdk");
        a.b.addFriendlyObstruction$default(omSdk, this.f73133c, null, 2, null);
        a.b.addFriendlyObstruction$default(omSdk, this.f73135e, null, 2, null);
    }

    @Override // io.odeeo.internal.u1.c
    public void destroyAd() {
        this.f73132b.destroyAd();
        removeAllViews();
    }

    @Override // io.odeeo.internal.u1.c
    @NotNull
    public kotlinx.coroutines.flow.e getEvents() {
        return this.f73138h;
    }

    @Override // io.odeeo.internal.u1.c
    @NotNull
    public View getView() {
        return this;
    }

    @Override // io.odeeo.internal.u1.c, io.odeeo.internal.d1.d
    public void registerAdView(@NotNull io.odeeo.internal.d1.a omSdk) {
        Intrinsics.checkNotNullParameter(omSdk, "omSdk");
        omSdk.registerAdView(this);
    }

    @Override // io.odeeo.internal.u1.c
    public void removeAd() {
        this.f73132b.removeAd();
        this.f73135e.setVisibility(8);
        this.f73133c.setVisibility(8);
        this.f73133c.setAlpha(0.0f);
    }

    @Override // io.odeeo.internal.u1.c
    public void showAd(@NotNull io.odeeo.internal.p1.a ad2, @NotNull io.odeeo.internal.p1.b trackingData) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        this.f73135e.setVisibility(0);
        this.f73133c.setVisibility(0);
        this.f73133c.setAlpha(0.0f);
        this.f73132b.showAd(ad2, trackingData);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config, @Nullable AttributeSet attributeSet) {
        this(context, config, attributeSet, 0, null, null, null, MenuKt.InTransitionDuration, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config, @Nullable AttributeSet attributeSet, int i10) {
        this(context, config, attributeSet, i10, null, null, null, 112, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config, @Nullable AttributeSet attributeSet, int i10, @NotNull io.odeeo.internal.u1.c delegate) {
        this(context, config, attributeSet, i10, delegate, null, null, 96, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config, @Nullable AttributeSet attributeSet, int i10, @NotNull io.odeeo.internal.u1.c delegate, @NotNull io.odeeo.internal.m2.a adMarkView) {
        this(context, config, attributeSet, i10, delegate, adMarkView, null, 64, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(adMarkView, "adMarkView");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ x(Context context, io.odeeo.internal.m1.a aVar, AttributeSet attributeSet, int i10, io.odeeo.internal.u1.c cVar, io.odeeo.internal.m2.a aVar2, q qVar, int i11, kotlin.jvm.internal.l lVar) {
        AttributeSet attributeSet2 = (i11 & 4) != 0 ? null : attributeSet;
        int i12 = (i11 & 8) != 0 ? 0 : i10;
        io.odeeo.internal.u1.c fVar = (i11 & 16) != 0 ? new io.odeeo.internal.u1.f(context, null, null, null, null, 30, null) : cVar;
        io.odeeo.internal.m2.a aVar3 = (i11 & 32) != 0 ? new io.odeeo.internal.m2.a(context, null, 0, 6, null) : aVar2;
        this(context, aVar, attributeSet2, i12, fVar, aVar3, (i11 & 64) != 0 ? new g(aVar3) : qVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context, @NotNull io.odeeo.internal.m1.a config, @Nullable AttributeSet attributeSet, int i10, @NotNull io.odeeo.internal.u1.c delegate, @NotNull io.odeeo.internal.m2.a adMarkView, @NotNull q eventHandler) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(adMarkView, "adMarkView");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.f73131a = config;
        this.f73132b = delegate;
        this.f73133c = adMarkView;
        this.f73134d = eventHandler;
        View view = delegate.getView();
        this.f73135e = view;
        this.f73136f = kotlin.g.lazy(new a(context));
        this.f73137g = kotlin.g.lazy(new c());
        setLayoutDirection(0);
        setBackgroundColor(0);
        addView(view, getWebViewParams());
        int iDensityPixelsToPixels = io.odeeo.internal.k2.r.f72921a.densityPixelsToPixels(getDensityPixelsToPixelScale(), config.getAdMarkSizeDp());
        addView(adMarkView, new FrameLayout.LayoutParams(iDensityPixelsToPixels, iDensityPixelsToPixels, 17));
        a();
        view.setVisibility(8);
        adMarkView.setVisibility(8);
        adMarkView.setAlpha(0.0f);
        this.f73138h = FlowKt.onEach(delegate.getEvents(), new b(null));
    }
}

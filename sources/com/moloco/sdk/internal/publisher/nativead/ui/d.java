package com.moloco.sdk.internal.publisher.nativead.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.ComposeView;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"ViewConstructor"})
public final class d extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f48855e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48856f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f48857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.a f48858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ComposeView f48859c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    public static final class b implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h0 f48860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f48861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.a f48862c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d0 f48863e;

        public static final class a implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f48864a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ oc.a f48865b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Modifier f48866c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ d0 f48867e;

            public a(d dVar, oc.a aVar, Modifier modifier, d0 d0Var) {
                this.f48864a = dVar;
                this.f48865b = aVar;
                this.f48866c = modifier;
                this.f48867e = d0Var;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Composer composer, int i10) {
                if ((i10 & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035844210, i10, -1, "com.moloco.sdk.internal.publisher.nativead.ui.NativeAdVideoContainer.videoView.<anonymous>.<anonymous> (NativeAdVideoContainer.kt:57)");
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.f48864a.f48857a;
                long jM1857getBlack0d7_KjU = Color.Companion.m1857getBlack0d7_KjU();
                oc.a aVar2 = this.f48865b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h0 h0Var = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h0(aVar2, aVar2, aVar2);
                n.a(aVar, this.f48866c, jM1857getBlack0d7_KjU, e.a(composer, 0), null, null, null, h0Var, null, null, j.a(f.a(), composer, 6, 0), this.f48867e, composer, 102457728, 0, 512);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }
        }

        public b(h0 h0Var, d dVar, oc.a aVar, d0 d0Var) {
            this.f48860a = h0Var;
            this.f48861b = dVar;
            this.f48862c = aVar;
            this.f48863e = d0Var;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(Modifier modifier, Composer composer, int i10) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i10 & 6) == 0) {
                i10 |= composer.changed(modifier) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867022133, i10, -1, "com.moloco.sdk.internal.publisher.nativead.ui.NativeAdVideoContainer.videoView.<anonymous> (NativeAdVideoContainer.kt:56)");
            }
            this.f48860a.a(ComposableLambdaKt.composableLambda(composer, 1035844210, true, new a(this.f48861b, this.f48862c, modifier, this.f48863e)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a vastAdController, @NotNull d0 viewVisibilityTracker, @NotNull com.moloco.sdk.internal.a viewLifecycleOwner, @NotNull h0 watermark, @Nullable oc.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vastAdController, "vastAdController");
        Intrinsics.checkNotNullParameter(viewVisibilityTracker, "viewVisibilityTracker");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        this.f48857a = vastAdController;
        this.f48858b = viewLifecycleOwner;
        ComposeView composeViewA = com.moloco.sdk.internal.publisher.nativead.ui.b.a(context, ComposableLambdaKt.composableLambdaInstance(1867022133, true, new b(watermark, this, aVar, viewVisibilityTracker)));
        addView(composeViewA, new ViewGroup.LayoutParams(-1, -1));
        this.f48859c = composeViewA;
    }

    @VisibleForTesting
    public static /* synthetic */ void getVideoView$annotations() {
    }

    public final void b() {
        removeAllViews();
        ComposeView composeView = this.f48859c;
        if (composeView != null) {
            composeView.disposeComposition();
        }
        this.f48859c = null;
    }

    @Nullable
    public final ComposeView getVideoView() {
        return this.f48859c;
    }

    @Override // android.view.ViewGroup, android.view.View
    @VisibleForTesting(otherwise = 4)
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "VideoContainer", "onAttachedToWindow", null, false, 12, null);
        this.f48858b.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @VisibleForTesting(otherwise = 4)
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "VideoContainer", "onDetachedFromWindow", null, false, 12, null);
        this.f48858b.b(this);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            this.f48858b.d(this);
        } else {
            this.f48858b.c(this);
        }
    }

    public final void setVideoView(@Nullable ComposeView composeView) {
        this.f48859c = composeView;
    }

    public final void a() {
        this.f48857a.destroy();
        b();
    }
}

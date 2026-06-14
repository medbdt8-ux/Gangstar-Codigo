package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.s;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"ViewConstructor"})
public final class y extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f52674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f52675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f52676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f52677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f52678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final x f52679m;

    public /* synthetic */ class a extends FunctionReferenceImpl implements oc.l {
        public a(Object obj) {
            super(1, obj, m.class, "loadAndReadyMraid", "loadAndReadyMraid(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((m) this.receiver).b(cVar);
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements oc.a {
        public b(Object obj) {
            super(0, obj, y.class, "detachMraidViewFromAdViewWrapper", "detachMraidViewFromAdViewWrapper()V", 0);
        }

        public final void a() {
            ((y) this.receiver).p();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class c extends FunctionReferenceImpl implements oc.a {
        public c(Object obj) {
            super(0, obj, y.class, "attachMraidViewToAdViewWrapper", "attachMraidViewToAdViewWrapper()V", 0);
        }

        public final void a() {
            ((y) this.receiver).n();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ y(Context context, String str, l0 l0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, s sVar, kotlinx.coroutines.s sVar2, int i10, kotlin.jvm.internal.l lVar) {
        this(context, str, l0Var, h0Var, (i10 & 16) != 0 ? new s() : sVar, sVar2);
    }

    public static final kotlin.m c(y yVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p adShowListener = yVar.getAdShowListener();
        if (adShowListener != null) {
            adShowListener.a();
        }
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        super.destroy();
        this.f52678l.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f52677k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void k() {
        FrameLayout frameLayoutA = this.f52676j.a(this.f52674h, this.f52678l.c());
        this.f52675i.a(frameLayoutA);
        setAdView(frameLayoutA);
    }

    public final void n() {
        k();
    }

    public final void p() {
        setAdView(null);
    }

    public static final kotlin.m a(y yVar, d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p adShowListener = yVar.getAdShowListener();
        if (adShowListener != null) {
            adShowListener.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.a(it));
        }
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public x getAdLoader() {
        return this.f52679m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull Context context, @NotNull String adm, @NotNull l0 externalLinkHandler, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull s webViewWrapper, @NotNull kotlinx.coroutines.s scope) {
        super(context, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(webViewWrapper, "webViewWrapper");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f52674h = context;
        this.f52675i = watermark;
        this.f52676j = webViewWrapper;
        setTag("MolocoMraidBannerView");
        this.f52677k = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49670b;
        m mVar = new m(context, adm, new b(this), new c(this), new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0
            @Override // oc.a
            public final Object invoke() {
                return y.c(this.f50419a);
            }
        }, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return y.a(this.f50425a, (d) obj);
            }
        }, true, externalLinkHandler, h.a(context, scope, false), null, 512, null);
        this.f52678l = mVar;
        this.f52679m = new x(scope, null, a.C0624a.f49576a.a(), new a(mVar));
    }
}

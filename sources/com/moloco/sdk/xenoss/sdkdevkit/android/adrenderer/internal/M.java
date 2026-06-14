package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.view.View;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class M extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f49815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f49816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 f49817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l0 f49818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f49819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K f49820m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f49821n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f49822o;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastBannerView$listenToPlayerEvents$1", f = "VastBannerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49824b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, jc.c<? super m> cVar) {
            return ((a) create(bVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            a aVar = M.this.new a(cVar);
            aVar.f49824b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49823a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f49824b;
            if (Intrinsics.areEqual(bVar, b.i.f51794a)) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) M.this.getAdShowListener();
                if (f0Var != null) {
                    f0Var.a(true);
                }
            } else if (Intrinsics.areEqual(bVar, b.c.f51788a)) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) M.this.getAdShowListener();
                if (f0Var2 != null) {
                    f0Var2.a(false);
                }
            } else if (Intrinsics.areEqual(bVar, b.a.f51786a)) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) M.this.getAdShowListener();
                if (f0Var3 != null) {
                    f0Var3.a();
                }
            } else if (bVar instanceof b.f) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) M.this.getAdShowListener();
                if (f0Var4 != null) {
                    f0Var4.a(((b.f) bVar).a());
                }
            } else if (!Intrinsics.areEqual(bVar, b.g.f51792a) && !Intrinsics.areEqual(bVar, b.C0696b.f51787a) && !Intrinsics.areEqual(bVar, b.d.f51789a) && !Intrinsics.areEqual(bVar, b.h.f51793a) && !Intrinsics.areEqual(bVar, b.e.f51790a)) {
                throw new NoWhenBranchMatchedException();
            }
            return m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(@NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 options, @NotNull l0 externalLinkHandler, @NotNull s scope, @NotNull K adLoader) {
        super(context, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        this.f49815h = context;
        this.f49816i = customUserEventBuilderService;
        this.f49817j = options;
        this.f49818k = externalLinkHandler;
        this.f49819l = scope;
        this.f49820m = adLoader;
        setTag("MolocoVastBannerView");
        this.f49821n = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        super.destroy();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.f49822o;
        if (aVar != null) {
            aVar.destroy();
        }
        this.f49822o = null;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f49821n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void k() {
        com.moloco.sdk.internal.l0 l0VarA = getAdLoader().a();
        if (l0VarA instanceof l0.a) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0.a) l0VarA).a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) getAdShowListener();
            if (f0Var != null) {
                f0Var.a(cVar);
                return;
            }
            return;
        }
        if (!(l0VarA instanceof l0.b)) {
            throw new NoWhenBranchMatchedException();
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.g.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((l0.b) l0VarA).a(), this.f49818k, this.f49815h, this.f49816i, this.f49817j.g(), this.f49817j.e(), this.f49817j.f(), this.f49817j.c(), this.f49817j.d(), this.f49817j.b(), this.f49817j.a());
        this.f49822o = aVarA;
        setAdView((View) this.f49817j.h().invoke(this.f49815h, aVarA));
        n();
        aVarA.d();
    }

    public final void n() {
        kotlinx.coroutines.flow.e eVarA;
        kotlinx.coroutines.flow.e eVarOnEach;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.f49822o;
        if (aVar == null || (eVarA = aVar.a()) == null || (eVarOnEach = FlowKt.onEach(eVarA, new a(null))) == null) {
            return;
        }
        FlowKt.launchIn(eVarOnEach, this.f49819l);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public K getAdLoader() {
        return this.f49820m;
    }
}

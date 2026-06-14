package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3851i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3856q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3851i f52289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f52290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f52291c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f52292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f52293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f52294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e f52295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f52296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f52297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3856q f52298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s f52299l;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.DECControllerImpl$onEvent$1", f = "DECControllerImpl.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52300a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f52302c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f52302c = bVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return c.this.new a(this.f52302c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52300a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = c.this.f52294g;
                b bVar = this.f52302c;
                this.f52300a = 1;
                if (lVar.emit(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    public /* synthetic */ c(C3851i c3851i, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVar, int i10, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, l0 l0Var, kotlin.jvm.internal.l lVar) {
        this(c3851i, eVar, i10, context, aVar, l0Var);
    }

    public static Object b(c cVar) {
        return Reflection.property0(new PropertyReference0Impl(cVar.f52292e, h.class, "goNextAction", "getGoNextAction()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    public static Object c(c cVar) {
        return Reflection.property0(new PropertyReference0Impl(cVar.f52299l, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s.class, "vastPrivacyIcon", "getVastPrivacyIcon()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public boolean I() {
        return this.f52296i;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e
    @NotNull
    public C3856q L() {
        return this.f52298k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    @NotNull
    public u N() {
        return this.f52299l.N();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f52291c, null, 1, null);
        this.f52299l.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e
    @Nullable
    public String g() {
        return this.f52297j;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    public void i() {
        this.f52299l.i();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    public u l() {
        return this.f52292e.l();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h
    public void reset() {
        this.f52292e.reset();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a
    public void t() {
        this.f52293f.b();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    public void u() {
        this.f52299l.u();
    }

    public c(C3851i dec, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVar, int i10, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, l0 externalLinkHandler) {
        Intrinsics.checkNotNullParameter(dec, "dec");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        this.f52289a = dec;
        this.f52290b = externalLinkHandler;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f52291c = sVarCoroutineScope;
        this.f52292e = f.a(i10, sVarCoroutineScope);
        this.f52293f = new d(customUserEventBuilderService, b0.listOfNotNull(dec.l()), b0.listOfNotNull(dec.q()), b0.listOfNotNull(dec.r()), null, null, 48, null);
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f52294g = lVarMutableSharedFlow$default;
        this.f52295h = lVarMutableSharedFlow$default;
        this.f52296i = dec.m() != null;
        this.f52297j = dec.j();
        this.f52298k = new C3856q(dec.k(), dec.o(), dec.n(), dec.p());
        this.f52299l = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p.a(eVar != null ? eVar.f() : null, eVar != null ? Integer.valueOf(eVar.h()) : null, eVar != null ? Integer.valueOf(eVar.d()) : null, eVar != null ? eVar.a() : null, sVarCoroutineScope, context, customUserEventBuilderService, externalLinkHandler, null, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a
    @NotNull
    public kotlinx.coroutines.flow.e a() {
        return this.f52295h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e
    public void b() {
        this.f52293f.a();
        a(b.f52285a);
    }

    public final Job a(b bVar) {
        return BuildersKt__Builders_commonKt.launch$default(this.f52291c, null, null, new a(bVar, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f52293f.a(button);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public void b(@NotNull a.AbstractC0733a.f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        String strM = this.f52289a.m();
        if (strM != null) {
            this.f52293f.a(position);
            this.f52290b.a(strM);
            a(b.f52286b);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f52293f.a(buttonType);
    }
}
